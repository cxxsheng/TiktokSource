package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.answer.AnswerQuestionServiceWidget;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AnswerQuestionService implements IAnswerQuestionService {
    public LiveRecyclableWidget answerWidget;

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService
    public Class<? extends LiveRecyclableWidget> getAnswerQuestionServiceWidget() {
        return AnswerQuestionServiceWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService
    public LiveRecyclableWidget getAnswerWidget() {
        return this.answerWidget;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService
    public boolean dismissAnswerQuestionContainer() {
        AnswerQuestionServiceWidget answerQuestionServiceWidget;
        LiveRecyclableWidget answerWidget = getAnswerWidget();
        if ((answerWidget instanceof AnswerQuestionServiceWidget) && (answerQuestionServiceWidget = (AnswerQuestionServiceWidget) answerWidget) != null) {
            answerQuestionServiceWidget.Ig();
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService
    public void setAnswerWidget(LiveRecyclableWidget liveRecyclableWidget) {
        this.answerWidget = liveRecyclableWidget;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IAnswerQuestionService
    public boolean showAnswerQuestionContainer(String schema, JsonObject initData) {
        AnswerQuestionServiceWidget answerQuestionServiceWidget;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(initData, "initData");
        LiveRecyclableWidget answerWidget = getAnswerWidget();
        if ((answerWidget instanceof AnswerQuestionServiceWidget) && (answerQuestionServiceWidget = (AnswerQuestionServiceWidget) answerWidget) != null) {
            return answerQuestionServiceWidget.Jg(schema, initData);
        }
        return false;
    }
}
