package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650011nb implements DetailPageViewItemProps {
    public final String LIZ;
    public final JSONObject LIZIZ;
    public final C19626811jr LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final UniversalBtnConfig LJIIJJI;
    public final UniversalBtnConfig LJIIL;
    public final UniversalBtnConfig LJIILIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19650011nb)) {
            return false;
        }
        C19650011nb c19650011nb = (C19650011nb) obj;
        return Intrinsics.areEqual(this.LIZ, c19650011nb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19650011nb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19650011nb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19650011nb.LIZLLL) && Intrinsics.areEqual(this.LJ, c19650011nb.LJ) && Intrinsics.areEqual(this.LJFF, c19650011nb.LJFF) && Intrinsics.areEqual(this.LJI, c19650011nb.LJI) && Intrinsics.areEqual(this.LJII, c19650011nb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19650011nb.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19650011nb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19650011nb.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19650011nb.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19650011nb.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19650011nb.LJIILIIL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 46;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        JSONObject jSONObject = this.LIZIZ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (universalBtnConfig == null ? 0 : universalBtnConfig.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (universalBtnConfig2 == null ? 0 : universalBtnConfig2.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig3 = this.LJIILIIL;
        return iHashCode13 + (universalBtnConfig3 != null ? universalBtnConfig3.hashCode() : 0);
    }

    public final String toString() {
        return "NewCommentProps(ID=" + this.LIZ + ", rawData=" + this.LIZIZ + ", commonParams=" + this.LIZJ + ", isSingleButton=" + this.LIZLLL + ", isCompleted=" + this.LJ + ", nodeSelector=" + this.LJFF + ", evaluationId=" + this.LJI + ", iconUrl=" + this.LJII + ", commentButtonSchema=" + this.LJIIIIZZ + ", openWriteCommentUrl=" + this.LJIIIZ + ", openCommentDetailUrl=" + this.LJIIJ + ", unCommentStyle=" + this.LJIIJJI + ", commentStyle=" + this.LJIIL + ", commentDoubleStyle=" + this.LJIILIIL + ')';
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

    public C19650011nb(String ID, JSONObject jSONObject, C19626811jr c19626811jr, Boolean bool, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, UniversalBtnConfig universalBtnConfig, UniversalBtnConfig universalBtnConfig2, UniversalBtnConfig universalBtnConfig3) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = jSONObject;
        this.LIZJ = c19626811jr;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = str5;
        this.LJIIJ = str6;
        this.LJIIJJI = universalBtnConfig;
        this.LJIIL = universalBtnConfig2;
        this.LJIILIIL = universalBtnConfig3;
    }
}
