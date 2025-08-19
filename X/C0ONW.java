package X;

import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.AuctionAtmosphereState;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.model.HotAtmosphereState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ONW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ONW {
    public final C0ONV LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;
    public final boolean LJII;
    public final ECPromotionAuctionInfo LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final HotAtmosphereState LJIIJJI;
    public final AuctionAtmosphereState LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ONW)) {
            return false;
        }
        C0ONW c0onw = (C0ONW) obj;
        return Intrinsics.areEqual(this.LIZ, c0onw.LIZ) && this.LIZIZ == c0onw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0onw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0onw.LIZLLL) && Intrinsics.areEqual(this.LJ, c0onw.LJ) && this.LJFF == c0onw.LJFF && this.LJI == c0onw.LJI && this.LJII == c0onw.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0onw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0onw.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0onw.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        ECPromotionAuctionInfo eCPromotionAuctionInfo = this.LJIIIIZZ;
        return ((((iHashCode + (eCPromotionAuctionInfo == null ? 0 : eCPromotionAuctionInfo.hashCode())) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "PromotionImageModel(promotionImage=" + this.LIZ + ", bindType=" + this.LIZIZ + ", style=" + this.LIZJ + ", promotionId=" + this.LIZLLL + ", productId=" + this.LJ + ", isExplain=" + this.LJFF + ", ironIndex=" + this.LJI + ", isAuction=" + this.LJII + ", auctionInfo=" + this.LJIIIIZZ + ", roomId=" + this.LJIIIZ + ", roomUniqueKey=" + this.LJIIJ + ')';
    }

    public C0ONW(C0ONV promotionImage, UpdateType bindType, C0OIG style, String promotionId, String productId, boolean z, int i, boolean z2, ECPromotionAuctionInfo eCPromotionAuctionInfo, String roomId, String roomUniqueKey) {
        Intrinsics.checkNotNullParameter(promotionImage, "promotionImage");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        this.LIZ = promotionImage;
        this.LIZIZ = bindType;
        this.LIZJ = style;
        this.LIZLLL = promotionId;
        this.LJ = productId;
        this.LJFF = z;
        this.LJI = i;
        this.LJII = z2;
        this.LJIIIIZZ = eCPromotionAuctionInfo;
        this.LJIIIZ = roomId;
        this.LJIIJ = roomUniqueKey;
        this.LJIIJJI = new HotAtmosphereState();
        this.LJIIL = new AuctionAtmosphereState();
    }
}
