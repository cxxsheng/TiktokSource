package com.bytedance.android.livesdk.interactivity.api;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;
import com.google.gson.JsonObject;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.GroupLiveService")
/* loaded from: classes34.dex */
public interface IAnswerQuestionService extends IService {
    boolean dismissAnswerQuestionContainer();

    Class<? extends LiveRecyclableWidget> getAnswerQuestionServiceWidget();

    LiveRecyclableWidget getAnswerWidget();

    void setAnswerWidget(LiveRecyclableWidget liveRecyclableWidget);

    boolean showAnswerQuestionContainer(String str, JsonObject jsonObject);
}
