package X;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.shopping.api.ligo.api.event.LigoEvent;
import com.bytedance.android.shopping.ligo.container.event.LiveLigoListJumpToOtherPageEventData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0OQY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQY implements InterfaceC2346081Gln {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Function0<List<C0OP6>> LIZ;
    public final Function1<LigoEvent, Unit> LIZIZ;
    public final Map<String, C1GO1> LIZJ;

    static {
        new C0OQZ();
    }

    @Override // X.InterfaceC2346081Gln
    public final void LIZ() {
    }

    @Override // X.InterfaceC2346081Gln
    public final void LIZJ(List<? extends C0OP6> oldCategoryPromotions) {
        Intrinsics.checkNotNullParameter(oldCategoryPromotions, "oldCategoryPromotions");
        for (C0OP6 c0op6 : oldCategoryPromotions) {
            if (c0op6.getClientData().getBottomDynamicRegion() != null) {
                c0op6.getClientData().setBottomDynamicRegion(null);
            }
        }
        ((LinkedHashMap) this.LIZJ).clear();
        this.LIZIZ.invoke(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("live_tab", null)));
    }

    @Override // X.InterfaceC2346081Gln
    public final void LJ(List<? extends C0OP6> promotions) {
        C0OP6 next;
        ECUIPromotionClientData clientData;
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
            Object key = entry.getKey();
            DynamicRegion dynamicRegion = ((C1GO1) entry.getValue()).LIZ;
            Iterator<? extends C0OP6> it = promotions.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(C0OQZ.LIZ(next), key)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0OP6 c0op6 = next;
            if (c0op6 != null && (clientData = c0op6.getClientData()) != null) {
                clientData.setBottomDynamicRegion(dynamicRegion);
            }
        }
    }

    @Override // X.InterfaceC2346081Gln
    public final void LIZLLL(C0OP6 topPromotion) {
        C0OP6 c0op6;
        ECUIPromotionClientData clientData;
        Object orNull;
        ECUIPromotionClientData clientData2;
        Intrinsics.checkNotNullParameter(topPromotion, "topPromotion");
        String productId = topPromotion.getProductId();
        List listTake = CollectionsKt___CollectionsKt.take(this.LIZ.invoke(), 5);
        Iterator it = listTake.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C0OP6) it.next()).getProductId(), productId)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() > 0 && 1 != 0 && (c0op6 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(listTake, numValueOf.intValue())) != null && (clientData = c0op6.getClientData()) != null && clientData.getBottomDynamicRegion() != null) {
            C0OP6 c0op62 = (C0OP6) CollectionsKt___CollectionsKt.getOrNull(listTake, numValueOf.intValue());
            if (c0op62 != null && (clientData2 = c0op62.getClientData()) != null) {
                clientData2.setBottomDynamicRegion(null);
            }
            Iterator it2 = ((LinkedHashMap) this.LIZJ).entrySet().iterator();
            while (it2.hasNext()) {
                String uniqueKey = (String) ((Map.Entry) it2.next()).getKey();
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) uniqueKey, new char[]{'_'}, false, 0, 6, (Object) null);
                if (listSplit$default.size() != 3) {
                    orNull = null;
                } else {
                    orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
                }
                if (Intrinsics.areEqual(orNull, productId)) {
                    it2.remove();
                }
            }
            this.LIZIZ.invoke(new C2344881Gjr(new LiveLigoListJumpToOtherPageEventData("change_explain", productId)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0OQY(Function0<? extends List<? extends C0OP6>> getTotalPromotions, Function1<? super LigoEvent, Unit> sendLigoEvent) {
        Intrinsics.checkNotNullParameter(getTotalPromotions, "getTotalPromotions");
        Intrinsics.checkNotNullParameter(sendLigoEvent, "sendLigoEvent");
        this.LIZ = getTotalPromotions;
        this.LIZIZ = sendLigoEvent;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.InterfaceC2346081Gln
    public final void LIZIZ(List<? extends C0OP6> promotions, List<C0OQ3> removedPromotions) {
        Object obj;
        Object next;
        C0OP6 c0op6;
        ECUIPromotionClientData clientData;
        ECUIPromotionClientData clientData2;
        Intrinsics.checkNotNullParameter(promotions, "promotions");
        Intrinsics.checkNotNullParameter(removedPromotions, "removedPromotions");
        for (Map.Entry entry : ((LinkedHashMap) this.LIZJ).entrySet()) {
            Object key = entry.getKey();
            DynamicRegion dynamicRegion = ((C1GO1) entry.getValue()).LIZ;
            Iterator<T> it = promotions.iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(C0OQZ.LIZ((C0OP6) next), key)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0OP6 c0op62 = (C0OP6) next;
            if (c0op62 != null && (clientData2 = c0op62.getClientData()) != null) {
                clientData2.setBottomDynamicRegion(dynamicRegion);
            }
            Iterator<T> it2 = removedPromotions.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(C0OQZ.LIZ(((C0OQ3) next2).LIZIZ), key)) {
                    obj = next2;
                    break;
                }
            }
            C0OQ3 c0oq3 = (C0OQ3) obj;
            if (c0oq3 != null && (c0op6 = c0oq3.LIZIZ) != null && (clientData = c0op6.getClientData()) != null) {
                clientData.setBottomDynamicRegion(dynamicRegion);
            }
        }
    }
}
