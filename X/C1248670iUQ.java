package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iUQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248670iUQ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final boolean LJIILL;

    public C1248670iUQ() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 65535);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, Boolean.valueOf(this.LJIILL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1248670iUQ) {
            return CheckNpe.checkEqual(((C1248670iUQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BinderLog:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1248670iUQ(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, boolean z, int i) {
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str7;
        String str19 = str6;
        String str20 = str5;
        String str21 = str10;
        String str22 = str9;
        String str23 = str8;
        String str24 = str13;
        String str25 = str12;
        String str26 = str11;
        boolean z2 = z;
        String str27 = str14;
        String str28 = (i & 1) != 0 ? "" : str;
        str17 = (i & 2) != 0 ? "" : str17;
        str16 = (i & 4) != 0 ? "" : str16;
        str15 = (i & 8) != 0 ? "" : str15;
        str20 = (i & 16) != 0 ? "" : str20;
        str19 = (i & 32) != 0 ? "" : str19;
        str18 = (i & 64) != 0 ? "" : str18;
        str23 = (i & 128) != 0 ? "" : str23;
        str22 = (i & 256) != 0 ? "" : str22;
        str21 = (i & 512) != 0 ? "" : str21;
        str26 = (i & 1024) != 0 ? "" : str26;
        str25 = (i & 2048) != 0 ? "" : str25;
        str24 = (i & 4096) != 0 ? "" : str24;
        str27 = (i & 8192) != 0 ? "" : str27;
        String str29 = (i & 16384) == 0 ? null : "";
        z2 = (i & 32768) != 0 ? false : z2;
        this.LIZ = str28;
        this.LIZIZ = str17;
        this.LIZJ = str16;
        this.LIZLLL = str15;
        this.LJ = str20;
        this.LJFF = str19;
        this.LJI = str18;
        this.LJII = str23;
        this.LJIIIIZZ = str22;
        this.LJIIIZ = str21;
        this.LJIIJ = str26;
        this.LJIIJJI = str25;
        this.LJIIL = str24;
        this.LJIILIIL = str27;
        this.LJIILJJIL = str29;
        this.LJIILL = z2;
    }
}
