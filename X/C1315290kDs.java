package X;

import java.util.HashMap;

/* renamed from: X.0kDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315290kDs {
    public static C1315290kDs LIZIZ;
    public final HashMap<String, C1315320kDv> LIZ = new HashMap<>();

    public static C1315290kDs LIZ() {
        if (LIZIZ == null) {
            synchronized (C1315290kDs.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1315290kDs();
                }
            }
        }
        return LIZIZ;
    }

    public final synchronized C1315320kDv LIZIZ(String str) {
        if (!this.LIZ.containsKey(str)) {
            this.LIZ.put(str, new C1315320kDv());
        }
        return this.LIZ.get(str);
    }
}
