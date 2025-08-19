package X;

import android.os.Handler;
import java.util.PriorityQueue;

/* renamed from: X.0iot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1261360iot implements Runnable {
    public static Handler b;
    public final PriorityQueue<Integer> a = new PriorityQueue<>();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.peek() != null) {
            b.postDelayed(this, r0.intValue());
            C1261390iow.LIZIZ.LIZJ();
        }
    }
}
