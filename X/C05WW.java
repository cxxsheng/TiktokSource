package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05WW, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05WW extends FrameLayout implements InterfaceC1627490sLQ {
    public Animator a;

    @Override // X.InterfaceC1627490sLQ
    public View getView() {
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05WW(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1627490sLQ, com.bytedance.android.livesdkapi.sti.framework.ITiltedTempIconTemplate
    public final Animator getEntryAnimation(long j) {
        getView();
        setScaleX(0.0f);
        getView();
        setScaleY(0.0f);
        getView();
        AnimatorSet animatorSetScaleAnimatorOf = AnimatorUtilsKt.scaleAnimatorOf(this, 1.0f);
        animatorSetScaleAnimatorOf.setDuration(250L);
        animatorSetScaleAnimatorOf.setInterpolator(new DecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setStartDelay(j);
        animatorSet.play(animatorSetScaleAnimatorOf);
        return animatorSet;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.sho11.CommonIconTemplate", "com_bytedance_android_livesdk_chatroom_viewmodule_shortterm_CommonIconTemplate_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
