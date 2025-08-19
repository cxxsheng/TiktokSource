package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0lXX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class RunnableC1365920lXX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1365930lXY a;
    public final /* synthetic */ int b;

    public RunnableC1365920lXX(C1365930lXY c1365930lXY, int i) {
        this.a = c1365930lXY;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZ.smoothScrollToPosition(this.b + 1);
    }
}
