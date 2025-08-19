package X;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Gtr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434360Gtr {
    public static int LIZJ = -1;
    public static C434360Gtr LIZLLL;
    public final ConcurrentHashMap<String, C434550GuA> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, List<String>> LIZIZ = new ConcurrentHashMap<>();

    public static C434360Gtr LIZ() {
        if (LIZLLL == null) {
            synchronized (C434360Gtr.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C434360Gtr();
                }
            }
        }
        return LIZLLL;
    }
}
