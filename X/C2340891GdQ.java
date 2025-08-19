package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340891GdQ {
    public final String LIZ;
    public long LIZIZ;
    public Boolean LIZJ;
    public long LIZLLL;
    public Long LJ;
    public int LJFF;
    public Boolean LJI;
    public boolean LJII;

    public C2340891GdQ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        this.LIZ = uniqueKey;
    }

    public static void LIZ(C2340891GdQ c2340891GdQ, boolean z, boolean z2, boolean z3) {
        if (!z) {
            c2340891GdQ.LJFF = 1;
        } else if (!z2) {
            c2340891GdQ.LJFF = 2;
        } else {
            if (!z3) {
                return;
            }
            c2340891GdQ.LJFF = 4;
        }
    }
}
