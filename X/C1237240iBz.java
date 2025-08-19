package X;

import java.util.HashSet;

/* renamed from: X.0iBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237240iBz {
    public static volatile C1237240iBz LIZIZ;
    public final HashSet<InterfaceC1237250iC0> LIZ = new HashSet<>();

    public static C1237240iBz LIZ() {
        if (LIZIZ == null) {
            synchronized (C1237240iBz.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1237240iBz();
                }
            }
        }
        return LIZIZ;
    }
}
