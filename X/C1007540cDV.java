package X;

import java.util.HashMap;

/* renamed from: X.0cDV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007540cDV {
    public static C1007540cDV LIZJ;
    public boolean LIZ;
    public final HashMap<String, Boolean> LIZIZ = new HashMap<>();

    public static C1007540cDV LIZ() {
        if (LIZJ == null) {
            synchronized (C1007540cDV.class) {
                if (LIZJ == null) {
                    LIZJ = new C1007540cDV();
                }
            }
        }
        return LIZJ;
    }

    public final boolean LIZIZ(String str) {
        if (this.LIZIZ.containsKey(str)) {
            return this.LIZIZ.get(str).booleanValue();
        }
        return false;
    }

    public final Boolean LIZJ(String str, boolean z) {
        if (LIZIZ(str) == z) {
            return Boolean.FALSE;
        }
        this.LIZIZ.put(str, Boolean.valueOf(z));
        return Boolean.TRUE;
    }
}
