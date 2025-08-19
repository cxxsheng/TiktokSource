package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2259808mX extends C2259708mW {
    public View b;

    public final View getHidingLoadingView() {
        return this.b;
    }

    @Override // X.C2259708mW, com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public final void reset() {
        if (isLoading()) {
            LIZ();
        }
        super.reset();
    }

    public final void LIZ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        View view = this.b;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = this.b;
        if (view3 != null && (viewPropertyAnimatorAnimate = view3.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(500L)) != null && (listener = duration.setListener(new AnimatorListenerAdapter() { // from class: X.08mY
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View hidingLoadingView = this.a.getHidingLoadingView();
                if (hidingLoadingView != null) {
                    hidingLoadingView.setVisibility(8);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View hidingLoadingView = this.a.getHidingLoadingView();
                if (hidingLoadingView != null) {
                    hidingLoadingView.setVisibility(8);
                }
            }
        })) != null) {
            listener.start();
        }
    }

    public final void setHidingLoadingView(View view) {
        this.b = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2259808mX(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtStatusView
    public void setStatus(int i) {
        if (isLoading() && i != 0) {
            LIZ();
        }
        super.setStatus(i);
    }

    @Override // X.C2259708mW, com.bytedance.ies.dmt.ui.widget.DmtStatusView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.im.SearchSkeletonStatusView", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_modules_page_module_impl_SearchSkeletonStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
