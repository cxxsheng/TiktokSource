package X;

import android.view.ViewGroup;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0hh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class RunnableC1218080hh5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C153U a;

    @Override // java.lang.Runnable
    public final void run() {
        C153U c153u = this.a;
        ViewGroup viewGroup = c153u.LJIIIZ;
        if (viewGroup != null) {
            c153u.LJI = true;
            C043B.LIZLLL(c153u.LJIIIIZZ, -viewGroup.getMeasuredHeight(), new C1218070hh4(c153u, viewGroup), viewGroup);
        }
    }

    public RunnableC1218080hh5(C153U c153u) {
        this.a = c153u;
    }
}
