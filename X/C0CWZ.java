package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailCombinePropertiesComponent;
import com.bytedance.android.shopping.anchorv3.repository.dto.DetailTagCard;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWZ extends VOIdentifier {
    public final ECUrlModel b;
    public final List<ProductFormatGroup> c;
    public final C0CSP d;
    public final C0CW7 e;
    public final DetailCombinePropertiesComponent f;
    public final String g;
    public final DetailTagCard h;

    public C0CWZ() {
        this(null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWZ)) {
            return false;
        }
        C0CWZ c0cwz = (C0CWZ) obj;
        return Intrinsics.areEqual(this.b, c0cwz.b) && Intrinsics.areEqual(this.c, c0cwz.c) && Intrinsics.areEqual(this.d, c0cwz.d) && Intrinsics.areEqual(this.e, c0cwz.e) && Intrinsics.areEqual(this.f, c0cwz.f) && Intrinsics.areEqual(this.g, c0cwz.g) && Intrinsics.areEqual(this.h, c0cwz.h);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.b;
        int iHashCode = (((((eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        C0CW7 c0cw7 = this.e;
        int iHashCode2 = (iHashCode + (c0cw7 == null ? 0 : c0cw7.hashCode())) * 31;
        DetailCombinePropertiesComponent detailCombinePropertiesComponent = this.f;
        int iHashCode3 = (iHashCode2 + (detailCombinePropertiesComponent == null ? 0 : detailCombinePropertiesComponent.hashCode())) * 31;
        String str = this.g;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        DetailTagCard detailTagCard = this.h;
        return iHashCode4 + (detailTagCard != null ? detailTagCard.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4DetailHeadVO(headerImage=");
        sb.append(this.b);
        sb.append(", productFormatGroup=");
        sb.append(this.c);
        sb.append(", categoryStyle=");
        sb.append(this.d);
        sb.append(", detailTopTagComponent=");
        sb.append(this.e);
        sb.append(", combineProperties=");
        sb.append(this.f);
        sb.append(", jumpUrl=");
        sb.append(this.g);
        sb.append(", tagCard=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        return ComponentIDs.DETAIL_HEAD.getId();
    }

    public C0CWZ(ECUrlModel eCUrlModel, List productFormatGroup, C0CW7 c0cw7, DetailCombinePropertiesComponent detailCombinePropertiesComponent, String str, DetailTagCard detailTagCard, int i) {
        C0CSQ categoryStyle;
        eCUrlModel = (i & 1) != 0 ? null : eCUrlModel;
        productFormatGroup = (i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : productFormatGroup;
        if ((i & 4) != 0) {
            categoryStyle = C0CSQ.LIZ;
        } else {
            categoryStyle = null;
        }
        c0cw7 = (i & 8) != 0 ? null : c0cw7;
        detailCombinePropertiesComponent = (i & 16) != 0 ? null : detailCombinePropertiesComponent;
        str = (i & 32) != 0 ? null : str;
        detailTagCard = (i & 64) != 0 ? null : detailTagCard;
        Intrinsics.checkNotNullParameter(productFormatGroup, "productFormatGroup");
        Intrinsics.checkNotNullParameter(categoryStyle, "categoryStyle");
        this.b = eCUrlModel;
        this.c = productFormatGroup;
        this.d = categoryStyle;
        this.e = c0cw7;
        this.f = detailCombinePropertiesComponent;
        this.g = str;
        this.h = detailTagCard;
        C327300ClZ.i.getClass();
        scrollConfig("id_detail", C327300ClZ.k);
    }
}
