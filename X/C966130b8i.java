package X;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0b8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966130b8i {
    public static volatile C966130b8i LIZIZ;
    public final Map<String, Set<String>> LIZ = new ConcurrentHashMap();

    public static C966130b8i LIZ() {
        if (LIZIZ == null) {
            synchronized (C966130b8i.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C966130b8i();
                }
            }
        }
        return LIZIZ;
    }
}
