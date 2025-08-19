package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G6P, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G6P {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Map<String, String> LJFF;
    public final boolean LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;

    public C0G6P() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G6P)) {
            return false;
        }
        C0G6P c0g6p = (C0G6P) obj;
        return Intrinsics.areEqual(this.LIZ, c0g6p.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0g6p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0g6p.LIZJ) && this.LIZLLL == c0g6p.LIZLLL && this.LJ == c0g6p.LJ && Intrinsics.areEqual(this.LJFF, c0g6p.LJFF) && this.LJI == c0g6p.LJI && Intrinsics.areEqual(this.LJII, c0g6p.LJII) && this.LJIIIIZZ == c0g6p.LJIIIIZZ && this.LJIIIZ == c0g6p.LJIIIZ && this.LJIIJ == c0g6p.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((((((((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237);
    }

    public final String toString() {
        return "SearchStickerRequest(panel=" + this.LIZ + ", searchId=" + this.LIZIZ + ", keyword=" + this.LIZJ + ", count=" + this.LIZLLL + ", cursor=" + this.LJ + ", extraParams=" + this.LJFF + ", fromGuessTag=" + this.LJI + ", host=" + this.LJII + ", isSearchNewStrategy=" + this.LJIIIIZZ + ", isFromKeyboardSearch=" + this.LJIIIZ + ", fromStickerSug=" + this.LJIIJ + ')';
    }

    public C0G6P(String str, String keyword, Map extraParams, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LIZ = str;
        this.LIZIZ = "0";
        this.LIZJ = keyword;
        this.LIZLLL = 60;
        this.LJ = 0;
        this.LJFF = extraParams;
        this.LJI = z;
        this.LJII = "";
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
    }
}
