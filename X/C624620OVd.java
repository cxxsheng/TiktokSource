package X;

import com.bytedance.android.ec.common.api.UpdateLocalViewArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewOriginArgument;
import com.bytedance.android.ec.common.api.UpdateLocalViewType;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.data.api.IECBuyNowService;
import com.bytedance.android.shopping.model.PrefetchExtraParams;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624620OVd extends AbstractC2345681Gl9 {
    public final Function1<AbstractC2344901Gjt, Unit> c;
    public final Function0<List<C0OP6>> d;

    @Override // X.AbstractC2345681Gl9
    public final void LIZ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C624620OVd(Function1<? super AbstractC2344901Gjt, Unit> sendEvent, Function0<? extends List<? extends C0OP6>> currentPromotion) {
        super(0);
        Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
        Intrinsics.checkNotNullParameter(currentPromotion, "currentPromotion");
        this.c = sendEvent;
        this.d = currentPromotion;
    }

    public static void LJIIIIZZ(C0OP6 c0op6, BuyNowPrefetchType type) {
        IEShoppingService iEShoppingService;
        IECBuyNowService buyNowService;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c0op6 != null && (iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class)) != null && (buyNowService = iEShoppingService.getBuyNowService()) != null) {
            buyNowService.prefetchBuyNowOnLiveRoom(c0op6, new PrefetchExtraParams(null), type);
        }
    }

    public final void LJIIIZ(int i, int i2) {
        ECUrlModel detailCover;
        List<String> urlList;
        String str;
        List<C0OP6> listInvoke = this.d.invoke();
        if (listInvoke != null) {
            int i3 = 0;
            for (Object obj : listInvoke) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op6 = (C0OP6) obj;
                if (i <= i3 && i3 <= i2 && (detailCover = c0op6.getDetailCover()) != null && (urlList = detailCover.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                    ImageExtensionsKt.LJFF(str, new C1886380z4z("ec_live", "list_goods_detail_preload"), null, null, null, null, 120);
                }
                i3 = i4;
            }
        }
    }

    public final void LJIIJ(List<String> list, boolean z, UpdateLocalViewType updateType) {
        String promotionId;
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        if (list == null) {
            this.c.invoke(new AbstractC2344901Gjt() { // from class: X.1GjM
            });
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<C0OP6> listInvoke = this.d.invoke();
        if (listInvoke != null) {
            int i = 0;
            for (Object obj : listInvoke) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0OP6 c0op6 = (C0OP6) obj;
                if (z) {
                    promotionId = c0op6.getProductId();
                } else {
                    promotionId = c0op6.getPromotionId();
                }
                if (list.contains(promotionId)) {
                    arrayList.add(Integer.valueOf(i));
                }
                i = i2;
            }
        }
        Function1<AbstractC2344901Gjt, Unit> function1 = this.c;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new UpdateLocalViewArgument(((Number) it.next()).intValue(), updateType));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new UpdateLocalViewOriginArgument((String) it2.next(), z));
        }
        function1.invoke(new C2344561GjL(arrayList2, arrayList3));
    }
}
