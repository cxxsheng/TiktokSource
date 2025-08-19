package X;

import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469990oFO {
    public static final List<ProductLabelInfo> LIZ(ShelfCardInfo cardInfo) {
        InterfaceC1162704Zy<C1470000oFP> interfaceC1162704ZyBl1;
        C1470000oFP value;
        Map<Long, C1470010oFQ> mapLIZ;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        C1470010oFQ c1470010oFQ = null;
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyBl1 = c1469760oF1LIZ.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null && (mapLIZ = value.LIZ()) != null) {
            c1470010oFQ = mapLIZ.get(Long.valueOf(cardInfo.getCardId()));
        }
        return LIZIZ(cardInfo, c1470010oFQ);
    }

    public static final List<ProductLabelInfo> LIZIZ(ShelfCardInfo cardInfo, C1470010oFQ c1470010oFQ) {
        List<ProductLabelInfo> listEmptyList;
        List<ProductLabelInfo> listEmptyList2;
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        ProductInfo productInfo = cardInfo.getProductInfo();
        if (productInfo == null || (listEmptyList = productInfo.e) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (c1470010oFQ == null || (listEmptyList2 = c1470010oFQ.LIZ()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            C1473310oKk c1473310oKk = C1473310oKk.LIZIZ;
            C1473310oKk c1473310oKk2 = C1473310oKk.LIZIZ;
            if (c1473310oKk2.LJII() && c1473310oKk2.LJIIIZ()) {
                arrayList.addAll(listEmptyList);
            }
            arrayList.addAll(listEmptyList2);
            ArrayList arrayList2 = new ArrayList();
            List<Integer> listLJIILLIIL = C1470590oGM.LIZ.getValue().LJIILLIIL();
            if (listLJIILLIIL != null) {
                Iterator<T> it = listLJIILLIIL.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (((ProductLabelInfo) next).h == iIntValue) {
                                if (next != null) {
                                    arrayList2.add(next);
                                }
                            }
                        }
                    }
                }
            }
            if (arrayList2.size() > 3) {
                return arrayList2.subList(0, 3);
            }
            return arrayList2;
        }
        return listEmptyList;
    }
}
