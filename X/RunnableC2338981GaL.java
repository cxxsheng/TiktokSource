package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1GaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2338981GaL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2338961GaJ a;

    @Override // java.lang.Runnable
    public final void run() {
        C2338961GaJ c2338961GaJ = this.a;
        View view = c2338961GaJ.LJIILIIL;
        if (view == null) {
            return;
        }
        if (!c2338961GaJ.LJIIL) {
            c2338961GaJ.LIZLLL.addView(view);
            this.a.LJIIL = true;
        }
        ViewGroup.LayoutParams layoutParams = this.a.LJIILIIL.getLayoutParams();
        if (layoutParams != null) {
            this.a.LJIILIIL.setX(r0.LJI - r0.LJIIJ);
            this.a.LJIILIIL.setY(r0.LJII - r0.LJIIJJI);
            C2338961GaJ c2338961GaJ2 = this.a;
            layoutParams.width = c2338961GaJ2.LJIIIIZZ;
            layoutParams.height = c2338961GaJ2.LJIIIZ;
            c2338961GaJ2.LJIILIIL.requestLayout();
        }
    }

    public RunnableC2338981GaL(C2338961GaJ c2338961GaJ) {
        this.a = c2338961GaJ;
    }
}
