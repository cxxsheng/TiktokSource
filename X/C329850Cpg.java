package X;

import kotlin.Pair;

/* renamed from: X.0Cpg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329850Cpg {
    public int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final Pair<Integer, Integer> LJI;

    public C329850Cpg(boolean z, boolean z2, String str, String str2, boolean z3, Pair pair, int i) {
        z = (i & 2) != 0 ? true : z;
        z2 = (i & 4) != 0 ? false : z2;
        str = (i & 8) != 0 ? null : str;
        str2 = (i & 16) != 0 ? null : str2;
        z3 = (i & 32) != 0 ? false : z3;
        pair = (i & 64) != 0 ? null : pair;
        this.LIZ = 0;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = z3;
        this.LJI = pair;
    }
}
