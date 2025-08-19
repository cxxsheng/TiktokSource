package X;

import com.bytedance.android.ec.store.repository.dto.StoreV2CartsInfoDTO;
import com.bytedance.android.ec.store.repository.dto.StoreV2ProductListResponseDTO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598270NRu {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static StoreV2ProductListResponseVO LIZ(C598270NRu c598270NRu, StoreV2ProductListResponseDTO dto) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ?? EmptyList;
        int iIntValue;
        c598270NRu.getClass();
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? storeV2ProductListResponseVO = new StoreV2ProductListResponseVO();
        List<C598450NSm> goodTypes = dto.getGoodTypes();
        C0NS0 c0ns0LIZ = null;
        if (goodTypes != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(goodTypes, 10));
            Iterator it = goodTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(C598440NSl.LIZ((C598450NSm) it.next()));
            }
        } else {
            arrayList = null;
        }
        storeV2ProductListResponseVO.setGoodTypes(arrayList);
        List<C0NR7> sortTypes = dto.getSortTypes();
        if (sortTypes != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
            Iterator it2 = sortTypes.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C0NR6.LIZ((C0NR7) it2.next()));
            }
        } else {
            arrayList2 = null;
        }
        storeV2ProductListResponseVO.setSortTypes(arrayList2);
        List<C604900NhF> products = dto.getProducts();
        if (products != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            for (C604900NhF c604900NhF : products) {
                StoreV2ProductItemVO.R.getClass();
                EmptyList.add(C604890NhE.LIZIZ(c604900NhF));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        storeV2ProductListResponseVO.setProducts(EmptyList);
        storeV2ProductListResponseVO.setCursor(dto.getCursor());
        storeV2ProductListResponseVO.setHasMore(dto.getHasMore());
        storeV2ProductListResponseVO.setMaterialTitle(dto.getMaterialTitle());
        StoreV2CartsInfoDTO cartsInfo = dto.getCartsInfo();
        if (cartsInfo != null) {
            c0ns0LIZ = C598320NRz.LIZ(cartsInfo);
        }
        storeV2ProductListResponseVO.setCartsInfo(c0ns0LIZ);
        storeV2ProductListResponseVO.setLayoutType(dto.getLayout());
        Integer recommendModuleType = dto.getRecommendModuleType();
        if (recommendModuleType != null) {
            iIntValue = recommendModuleType.intValue();
        } else {
            iIntValue = 0;
        }
        storeV2ProductListResponseVO.setRecommendModuleType(iIntValue);
        storeV2ProductListResponseVO.setBottomModuleParams(dto.getBottomModuleParams());
        storeV2ProductListResponseVO.setInnerflowSchema(dto.getInnerflowSchema());
        List<C0NR2> selectButtons = dto.getSelectButtons();
        C598020NQv c598020NQv = new C598020NQv();
        c598020NQv.a = selectButtons;
        storeV2ProductListResponseVO.setDiscountFilterButtons(c598020NQv);
        storeV2ProductListResponseVO.setNextPageParams(dto.getNextPageParams());
        storeV2ProductListResponseVO.setStyleType(dto.getStyleType());
        storeV2ProductListResponseVO.setPickTypes(dto.getPickTypes());
        storeV2ProductListResponseVO.setBizExtra(dto.getBizExtra());
        String toast = dto.getToast();
        if (toast != null) {
            storeV2ProductListResponseVO.setToast(toast);
        }
        return storeV2ProductListResponseVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static StoreV2ProductListResponseVO LIZIZ(C598270NRu c598270NRu, StoreV2ProductListResponseDTO dto) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ?? EmptyList;
        int iIntValue;
        c598270NRu.getClass();
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? storeV2ProductListResponseVO = new StoreV2ProductListResponseVO();
        List<C598450NSm> goodTypes = dto.getGoodTypes();
        C0NS0 c0ns0LIZ = null;
        if (goodTypes != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(goodTypes, 10));
            Iterator it = goodTypes.iterator();
            while (it.hasNext()) {
                arrayList.add(C598440NSl.LIZ((C598450NSm) it.next()));
            }
        } else {
            arrayList = null;
        }
        storeV2ProductListResponseVO.setGoodTypes(arrayList);
        List<C0NR7> sortTypes = dto.getSortTypes();
        if (sortTypes != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
            Iterator it2 = sortTypes.iterator();
            while (it2.hasNext()) {
                arrayList2.add(C0NR6.LIZ((C0NR7) it2.next()));
            }
        } else {
            arrayList2 = null;
        }
        storeV2ProductListResponseVO.setSortTypes(arrayList2);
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
        storeV2ProductListResponseVO.setCursor(dto.getCursor());
        storeV2ProductListResponseVO.setHasMore(dto.getHasMore());
        storeV2ProductListResponseVO.setMaterialTitle(dto.getMaterialTitle());
        StoreV2CartsInfoDTO cartsInfo = dto.getCartsInfo();
        if (cartsInfo != null) {
            c0ns0LIZ = C598320NRz.LIZ(cartsInfo);
        }
        storeV2ProductListResponseVO.setCartsInfo(c0ns0LIZ);
        storeV2ProductListResponseVO.setLayoutType(dto.getLayout());
        Integer recommendModuleType = dto.getRecommendModuleType();
        if (recommendModuleType != null) {
            iIntValue = recommendModuleType.intValue();
        } else {
            iIntValue = 0;
        }
        storeV2ProductListResponseVO.setRecommendModuleType(iIntValue);
        storeV2ProductListResponseVO.setBottomModuleParams(dto.getBottomModuleParams());
        storeV2ProductListResponseVO.setInnerflowSchema(dto.getInnerflowSchema());
        List<C0NR2> selectButtons = dto.getSelectButtons();
        C598020NQv c598020NQv = new C598020NQv();
        c598020NQv.a = selectButtons;
        storeV2ProductListResponseVO.setDiscountFilterButtons(c598020NQv);
        storeV2ProductListResponseVO.setNextPageParams(dto.getNextPageParams());
        storeV2ProductListResponseVO.setStyleType(dto.getStyleType());
        storeV2ProductListResponseVO.setPickTypes(dto.getPickTypes());
        storeV2ProductListResponseVO.setBizExtra(dto.getBizExtra());
        String toast = dto.getToast();
        if (toast != null) {
            storeV2ProductListResponseVO.setToast(toast);
        }
        return storeV2ProductListResponseVO;
    }
}
