package school.faang.service;

import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.Update;
import school.faang.client.OpenAiClient;
import school.faang.repository.InterviewRepository;
import school.faang.repository.TopicRepository;
import school.faang.telegram.Bot;

@RequiredArgsConstructor
public abstract class Command {

    protected final TopicRepository topicRepository;
    protected final OpenAiClient openAiClient;
    protected final InterviewRepository interviewRepository;

    public abstract boolean isApplicable(Update update);

    public abstract String process(Update update, Bot bot);
}
