package X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.18X2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18X2 {
    public static volatile C18X2 LIZIZ;
    public volatile ExecutorService LIZ;

    public static C18X2 LIZ() {
        if (LIZIZ == null) {
            synchronized (C18X2.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C18X2();
                }
            }
        }
        return LIZIZ;
    }
}
