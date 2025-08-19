package X;

import android.animation.Animator;
import androidx.fragment.app.Fragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0e6Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080110e6Y implements Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ Fragment a;

    public C1080110e6Y(Fragment fragment) {
        this.a = fragment;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        ALog.i("TaskPageImpl", "onAnimationRepeat");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        ALog.i("TaskPageImpl", "onAnimationStart");
        if (this.a.getView() != null && this.a.getView().getVisibility() != 0) {
            this.a.getView().setVisibility(0);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        ALog.i("TaskPageImpl", "onAnimationCancel");
        if (this.a.getView() == null) {
            ALog.i("TaskPageImpl", "onAnimationCancel:getView == null");
        } else if (this.a.getView() != null && this.a.getView().getTranslationX() == 0.0f) {
            this.a.onHiddenChanged(false);
        } else {
            this.a.onHiddenChanged(true);
            this.a.getView().setVisibility(8);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ALog.i("TaskPageImpl", "onAnimationEnd");
        if (this.a.getView() == null) {
            ALog.i("TaskPageImpl", "onAnimationEnd:getView == null");
        } else if (this.a.getView() != null && this.a.getView().getTranslationX() == 0.0f) {
            this.a.onHiddenChanged(false);
        } else {
            this.a.onHiddenChanged(true);
            this.a.getView().setVisibility(8);
        }
    }
}
