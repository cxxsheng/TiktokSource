package X;

import com.bytedance.android.ec.window.base.repository.dto.StoreV2CartsInfoDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductListResponseDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NT0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NT0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductListResponseVO] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [X.0NT4] */
    public static WindowV2ProductListResponseVO LIZ(WindowV2ProductListResponseDTO dto, boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ?? EmptyList;
        int iIntValue;
        QModel qModelLIZIZ;
        Intrinsics.checkNotNullParameter(dto, "dto");
        ?? windowV2ProductListResponseVO = new WindowV2ProductListResponseVO();
        List<C598580NSz> goodTypes = dto.getGoodTypes();
        C0NT4 c0nt4 = null;
        if (goodTypes != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(goodTypes, 10));
            for (C598580NSz dto2 : goodTypes) {
                Intrinsics.checkNotNullParameter(dto2, "dto");
                C0NT3 c0nt3 = new C0NT3();
                c0nt3.LIZ = dto2.LIZ();
                Intrinsics.checkNotNullParameter(dto2.LIZIZ(), "<set-?>");
                c0nt3.LIZIZ = dto2.LIZJ();
                arrayList.add(c0nt3);
            }
        } else {
            arrayList = null;
        }
        windowV2ProductListResponseVO.setGoodTypes(arrayList);
        List<C0NRB> sortTypes = dto.getSortTypes();
        if (sortTypes != null) {
            arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sortTypes, 10));
            Iterator it = sortTypes.iterator();
            while (it.hasNext()) {
                arrayList2.add(C0NRD.LIZ((C0NRB) it.next()));
            }
        } else {
            arrayList2 = null;
        }
        windowV2ProductListResponseVO.setSortTypes(arrayList2);
        List<WindowV2ProductItemDTO> products = dto.getProducts();
        if (products != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(products, 10));
            for (WindowV2ProductItemDTO windowV2ProductItemDTO : products) {
                if (z) {
                    qModelLIZIZ = C609030Nnu.LIZ(windowV2ProductItemDTO);
                } else {
                    qModelLIZIZ = C609020Nnt.LIZIZ(windowV2ProductItemDTO);
                }
                EmptyList.add(qModelLIZIZ);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        windowV2ProductListResponseVO.setProducts(EmptyList);
        windowV2ProductListResponseVO.setCursor(dto.getCursor());
        windowV2ProductListResponseVO.setHasMore(dto.getHasMore());
        windowV2ProductListResponseVO.setMaterialTitle(dto.getMaterialTitle());
        StoreV2CartsInfoDTO cartsInfo = dto.getCartsInfo();
        if (cartsInfo != null) {
            ?? r4 = new Object() { // from class: X.0NT4
                public static final /* synthetic */ int LIZ = 0;
            };
            cartsInfo.getJumpCartsUrl();
            cartsInfo.getProductNum();
            c0nt4 = r4;
        }
        windowV2ProductListResponseVO.setCartsInfo(c0nt4);
        windowV2ProductListResponseVO.setLayoutType(dto.getLayout());
        Integer recommendModuleType = dto.getRecommendModuleType();
        if (recommendModuleType != null) {
            iIntValue = recommendModuleType.intValue();
        } else {
            iIntValue = 0;
        }
        windowV2ProductListResponseVO.setRecommendModuleType(iIntValue);
        windowV2ProductListResponseVO.setBottomModuleParams(dto.getBottomModuleParams());
        windowV2ProductListResponseVO.setInnerflowSchema(dto.getInnerflowSchema());
        List<Object> selectButtons = dto.getSelectButtons();
        C0NT2 c0nt2 = new C0NT2();
        c0nt2.a = selectButtons;
        windowV2ProductListResponseVO.setDiscountFilterButtons(c0nt2);
        windowV2ProductListResponseVO.setNextPageParams(dto.getNextPageParams());
        windowV2ProductListResponseVO.setStyleType(dto.getStyleType());
        windowV2ProductListResponseVO.setPickTypes(dto.getPickTypes());
        windowV2ProductListResponseVO.setBizExtra(dto.getBizExtra());
        String toast = dto.getToast();
        if (toast != null) {
            windowV2ProductListResponseVO.setToast(toast);
        }
        return windowV2ProductListResponseVO;
    }
}
