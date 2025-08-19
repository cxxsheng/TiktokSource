package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0sb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1637210sb6 {
    public static volatile C1637210sb6 LIZJ;
    public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Long> LIZIZ = new ConcurrentHashMap<>();

    public static C1637210sb6 LIZ() {
        if (LIZJ == null) {
            synchronized (C1637210sb6.class) {
                if (LIZJ == null) {
                    LIZJ = new C1637210sb6();
                }
            }
        }
        return LIZJ;
    }
}
