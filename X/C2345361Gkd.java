package X;

import Y.AObjectS181S0100000_44;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.LivePromotionListParams;
import com.bytedance.android.livesdk.livecommerce.promotionlist.model.LivePromotionPageBottomData;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoEventSource;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoStrategyService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gkd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345361Gkd extends AbstractC2345681Gl9 implements C0OKN {
    public final Function0<LivePromotionListParams> c;
    public final Function0<List<C0OP6>> d;
    public final Function0<C0OP6> e;
    public final Function0<PromotionCategory> f;
    public final Function0<C622090OLk> g;
    public final Function0<C0OV6> h;
    public volatile boolean i;
    public final MutableLiveData<LivePromotionPageBottomData> j;
    public final MutableLiveData k;
    public boolean l;

    @Override // X.C0OKN
    public final C0OV6 LIZIZ() {
        return this.h.invoke();
    }

    @Override // X.C0OKN
    public final C622090OLk LJJIII() {
        return this.g.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0OKN
    public final C0OKM LJFF() {
        LivePromotionPageBottomData livePromotionPageBottomData = (LivePromotionPageBottomData) this.k.getValue();
        if (livePromotionPageBottomData != null) {
            return livePromotionPageBottomData.getBottomInfo();
        }
        return null;
    }

    @Override // X.C0OKN
    public final String getRoomId() {
        LivePromotionListParams livePromotionListParamsInvoke = this.c.invoke();
        if (livePromotionListParamsInvoke != null) {
            return livePromotionListParamsInvoke.getRoomId();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0OKN
    public final boolean LIZJ() {
        LivePromotionPageBottomData livePromotionPageBottomData;
        C0OKM bottomInfo;
        if (this.f.invoke() == null || ((livePromotionPageBottomData = (LivePromotionPageBottomData) this.k.getValue()) != null && (bottomInfo = livePromotionPageBottomData.getBottomInfo()) != null && bottomInfo.LIZLLL())) {
            return true;
        }
        PromotionCategory promotionCategoryInvoke = this.f.invoke();
        if (promotionCategoryInvoke != null && promotionCategoryInvoke.isAllTab()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0OKN
    public final String LJ() {
        boolean z;
        LivePromotionPageBottomData livePromotionPageBottomData;
        if (this.f.invoke() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && (livePromotionPageBottomData = (LivePromotionPageBottomData) this.k.getValue()) != null && livePromotionPageBottomData.getBottomInfo() != null) {
            LivePromotionPageBottomData livePromotionPageBottomData2 = (LivePromotionPageBottomData) this.k.getValue();
            if (livePromotionPageBottomData2 == null) {
                return null;
            }
            return livePromotionPageBottomData2.getBottomRecommendTitle();
        }
        LivePromotionPageBottomData livePromotionPageBottomData3 = (LivePromotionPageBottomData) this.k.getValue();
        if (livePromotionPageBottomData3 == null) {
            return null;
        }
        return livePromotionPageBottomData3.getBottomTitle();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // X.C0OKN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> LJI() {
        /*
            r3 = this;
            kotlin.jvm.functions.Function0<com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory> r0 = r3.f
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory r0 = (com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory) r0
            if (r0 == 0) goto L15
            boolean r1 = r0.isAllTab()
            r0 = 1
            if (r1 != r0) goto L15
        L11:
            r2 = 0
            if (r0 == 0) goto L17
            return r2
        L15:
            r0 = 0
            goto L11
        L17:
            kotlin.jvm.functions.Function0<java.util.List<X.0OP6>> r0 = r3.d
            java.lang.Object r1 = r0.invoke()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L44
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L30:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r1.next()
            X.0OP6 r0 = (X.C0OP6) r0
            java.lang.String r0 = r0.getProductId()
            r2.add(r0)
            goto L30
        L44:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2345361Gkd.LJI():java.util.List");
    }

    @Override // X.C0OKN
    public final void LJII(boolean z) {
        ILigoStrategyService iLigoStrategyService;
        ILigoEventSource iLigoEventSourceWithCustomEventSource;
        if (this.l != z) {
            this.l = z;
            if (z && (iLigoStrategyService = (ILigoStrategyService) ECSdk.INSTANCE.getService(ILigoStrategyService.class)) != null && (iLigoEventSourceWithCustomEventSource = iLigoStrategyService.withCustomEventSource("live")) != null) {
                iLigoEventSourceWithCustomEventSource.sendEvent("list_footer_show", new JSONObject());
            }
        }
    }

    @Override // X.C0OKN
    public final void LIZLLL(LifecycleOwner lifecycleOwner, Function1<? super C0OKM, Unit> listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.observe(lifecycleOwner, new AObjectS181S0100000_44(listener, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2345361Gkd(Function0<LivePromotionListParams> params, Function0<? extends List<? extends C0OP6>> currentPromotions, Function0<? extends C0OP6> getRecentExplainPromotion, Function0<PromotionCategory> getCurrentCategory, Function0<C622090OLk> promotionListParams, Function0<C0OV6> roomContextController) {
        super(0);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(currentPromotions, "currentPromotions");
        Intrinsics.checkNotNullParameter(getRecentExplainPromotion, "getRecentExplainPromotion");
        Intrinsics.checkNotNullParameter(getCurrentCategory, "getCurrentCategory");
        Intrinsics.checkNotNullParameter(promotionListParams, "promotionListParams");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.c = params;
        this.d = currentPromotions;
        this.e = getRecentExplainPromotion;
        this.f = getCurrentCategory;
        this.g = promotionListParams;
        this.h = roomContextController;
        MutableLiveData<LivePromotionPageBottomData> mutableLiveData = new MutableLiveData<>();
        this.j = mutableLiveData;
        this.k = mutableLiveData;
    }
}
