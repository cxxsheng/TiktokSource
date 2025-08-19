package X;

import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.Product3DEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.ProductArEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionReplayInfo;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2E, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2E extends VOIdentifier {
    public final List<C0CYD> b;
    public final C292260BQv c;
    public final PromotionReplayInfo d;
    public final Product3DEntryStruct e;
    public final ProductArEntryStruct f;
    public final PlayInfo g;
    public final ECUrlModel h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2E)) {
            return false;
        }
        C0D2E c0d2e = (C0D2E) obj;
        return Intrinsics.areEqual(this.b, c0d2e.b) && Intrinsics.areEqual(this.c, c0d2e.c) && Intrinsics.areEqual(this.d, c0d2e.d) && Intrinsics.areEqual(this.e, c0d2e.e) && Intrinsics.areEqual(this.f, c0d2e.f) && Intrinsics.areEqual(this.g, c0d2e.g) && Intrinsics.areEqual(this.h, c0d2e.h);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        C292260BQv c292260BQv = this.c;
        int iHashCode2 = (iHashCode + (c292260BQv == null ? 0 : c292260BQv.hashCode())) * 31;
        PromotionReplayInfo promotionReplayInfo = this.d;
        int iHashCode3 = (iHashCode2 + (promotionReplayInfo == null ? 0 : promotionReplayInfo.hashCode())) * 31;
        Product3DEntryStruct product3DEntryStruct = this.e;
        int iHashCode4 = (iHashCode3 + (product3DEntryStruct == null ? 0 : product3DEntryStruct.hashCode())) * 31;
        ProductArEntryStruct productArEntryStruct = this.f;
        int iHashCode5 = (iHashCode4 + (productArEntryStruct == null ? 0 : productArEntryStruct.hashCode())) * 31;
        PlayInfo playInfo = this.g;
        int iHashCode6 = (iHashCode5 + (playInfo == null ? 0 : playInfo.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.h;
        return iHashCode6 + (eCUrlModel != null ? eCUrlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderBannerVO(images=");
        sb.append(this.b);
        sb.append(", liveVO=");
        sb.append(this.c);
        sb.append(", replayInfo=");
        sb.append(this.d);
        sb.append(", m3DEntryInfo=");
        sb.append(this.e);
        sb.append(", arEntryInfo=");
        sb.append(this.f);
        sb.append(", productVideo=");
        sb.append(this.g);
        sb.append(", atmosphereImage=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D2E(List<C0CYD> images, C292260BQv c292260BQv, PromotionReplayInfo promotionReplayInfo, Product3DEntryStruct product3DEntryStruct, ProductArEntryStruct productArEntryStruct, PlayInfo playInfo, ECUrlModel eCUrlModel) {
        Intrinsics.checkNotNullParameter(images, "images");
        this.b = images;
        this.c = c292260BQv;
        this.d = promotionReplayInfo;
        this.e = product3DEntryStruct;
        this.f = productArEntryStruct;
        this.g = playInfo;
        this.h = eCUrlModel;
    }
}
