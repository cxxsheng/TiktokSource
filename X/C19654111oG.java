package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11oG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19654111oG implements DetailPageViewItemProps {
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
    public final C785300UkX LJIILIIL;
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19654111oG)) {
            return false;
        }
        C19654111oG c19654111oG = (C19654111oG) obj;
        return Intrinsics.areEqual(this.LIZ, c19654111oG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19654111oG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19654111oG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19654111oG.LIZLLL) && Intrinsics.areEqual(this.LJ, c19654111oG.LJ) && Intrinsics.areEqual(this.LJFF, c19654111oG.LJFF) && Intrinsics.areEqual(this.LJI, c19654111oG.LJI) && Intrinsics.areEqual(this.LJII, c19654111oG.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19654111oG.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19654111oG.LJIIIZ) && this.LJIIJ == c19654111oG.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c19654111oG.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19654111oG.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19654111oG.LJIILIIL) && this.LJIILJJIL == c19654111oG.LJIILJJIL;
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
        return "GameDetailLynxProps(ID=" + this.LIZ + ", componentId=" + this.LIZIZ + ", schema=" + this.LIZJ + ", lynxData=" + this.LIZLLL + ", commonData=" + this.LJ + ", promoterId=" + this.LJFF + ", gameId=" + this.LJI + ", gameName=" + this.LJII + ", enterFrom=" + this.LJIIIIZZ + ", reportParams=" + this.LJIIIZ + ", scene=" + this.LJIIJ + ", roomId=" + this.LJIIJJI + ", videoId=" + this.LJIIL + ", layoutStyle=" + this.LJIILIIL + ", isCacheData=" + this.LJIILJJIL + ')';
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return 1;
        }
        return LIZ().hashCode();
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public C19654111oG(String ID, String componentId, String schema, String lynxData, String commonData, String str, String str2, String str3, String str4, String str5, int i, String str6, String str7, C785300UkX layoutStyle, boolean z) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(layoutStyle, "layoutStyle");
        this.LIZ = ID;
        this.LIZIZ = componentId;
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
        this.LJIILIIL = layoutStyle;
        this.LJIILJJIL = z;
    }
}
