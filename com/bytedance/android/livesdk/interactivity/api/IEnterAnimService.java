package com.bytedance.android.livesdk.interactivity.api;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.EnterAnimService")
/* loaded from: classes25.dex */
public interface IEnterAnimService extends IService {
    Class<? extends LiveRecyclableWidget> getEnterAnimWidgetClass();

    View getFansTrayView(Context context);

    void logCommonEnterShowEvent(INotifyEffectMessage iNotifyEffectMessage);
}
