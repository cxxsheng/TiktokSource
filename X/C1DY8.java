package X;

import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1DY8, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DY8 {
    public static C1DY8 LIZLLL;
    public final Set<String> LIZ = new HashSet();
    public final Set<String> LIZIZ = new HashSet();
    public boolean LIZJ = false;

    public static C1DY8 LIZ() {
        if (LIZLLL == null) {
            synchronized (C1DY8.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1DY8();
                }
            }
        }
        return LIZLLL;
    }
}
