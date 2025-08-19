package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0kWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class RunnableC1327030kWo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1327020kWn a;

    public RunnableC1327030kWo(C1327020kWn c1327020kWn) {
        this.a = c1327020kWn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1327020kWn c1327020kWn = this.a;
        c1327020kWn.LJII = c1327020kWn.LIZ.getMeasuredHeight();
        C1327020kWn c1327020kWn2 = this.a;
        c1327020kWn2.LJIIIIZZ = c1327020kWn2.LIZ.getMeasuredWidth();
    }
}
