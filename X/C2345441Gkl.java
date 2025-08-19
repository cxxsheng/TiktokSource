package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.BizExtendParam;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1Gkl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345441Gkl {
    public static C2345421Gkj LIZ(C0OQA response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        C2345421Gkj c2345421Gkj = new C2345421Gkj();
        ArrayList arrayList = null;
        if (!ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
            Map<String, ECPromotion> mapLIZIZ = response.LIZIZ();
            if (mapLIZIZ != null) {
                arrayList = new ArrayList(mapLIZIZ.size());
                Iterator<Map.Entry<String, ECPromotion>> it = mapLIZIZ.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(C0OP7.LJ(it.next().getValue(), response.getServerTime()));
                }
            }
            c2345421Gkj.LIZ = arrayList;
            c2345421Gkj.LJII = -1;
            return c2345421Gkj;
        }
        Map<String, C0OPG> mapLIZJ = response.LIZJ();
        if (mapLIZJ != null) {
            arrayList = new ArrayList();
            Iterator<Map.Entry<String, C0OPG>> it2 = mapLIZJ.entrySet().iterator();
            while (it2.hasNext()) {
                ECUIPromotionV2 eCUIPromotionV2LIZ = C0OP9.LIZ(it2.next().getValue(), response.getLogId());
                if (eCUIPromotionV2LIZ != null) {
                    arrayList.add(eCUIPromotionV2LIZ);
                }
            }
        }
        c2345421Gkj.LIZ = arrayList;
        c2345421Gkj.LJII = -1;
        return c2345421Gkj;
    }

    public static C2345421Gkj LIZIZ(C2345451Gkm response) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ECUIPromotionV2 eCUIPromotionV2LIZ;
        Integer dynamicRecommendIndex;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Intrinsics.checkNotNullParameter(response, "response");
        C2345421Gkj c2345421Gkj = new C2345421Gkj();
        ArrayList arrayList5 = null;
        if (!ECLiveABUtils.INSTANCE.getEC_LIVE_LIST_USE_PROMOTION_V2()) {
            List<ECPromotion> listLJIIJJI = response.LJIIJJI();
            if (listLJIIJJI != null) {
                arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
                Iterator<T> it = listLJIIJJI.iterator();
                while (it.hasNext()) {
                    arrayList3.add(C0OP7.LJ((ECPromotion) it.next(), response.getServerTime()));
                }
            } else {
                arrayList3 = null;
            }
            c2345421Gkj.LIZ = arrayList3;
            List<ECPromotion> listLJIJ = response.LJIJ();
            if (listLJIJ != null) {
                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJ, 10));
                Iterator<T> it2 = listLJIJ.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(C0OP7.LJ((ECPromotion) it2.next(), response.getServerTime()));
                }
            } else {
                arrayList4 = null;
            }
            c2345421Gkj.LIZIZ = arrayList4;
            c2345421Gkj.LIZJ = C0OP7.LJ(response.LJIJJ(), response.getServerTime());
            ECUIPromotion eCUIPromotionLJ = C0OP7.LJ(response.LJIILL(), response.getServerTime());
            c2345421Gkj.LIZLLL = eCUIPromotionLJ;
            if (eCUIPromotionLJ != null) {
                eCUIPromotionLJ.setRelatedInfo(true);
            }
            List<ECPromotion> listLJIILIIL = response.LJIILIIL();
            if (listLJIILIIL != null) {
                ArrayList arrayList6 = new ArrayList();
                for (Object obj : listLJIILIIL) {
                    if (((ECPromotion) obj).dynamicRecommendIndex > 0) {
                        arrayList6.add(obj);
                    }
                }
                arrayList5 = new ArrayList();
                Iterator it3 = arrayList6.iterator();
                while (it3.hasNext()) {
                    ECUIPromotion eCUIPromotionLJ2 = C0OP7.LJ((ECPromotion) it3.next(), response.getServerTime());
                    if (eCUIPromotionLJ2 != null) {
                        eCUIPromotionLJ2.setRelatedInfo(true);
                        arrayList5.add(eCUIPromotionLJ2);
                    }
                }
            }
            c2345421Gkj.LJ = arrayList5;
            c2345421Gkj.LJFF = response.LJ();
        } else {
            List<C0OPG> listLJIIL = response.LJIIL();
            if (listLJIIL != null) {
                arrayList = new ArrayList();
                Iterator<T> it4 = listLJIIL.iterator();
                while (it4.hasNext()) {
                    ECUIPromotionV2 eCUIPromotionV2LIZ2 = C0OP9.LIZ((C0OPG) it4.next(), response.getLogId());
                    if (eCUIPromotionV2LIZ2 != null) {
                        arrayList.add(eCUIPromotionV2LIZ2);
                    }
                }
            } else {
                arrayList = null;
            }
            c2345421Gkj.LIZ = arrayList;
            List<C0OPG> listLJIJI = response.LJIJI();
            if (listLJIJI != null) {
                arrayList2 = new ArrayList();
                Iterator<T> it5 = listLJIJI.iterator();
                while (it5.hasNext()) {
                    ECUIPromotionV2 eCUIPromotionV2LIZ3 = C0OP9.LIZ((C0OPG) it5.next(), response.getLogId());
                    if (eCUIPromotionV2LIZ3 != null) {
                        arrayList2.add(eCUIPromotionV2LIZ3);
                    }
                }
            } else {
                arrayList2 = null;
            }
            c2345421Gkj.LIZIZ = arrayList2;
            C0OPG c0opgLJIJJLI = response.LJIJJLI();
            if (c0opgLJIJJLI != null) {
                eCUIPromotionV2LIZ = C0OP9.LIZ(c0opgLJIJJLI, response.getLogId());
            } else {
                eCUIPromotionV2LIZ = null;
            }
            c2345421Gkj.LIZJ = eCUIPromotionV2LIZ;
            ECUIPromotionV2 eCUIPromotionV2LIZ4 = C0OP9.LIZ(response.LJIILLIIL(), response.getLogId());
            c2345421Gkj.LIZLLL = eCUIPromotionV2LIZ4;
            if (eCUIPromotionV2LIZ4 != null) {
                eCUIPromotionV2LIZ4.setRelatedInfo(true);
            }
            List<C0OPG> listLJIILJJIL = response.LJIILJJIL();
            if (listLJIILJJIL != null) {
                ArrayList arrayList7 = new ArrayList();
                for (Object obj2 : listLJIILJJIL) {
                    BizExtendParam bizExtendParamLIZIZ = ((C0OPG) obj2).LIZIZ();
                    if (bizExtendParamLIZIZ != null && (dynamicRecommendIndex = bizExtendParamLIZIZ.getDynamicRecommendIndex()) != null && dynamicRecommendIndex.intValue() > 0) {
                        arrayList7.add(obj2);
                    }
                }
                arrayList5 = new ArrayList();
                Iterator it6 = arrayList7.iterator();
                while (it6.hasNext()) {
                    ECUIPromotionV2 eCUIPromotionV2LIZ5 = C0OP9.LIZ((C0OPG) it6.next(), response.getLogId());
                    if (eCUIPromotionV2LIZ5 != null) {
                        eCUIPromotionV2LIZ5.setRelatedInfo(true);
                        arrayList5.add(eCUIPromotionV2LIZ5);
                    }
                }
            }
            c2345421Gkj.LJ = arrayList5;
            c2345421Gkj.LJFF = response.LJ();
        }
        c2345421Gkj.LJI = response.LJIL();
        c2345421Gkj.LJII = response.LJIIIIZZ();
        c2345421Gkj.LJIIIIZZ = response.LJIIZILJ();
        c2345421Gkj.LJIIIZ = response.LIZ();
        if (!ECLiveABUtils.INSTANCE.getENABLE_REQUEST_INTERACTION()) {
            c2345421Gkj.LJIIJ = response.LJJ();
        }
        c2345421Gkj.LJIIJJI = response.LJFF();
        c2345421Gkj.LJIIL = response.LJII();
        c2345421Gkj.LJIILIIL = response.LJI();
        c2345421Gkj.LJIILJJIL = response.LIZJ();
        c2345421Gkj.LJIILL = response.LIZIZ();
        response.getLogId();
        c2345421Gkj.LJIILLIIL = response.LJIIIZ();
        c2345421Gkj.LJIIZILJ = response.LJIIJ();
        c2345421Gkj.LJIJJ = response.LIZLLL();
        return c2345421Gkj;
    }
}
