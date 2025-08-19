package X;

import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623240OPv {
    public static final void LIZIZ(C0OP6 c0op6, C0OP6 c0op62) {
        String promotionId;
        if (c0op62.isOnTopExplaining()) {
            return;
        }
        String promotionId2 = c0op62.getPromotionId();
        if (c0op6 != null) {
            promotionId = c0op6.getPromotionId();
        } else {
            promotionId = null;
        }
        if (Intrinsics.areEqual(promotionId2, promotionId)) {
            c0op62.setExplainType(1);
        } else {
            c0op62.setExplainType(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public static Pair LIZ(C0OP6 c0op6, List list, List list2, List list3) {
        String promotionId;
        String promotionId2;
        String promotionId3;
        Intrinsics.checkNotNullParameter(list3, "list");
        ArrayList arrayList = new ArrayList();
        if (c0op6 != null) {
            arrayList.add(c0op6);
        }
        ArrayList arrayList2 = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0OP6 c0op62 = (C0OP6) it.next();
                String promotionId4 = c0op62.getPromotionId();
                if (c0op6 != null) {
                    promotionId3 = c0op6.getPromotionId();
                } else {
                    promotionId3 = null;
                }
                if (Intrinsics.areEqual(promotionId4, promotionId3)) {
                    arrayList2.add(new C0OQ3(c0op62, 0));
                } else {
                    arrayList.add(c0op62);
                }
            }
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3);
        ?? arrayList3 = new ArrayList();
        int i = 0;
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0OP6 c0op63 = (C0OP6) obj;
            if (!ECLiveABUtils.INSTANCE.getECOM_LIVE_FIX_RELATED_PROMOTION_LIST_UPDATE()) {
                String promotionId5 = c0op63.getPromotionId();
                if (c0op6 != null) {
                    promotionId2 = c0op6.getPromotionId();
                } else {
                    promotionId2 = null;
                }
                if (Intrinsics.areEqual(promotionId5, promotionId2)) {
                    c0op63.setExplainType(1);
                } else {
                    c0op63.setExplainType(0);
                }
            }
            if (i < 5 - arrayList.size() && !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.areEqual(((C0OP6) it2.next()).getPromotionId(), c0op63.getPromotionId())) {
                        arrayList2.add(new C0OQ3(c0op63, i));
                        break;
                    }
                }
                arrayList3.add(obj);
            } else {
                arrayList3.add(obj);
            }
            i = i2;
        }
        if (list2 != null) {
            arrayList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                C0OP6 c0op64 = (C0OP6) it3.next();
                String promotionId6 = c0op64.getPromotionId();
                if (c0op6 != null) {
                    promotionId = c0op6.getPromotionId();
                } else {
                    promotionId = null;
                }
                if (!Intrinsics.areEqual(promotionId6, promotionId)) {
                    Iterator it4 = arrayList3.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it4.hasNext()) {
                            C0OP6 c0op65 = (C0OP6) it4.next();
                            if (!c0op65.isDynamicRecommended() && c0op65.getRealIndex() >= c0op64.getDynamicRecommendIndex()) {
                                break;
                            }
                            i3++;
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i3);
                    if (numValueOf.intValue() > 0) {
                        arrayList3.add(numValueOf.intValue(), c0op64);
                    }
                } else {
                    arrayList2.add(new C0OQ3(c0op64, c0op64.getDynamicRecommendIndex()));
                }
            }
        }
        if (ECLiveABUtils.INSTANCE.getECOM_LIVE_FIX_RELATED_PROMOTION_LIST_UPDATE()) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                LIZIZ(c0op6, (C0OP6) it5.next());
            }
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                LIZIZ(c0op6, (C0OP6) it6.next());
            }
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                LIZIZ(c0op6, ((C0OQ3) it7.next()).LIZIZ);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList);
        arrayList4.addAll(arrayList3);
        return TuplesKt.to(arrayList4, arrayList2);
    }
}
