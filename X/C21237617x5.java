package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.17x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237617x5 {
    @JvmStatic
    public static AbstractC21237917x8 LIZ(C2518909nE c2518909nE, C2479009gn c2479009gn) {
        Integer numValueOf;
        if (c2479009gn != null && (numValueOf = Integer.valueOf(c2479009gn.LJ)) != null) {
            if (numValueOf.intValue() == 1) {
                if (c2518909nE != null) {
                    int i = c2518909nE.LJI;
                    if (i != 1) {
                        if (i != 2) {
                            return new C21237817x7(c2479009gn);
                        }
                        return new C21237517x4(c2479009gn, c2518909nE);
                    }
                    return new C21237717x6(c2518909nE, c2479009gn);
                }
                return new C21237817x7(c2479009gn);
            }
            if (numValueOf.intValue() == 0 || numValueOf.intValue() == 2) {
                new C21238117xA();
            }
        }
        return new C21238117xA();
    }
}
