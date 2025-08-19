package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19655311oS implements InterfaceC673990QPa {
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
    public final int LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final Map<String, String> LJIILIIL;
    public final boolean LJIILJJIL;

    public C19655311oS() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19655311oS)) {
            return false;
        }
        C19655311oS c19655311oS = (C19655311oS) obj;
        return Intrinsics.areEqual(this.LIZ, c19655311oS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19655311oS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19655311oS.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19655311oS.LIZLLL) && Intrinsics.areEqual(this.LJ, c19655311oS.LJ) && Intrinsics.areEqual(this.LJFF, c19655311oS.LJFF) && Intrinsics.areEqual(this.LJI, c19655311oS.LJI) && Intrinsics.areEqual(this.LJII, c19655311oS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19655311oS.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19655311oS.LJIIIZ) && this.LJIIJ == c19655311oS.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c19655311oS.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19655311oS.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19655311oS.LJIILIIL) && this.LJIILJJIL == c19655311oS.LJIILJJIL;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIJ) * 31;
        String str6 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIL;
        return ((((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.LJIILIIL.hashCode()) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "GameLynxTabProps(tabId=" + this.LIZ + ", tabName=" + this.LIZIZ + ", schema=" + this.LIZJ + ", lynxData=" + this.LIZLLL + ", commonData=" + this.LJ + ", promoterId=" + this.LJFF + ", gameId=" + this.LJI + ", gameName=" + this.LJII + ", enterFrom=" + this.LJIIIIZZ + ", reportParams=" + this.LJIIIZ + ", scene=" + this.LJIIJ + ", roomId=" + this.LJIIJJI + ", videoId=" + this.LJIIL + ", lynxCardLocation=" + this.LJIILIIL + ", needMarginBottom=" + this.LJIILJJIL + ')';
    }

    public C19655311oS(String tabId, String tabName, String schema, String lynxData, String commonData, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, Map lynxCardLocation) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(lynxCardLocation, "lynxCardLocation");
        this.LIZ = tabId;
        this.LIZIZ = tabName;
        this.LIZJ = schema;
        this.LIZLLL = lynxData;
        this.LJ = commonData;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = i;
        this.LJIIJJI = str6;
        this.LJIIL = str7;
        this.LJIILIIL = lynxCardLocation;
        this.LJIILJJIL = false;
    }
}
