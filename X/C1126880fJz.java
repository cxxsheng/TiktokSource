package X;

import android.animation.Animator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1126880fJz extends C1130750fQE implements InterfaceC1128660fMr {
    @Override // X.InterfaceC1128660fMr
    public void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC1128660fMr
    public void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public View getLayoutView() {
        return null;
    }

    @Override // X.InterfaceC1128660fMr
    public void updateProgress(float f) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1126880fJz(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C1130750fQE
    public void LLZLLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View layoutView = getLayoutView();
        Intrinsics.checkNotNull(layoutView);
        addView(layoutView);
    }

    @Override // X.C1130750fQE, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.ba.BaseCountDownView", "com_ss_android_ugc_pendant_base_view_base_BaseCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
