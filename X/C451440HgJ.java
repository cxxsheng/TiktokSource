package X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HgJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451440HgJ {
    public static volatile C451440HgJ LIZJ;
    public final Map<String, Boolean> LIZ = new ConcurrentHashMap();
    public final Map<String, Integer> LIZIZ = new ConcurrentHashMap();

    public C451440HgJ() {
        new ConcurrentHashMap();
    }

    public static C451440HgJ LIZ() {
        if (LIZJ == null) {
            synchronized (C451440HgJ.class) {
                if (LIZJ == null) {
                    LIZJ = new C451440HgJ();
                }
            }
        }
        return LIZJ;
    }
}
