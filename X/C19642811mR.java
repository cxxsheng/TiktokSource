package X;

import O.O;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19642811mR implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final boolean LJII;
    public final float LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final boolean LJIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19642811mR)) {
            return false;
        }
        C19642811mR c19642811mR = (C19642811mR) obj;
        return Intrinsics.areEqual(this.LIZ, c19642811mR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19642811mR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19642811mR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19642811mR.LIZLLL) && Intrinsics.areEqual(this.LJ, c19642811mR.LJ) && Intrinsics.areEqual(this.LJFF, c19642811mR.LJFF) && Intrinsics.areEqual(this.LJI, c19642811mR.LJI) && this.LJII == c19642811mR.LJII && Float.compare(this.LJIIIIZZ, c19642811mR.LJIIIIZZ) == 0 && Intrinsics.areEqual(this.LJIIIZ, c19642811mR.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19642811mR.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19642811mR.LJIIJJI) && this.LJIIL == c19642811mR.LJIIL;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 52;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.LJII ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        return ((iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("TeamPlayEntranceLayerProps(ID=", this.LIZ, ", title=", this.LIZIZ, ", schema=", this.LIZJ, ", mainIcon=", this.LIZLLL, ", subIcon=", this.LJ, ", subTitle=", this.LJFF, ", buttonText=", this.LJI, ", layerVisible=", Boolean.valueOf(this.LJII), ", dialogOffset=", Float.valueOf(this.LJIIIIZZ), ", ifNeedApply=", this.LJIIIZ, ", teamCondition=", this.LJIIJ, ", btnStatus=", this.LJIIJJI, ", needRepeatExposure=", Boolean.valueOf(this.LJIIL), ')');
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19642811mR(String ID, String str, String str2, String str3, String str4, String str5, String str6, boolean z, float f, String str7, String str8, String str9, boolean z2) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = z;
        this.LJIIIIZZ = f;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = z2;
    }

    public static C19642811mR LIZJ(C19642811mR c19642811mR, String str, String str2, String str3, String str4, String str5, String str6, boolean z, float f, String str7, String str8, String str9, boolean z2, int i) {
        String ID;
        boolean z3 = z2;
        String str10 = str9;
        String str11 = str8;
        String str12 = str7;
        float f2 = f;
        boolean z4 = z;
        String str13 = str6;
        String str14 = str5;
        String str15 = str4;
        String str16 = str3;
        String str17 = str2;
        String str18 = str;
        if ((i & 1) != 0) {
            ID = c19642811mR.LIZ;
        } else {
            ID = null;
        }
        if ((i & 2) != 0) {
            str18 = c19642811mR.LIZIZ;
        }
        if ((i & 4) != 0) {
            str17 = c19642811mR.LIZJ;
        }
        if ((i & 8) != 0) {
            str16 = c19642811mR.LIZLLL;
        }
        if ((i & 16) != 0) {
            str15 = c19642811mR.LJ;
        }
        if ((i & 32) != 0) {
            str14 = c19642811mR.LJFF;
        }
        if ((i & 64) != 0) {
            str13 = c19642811mR.LJI;
        }
        if ((i & 128) != 0) {
            z4 = c19642811mR.LJII;
        }
        if ((i & 256) != 0) {
            f2 = c19642811mR.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            str12 = c19642811mR.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            str11 = c19642811mR.LJIIJ;
        }
        if ((i & 2048) != 0) {
            str10 = c19642811mR.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            z3 = c19642811mR.LJIIL;
        }
        c19642811mR.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        return new C19642811mR(ID, str18, str17, str16, str15, str14, str13, z4, f2, str12, str11, str10, z3);
    }
}
