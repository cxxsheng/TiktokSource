package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cim, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325570Cim extends SlcRoundFrameLayout {
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C325570Cim(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.transformview.SlcPdpTransformView", "com_bytedance_android_shopping_slice_elements_transformview_SlcPdpTransformView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(final int i, final List<C325590Cio> list) {
        C325590Cio c325590Cio = (C325590Cio) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (c325590Cio != null) {
            ViewPropertyAnimator viewPropertyAnimatorScaleY = animate().setDuration((long) (c325590Cio.LIZJ * 1000)).scaleX(c325590Cio.LIZ).scaleY(c325590Cio.LIZIZ);
            viewPropertyAnimatorScaleY.setListener(new AnimatorListenerAdapter() { // from class: X.0Cin
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C325570Cim c325570Cim = this.a;
                    c325570Cim.c = false;
                    c325570Cim.LIZIZ(i + 1, list);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.c = true;
                }
            });
            viewPropertyAnimatorScaleY.start();
        }
    }
}
