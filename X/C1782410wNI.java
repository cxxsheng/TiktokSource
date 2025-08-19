package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;

/* renamed from: X.0wNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782410wNI extends AnimatorListenerAdapter {
    public DelegateAnimatorListener _d_p;
    public final /* synthetic */ C1782390wNG a;

    public C1782410wNI(C1782390wNG c1782390wNG) {
        this.a = c1782390wNG;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0wNH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                for (int i = 0; i < ((ArrayList) this.a.a.i).size(); i++) {
                    ((C1782420wNJ) ((ArrayList) this.a.a.i).get(i)).LIZIZ = this.a.a.b;
                }
                C1782390wNG c1782390wNG = this.a.a;
                int i2 = c1782390wNG.e;
                if (i2 >= 0 && i2 < ((ArrayList) c1782390wNG.i).size()) {
                    C1782390wNG c1782390wNG2 = this.a.a;
                    C1782420wNJ c1782420wNJ = (C1782420wNJ) ((ArrayList) c1782390wNG2.i).get(c1782390wNG2.e);
                    C1782390wNG c1782390wNG3 = this.a.a;
                    c1782420wNJ.LIZIZ = c1782390wNG3.a;
                    c1782390wNG3.invalidate();
                }
            }
        });
    }
}
