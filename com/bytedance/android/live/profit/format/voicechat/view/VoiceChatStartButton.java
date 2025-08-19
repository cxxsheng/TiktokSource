package com.bytedance.android.live.profit.format.voicechat.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VoiceChatStartButton extends ConstraintLayout {
    public VoiceChatStartButton() {
        throw null;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean zOnTouchEvent = true;
        if (action != 0) {
            if (action == 1 || action == 3) {
                animate().scaleX(1.0f).scaleY(1.0f).setDuration(130L).setInterpolator(new PathInterpolator(0.39f, 0.0f, 0.83f, 1.0f)).start();
                performClick();
            }
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            animate().scaleX(0.87f).scaleY(0.87f).setDuration(130L).setInterpolator(new PathInterpolator(0.18f, 0.0f, 0.57f, 1.0f)).start();
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.v.VoiceChatStartButton", "com_bytedance_android_live_profit_format_voicechat_view_VoiceChatStartButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceChatStartButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
