package X;

import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.13Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20010413Bb {
    public static boolean LIZ;

    public static ScheduledExecutorService LIZ() {
        if (C20011013Bh.LIZ && !LIZ) {
            LIZ = true;
            C20011013Bh.LIZJ("ml#task", "use Default ScheduledExecutorService!", new Throwable("for debug!!"));
        }
        return C20010513Bc.LIZ;
    }
}
