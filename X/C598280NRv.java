package X;

import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.shopping.store.repository.dto.StoreV3SearchResponseExpDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598280NRv {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static StoreV2ProductListResponseVO LIZ(StoreV3SearchResponseExpDTO dto) {
        ArrayList arrayList;
        ?? EmptyList;
        ?? EmptyList2;
        long jIntValue;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? storeV2ProductListResponseVO = new StoreV2ProductListResponseVO();
        List<C0NR7> sortTypes = dto.getSortTypes();
        if (sortTypes != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
            Iterator it = sortTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(C0NR6.LIZ((C0NR7) it.next()));
            }
        } else {
            arrayList = null;
        }
        storeV2ProductListResponseVO.setSortTypes(arrayList);
        List<C604900NhF> products = dto.getProducts();
        if (products != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            for (C604900NhF c604900NhF : products) {
                StoreV2ProductItemVO.R.getClass();
                EmptyList.add(C604890NhE.LIZLLL(c604900NhF));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        storeV2ProductListResponseVO.setProducts(EmptyList);
        List<C604900NhF> recommendProducts = dto.getRecommendProducts();
        if (recommendProducts != null) {
            EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(recommendProducts, 10));
            Iterator it2 = recommendProducts.iterator();
            while (it2.hasNext()) {
                EmptyList2.add(C604910NhG.LIZIZ((C604900NhF) it2.next()));
            }
        } else {
            EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        storeV2ProductListResponseVO.setRecommendProducts(EmptyList2);
        Integer cursor = dto.getCursor();
        if (cursor != null) {
            jIntValue = cursor.intValue();
        } else {
            jIntValue = 0;
        }
        storeV2ProductListResponseVO.setCursor(jIntValue);
        Boolean hasMore = dto.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        storeV2ProductListResponseVO.setHasMore(zBooleanValue);
        return storeV2ProductListResponseVO;
    }
}
