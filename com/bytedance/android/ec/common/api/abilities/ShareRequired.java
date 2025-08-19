package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.android.ec.model.ECUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShareRequired {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final ECUrlModel LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final Integer LJIIL;
    public final String LJIILIIL;
    public final Integer LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareRequired)) {
            return false;
        }
        ShareRequired shareRequired = (ShareRequired) obj;
        return Intrinsics.areEqual(this.LIZ, shareRequired.LIZ) && Intrinsics.areEqual(this.LIZIZ, shareRequired.LIZIZ) && Intrinsics.areEqual(this.LIZJ, shareRequired.LIZJ) && Intrinsics.areEqual(this.LIZLLL, shareRequired.LIZLLL) && this.LJ == shareRequired.LJ && Intrinsics.areEqual(this.LJFF, shareRequired.LJFF) && Intrinsics.areEqual(this.LJI, shareRequired.LJI) && Intrinsics.areEqual(this.LJII, shareRequired.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, shareRequired.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, shareRequired.LJIIIZ) && this.LJIIJ == shareRequired.LJIIJ && this.LJIIJJI == shareRequired.LJIIJJI && Intrinsics.areEqual(this.LJIIL, shareRequired.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, shareRequired.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, shareRequired.LJIILJJIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        int iHashCode2 = (((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ) * 31;
        long j2 = this.LJIIJJI;
        int i = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.LJIIL;
        int iHashCode3 = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LJIILJJIL;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "ShareRequired(sourcePage=" + this.LIZ + ", detailUrl=" + this.LIZIZ + ", shareTemplate=" + this.LIZJ + ", title=" + this.LIZLLL + ", price=" + this.LJ + ", image=" + this.LJFF + ", promotionId=" + this.LJI + ", productId=" + this.LJII + ", shopId=" + this.LJIIIIZZ + ", shareActionType=" + this.LJIIIZ + ", visitorCount=" + this.LJIIJ + ", promotionSource=" + this.LJIIJJI + ", requestPage=" + this.LJIIL + ", channelId=" + this.LJIILIIL + ", channelType=" + this.LJIILJJIL + ')';
    }

    public final String getChannelId() {
        return this.LJIILIIL;
    }

    public final Integer getChannelType() {
        return this.LJIILJJIL;
    }

    public final String getDetailUrl() {
        return this.LIZIZ;
    }

    public final ECUrlModel getImage() {
        return this.LJFF;
    }

    public final long getPrice() {
        return this.LJ;
    }

    public final String getProductId() {
        return this.LJII;
    }

    public final String getPromotionId() {
        return this.LJI;
    }

    public final long getPromotionSource() {
        return this.LJIIJJI;
    }

    public final Integer getRequestPage() {
        return this.LJIIL;
    }

    public final String getShareActionType() {
        return this.LJIIIZ;
    }

    public final String getShareTemplate() {
        return this.LIZJ;
    }

    public final String getShopId() {
        return this.LJIIIIZZ;
    }

    public final String getSourcePage() {
        return this.LIZ;
    }

    public final String getTitle() {
        return this.LIZLLL;
    }

    public final int getVisitorCount() {
        return this.LJIIJ;
    }

    public ShareRequired(String sourcePage, String detailUrl, String shareTemplate, String title, long j, ECUrlModel image, String promotionId, String productId, String shopId, String shareActionType, int i, long j2, Integer num, String str, Integer num2) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(detailUrl, "detailUrl");
        Intrinsics.checkNotNullParameter(shareTemplate, "shareTemplate");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(shareActionType, "shareActionType");
        this.LIZ = sourcePage;
        this.LIZIZ = detailUrl;
        this.LIZJ = shareTemplate;
        this.LIZLLL = title;
        this.LJ = j;
        this.LJFF = image;
        this.LJI = promotionId;
        this.LJII = productId;
        this.LJIIIIZZ = shopId;
        this.LJIIIZ = shareActionType;
        this.LJIIJ = i;
        this.LJIIJJI = j2;
        this.LJIIL = num;
        this.LJIILIIL = str;
        this.LJIILJJIL = num2;
    }
}
