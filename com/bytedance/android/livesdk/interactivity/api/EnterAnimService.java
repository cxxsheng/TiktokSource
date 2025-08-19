package com.bytedance.android.livesdk.interactivity.api;

import X.C1593070rRu;
import X.C1593250rSC;
import X.ViewOnClickListenerC1283104tO;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.enteranim.utils.EnterAnimAppLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class EnterAnimService implements IEnterAnimService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IEnterAnimService
    public Class<? extends LiveRecyclableWidget> getEnterAnimWidgetClass() {
        C1593250rSC.LIZ();
        return C1593070rRu.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IEnterAnimService
    public View getFansTrayView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewOnClickListenerC1283104tO(context);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IEnterAnimService
    public void logCommonEnterShowEvent(INotifyEffectMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        EnterAnimAppLogger.LJFF(message);
    }
}
