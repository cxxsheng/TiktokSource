package X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.0qWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557300qWD {
    public static volatile C1557300qWD LIZIZ;
    public ExecutorService LIZ;

    public static C1557300qWD LIZ() {
        if (LIZIZ == null) {
            synchronized (C1557300qWD.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1557300qWD();
                }
            }
        }
        return LIZIZ;
    }
}
