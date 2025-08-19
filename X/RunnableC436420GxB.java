package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0GxB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC436420GxB implements Runnable {
    public static final C436250Gwu a;
    public static final C436250Gwu b;
    public static final C436250Gwu c;
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
    }

    static {
        C436250Gwu c436250Gwu = C436220Gwr.LIZ;
        a = c436250Gwu;
        b = c436250Gwu;
        c = C436220Gwr.LIZIZ;
        new AtomicInteger();
    }

    public static void LIZ(Runnable runnable) {
        a.submit(runnable);
    }
}
