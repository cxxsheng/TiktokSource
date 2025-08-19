package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductFormatGroup;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWF, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWF extends VOIdentifier {
    public final List<ECUrlModel> b;
    public final List<ProductFormatGroup> c;
    public final C0CSP d;
    public final C0CW7 e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWF)) {
            return false;
        }
        C0CWF c0cwf = (C0CWF) obj;
        return Intrinsics.areEqual(this.b, c0cwf.b) && Intrinsics.areEqual(this.c, c0cwf.c) && Intrinsics.areEqual(this.d, c0cwf.d) && Intrinsics.areEqual(this.e, c0cwf.e);
    }

    public final int hashCode() {
        List<ECUrlModel> list = this.b;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        C0CW7 c0cw7 = this.e;
        return iHashCode + (c0cw7 != null ? c0cw7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV3CommodityVO(commodityImages=");
        sb.append(this.b);
        sb.append(", productFormatGroup=");
        sb.append(this.c);
        sb.append(", categoryStyle=");
        sb.append(this.d);
        sb.append(", detailTopTagComponent=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CWF() {
        List<ECUrlModel> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        List<ProductFormatGroup> productFormatGroup = CollectionsKt__CollectionsKt.emptyList();
        C0CSQ categoryStyle = C0CSQ.LIZ;
        Intrinsics.checkNotNullParameter(productFormatGroup, "productFormatGroup");
        Intrinsics.checkNotNullParameter(categoryStyle, "categoryStyle");
        this.b = listEmptyList;
        this.c = productFormatGroup;
        this.d = categoryStyle;
        this.e = null;
    }
}
