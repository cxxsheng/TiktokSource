package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;

/* renamed from: X.0wxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804780wxN extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ Dialog a;

    public C1804780wxN(Dialog dialog) {
        this.a = dialog;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wxP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.a.dismiss();
            }
        });
    }
}
