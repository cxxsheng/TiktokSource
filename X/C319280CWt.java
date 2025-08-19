package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319280CWt extends VOIdentifier {
    public static final C320540Caf f = new C320540Caf();
    public AnchorV4ShopAndStoreDisplay b;
    public AnchorV4ShopAndStoreMeta c;
    public final List<RecommendInShopProductStruct> d;
    public ComponentDTO e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319280CWt)) {
            return false;
        }
        C319280CWt c319280CWt = (C319280CWt) obj;
        return Intrinsics.areEqual(this.b, c319280CWt.b) && Intrinsics.areEqual(this.c, c319280CWt.c) && Intrinsics.areEqual(this.d, c319280CWt.d) && Intrinsics.areEqual(this.e, c319280CWt.e);
    }

    public final int hashCode() {
        AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay = this.b;
        int iHashCode = (anchorV4ShopAndStoreDisplay == null ? 0 : anchorV4ShopAndStoreDisplay.hashCode()) * 31;
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4ShopAndStoreMeta == null ? 0 : anchorV4ShopAndStoreMeta.hashCode())) * 31;
        List<RecommendInShopProductStruct> list = this.d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        ComponentDTO componentDTO = this.e;
        return iHashCode3 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ShopAndStoreVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", shopRecommends=");
        sb.append(this.d);
        sb.append(", component=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319280CWt() {
        this(null, null, null, null);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.e;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }

    public C319280CWt(AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay, AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta, List<RecommendInShopProductStruct> list, ComponentDTO componentDTO) {
        this.b = anchorV4ShopAndStoreDisplay;
        this.c = anchorV4ShopAndStoreMeta;
        this.d = list;
        this.e = componentDTO;
    }
}
