package X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0jaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290710jaE {
    public static boolean LIZ;
    public static final AtomicInteger LIZIZ = new AtomicInteger(0);
    public static final ThreadLocal<Boolean> LIZJ = new ThreadLocal<>();

    public static void LIZ() {
        if (!LIZ) {
            return;
        }
        LIZIZ.decrementAndGet();
        LIZJ.set(Boolean.FALSE);
    }
}
