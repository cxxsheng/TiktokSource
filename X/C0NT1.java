package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV3SearchResponseExpDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NT1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NT1 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO] */
    public static WindowV2ProductListResponseVO LIZ(WindowV3SearchResponseExpDTO dto) {
        ArrayList arrayList;
        ?? EmptyList;
        ?? EmptyList2;
        long jIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? windowV2ProductListResponseVO = new WindowV2ProductListResponseVO();
        List<C0NRB> sortTypes = dto.getSortTypes();
        if (sortTypes != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
            Iterator it = sortTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(C0NRD.LIZ((C0NRB) it.next()));
            }
        } else {
            arrayList = null;
        }
        windowV2ProductListResponseVO.setSortTypes(arrayList);
        List<WindowV2ProductItemDTO> products = dto.getProducts();
        if (products != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            Iterator it2 = products.iterator();
            while (it2.hasNext()) {
                EmptyList.add(C609020Nnt.LIZIZ((WindowV2ProductItemDTO) it2.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        windowV2ProductListResponseVO.setProducts(EmptyList);
        List<WindowV2ProductItemDTO> recommendProducts = dto.getRecommendProducts();
        if (recommendProducts != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(recommendProducts, 10));
            Iterator it3 = recommendProducts.iterator();
            while (it3.hasNext()) {
                EmptyList2.add(C609030Nnu.LIZ((WindowV2ProductItemDTO) it3.next()));
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        windowV2ProductListResponseVO.setRecommendProducts(EmptyList2);
        Integer cursor = dto.getCursor();
        if (cursor != null) {
            jIntValue = cursor.intValue();
        } else {
            jIntValue = 0;
        }
        windowV2ProductListResponseVO.setCursor(jIntValue);
        Boolean hasMore = dto.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        windowV2ProductListResponseVO.setHasMore(zBooleanValue);
        return windowV2ProductListResponseVO;
    }
}
