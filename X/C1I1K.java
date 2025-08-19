package X;

import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.1I1K, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I1K {
    public final LinkedBlockingQueue<Integer> LIZ = new LinkedBlockingQueue<>(120000);
    public final LinkedBlockingQueue<Short> LIZIZ = new LinkedBlockingQueue<>(120000);
    public final boolean LIZJ;

    public C1I1K() {
        boolean z;
        if (new Random().nextInt(10000) <= 10) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }
}
