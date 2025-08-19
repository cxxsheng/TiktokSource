package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Xfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC858880Xfv implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C858860Xft a;

    public RunnableC858880Xfv(C858860Xft c858860Xft) {
        this.a = c858860Xft;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C858860Xft c858860Xft = this.a;
        c858860Xft.LJFF = c858860Xft.LIZ.getMeasuredHeight();
        C858860Xft c858860Xft2 = this.a;
        c858860Xft2.LJI = c858860Xft2.LIZ.getMeasuredWidth();
    }
}
