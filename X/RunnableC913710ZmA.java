package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0ZmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC913710ZmA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C913880ZmR a;

    @Override // java.lang.Runnable
    public final void run() {
        C913880ZmR c913880ZmR = this.a;
        int i = c913880ZmR.b;
        if (i == 0) {
            c913880ZmR.g.LIZJ(c913880ZmR.a, c913880ZmR);
        } else if (i == 1) {
            c913880ZmR.h.LIZJ(c913880ZmR.a, c913880ZmR);
        } else if (i == 2) {
            c913880ZmR.i.LIZJ(c913880ZmR.a, new C913480Zln());
        }
        C913880ZmR c913880ZmR2 = this.a;
        int i2 = c913880ZmR2.c;
        if (i2 > 0) {
            c913880ZmR2.c = i2 - 1;
            GlobalHandler.LIZIZ().postDelayed(new RunnableC913710ZmA(c913880ZmR2), c913880ZmR2.d);
        }
    }

    public RunnableC913710ZmA(C913880ZmR c913880ZmR) {
        this.a = c913880ZmR;
    }
}
