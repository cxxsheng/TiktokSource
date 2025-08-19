package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340901GdR {
    public final String LIZ;
    public long LIZIZ;
    public Boolean LIZJ;
    public long LIZLLL;
    public Long LJ;
    public int LJFF;
    public Boolean LJI;
    public boolean LJII;

    public C2340901GdR(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public static void LIZ(C2340901GdR c2340901GdR, boolean z, boolean z2, boolean z3) {
        if (!z) {
            c2340901GdR.LJFF = 1;
        } else if (!z2) {
            c2340901GdR.LJFF = 2;
        } else {
            if (!z3) {
                return;
            }
            c2340901GdR.LJFF = 4;
        }
    }
}
