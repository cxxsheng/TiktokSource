package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondGuideTipVO;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976630bPe {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("aweme_info")
    public Aweme LIZIZ;

    @SerializedName("dynamic_info")
    public final NearbyC2DynamicCard LIZJ;

    @SerializedName("node_info")
    public final DiamondGuideTipVO LIZLLL;

    @SerializedName("frame_attr")
    public final CardFrameAttr LJ;

    @SerializedName("latest_impression_transport_info")
    public final String LJFF;

    @SerializedName("sub_type")
    public String LJI;

    @SerializedName("style")
    public C1910480zhr LJII;

    @SerializedName("schema")
    public String LJIIIIZZ;

    @SerializedName("show_style")
    public C976640bPf LJIIIZ;

    @SerializedName("feed_card_update_req")
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C976630bPe)) {
            return false;
        }
        C976630bPe c976630bPe = (C976630bPe) obj;
        return this.LIZ == c976630bPe.LIZ && Intrinsics.areEqual(this.LIZIZ, c976630bPe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c976630bPe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c976630bPe.LIZLLL) && Intrinsics.areEqual(this.LJ, c976630bPe.LJ) && Intrinsics.areEqual(this.LJFF, c976630bPe.LJFF) && Intrinsics.areEqual(this.LJI, c976630bPe.LJI) && Intrinsics.areEqual(this.LJII, c976630bPe.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c976630bPe.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c976630bPe.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c976630bPe.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        NearbyC2DynamicCard nearbyC2DynamicCard = this.LIZJ;
        int iHashCode2 = (iHashCode + (nearbyC2DynamicCard == null ? 0 : nearbyC2DynamicCard.hashCode())) * 31;
        DiamondGuideTipVO diamondGuideTipVO = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (diamondGuideTipVO == null ? 0 : diamondGuideTipVO.hashCode())) * 31;
        CardFrameAttr cardFrameAttr = this.LJ;
        int iHashCode4 = (iHashCode3 + (cardFrameAttr == null ? 0 : cardFrameAttr.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1910480zhr c1910480zhr = this.LJII;
        int iHashCode7 = (iHashCode6 + (c1910480zhr == null ? 0 : c1910480zhr.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C976640bPf c976640bPf = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c976640bPf == null ? 0 : c976640bPf.hashCode())) * 31;
        String str4 = this.LJIIJ;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "NearbyGrouponCard(type=" + this.LIZ + ", aweme=" + this.LIZIZ + ", dynamicInfo=" + this.LIZJ + ", nodeInfo=" + this.LIZLLL + ", frameAttrs=" + this.LJ + ", latestImpressionTransportInfo=" + this.LJFF + ", subType=" + this.LJI + ", style=" + this.LJII + ", schema=" + this.LJIIIIZZ + ", showStyle=" + this.LJIIIZ + ", feedCardUpdateReq=" + this.LJIIJ + ')';
    }

    public final Aweme LIZ() {
        return this.LIZIZ;
    }

    public final NearbyC2DynamicCard LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final CardFrameAttr LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final DiamondGuideTipVO LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final C976640bPf LJII() {
        return this.LJIIIZ;
    }

    public final C1910480zhr LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public C976630bPe() {
        this(0, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIIJ(Aweme aweme) {
        this.LIZIZ = aweme;
    }

    public final void LJIIJJI(String str) {
        this.LJIIIIZZ = str;
    }

    public final void LJIIL(C1910480zhr c1910480zhr) {
        this.LJII = c1910480zhr;
    }

    public final void LJIILIIL(String str) {
        this.LJI = str;
    }

    public C976630bPe(int i, Aweme aweme, NearbyC2DynamicCard nearbyC2DynamicCard, DiamondGuideTipVO diamondGuideTipVO, CardFrameAttr cardFrameAttr, String str, String str2, C1910480zhr c1910480zhr, String str3, C976640bPf c976640bPf, String str4) {
        this.LIZ = i;
        this.LIZIZ = aweme;
        this.LIZJ = nearbyC2DynamicCard;
        this.LIZLLL = diamondGuideTipVO;
        this.LJ = cardFrameAttr;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = c1910480zhr;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = c976640bPf;
        this.LJIIJ = str4;
    }
}
