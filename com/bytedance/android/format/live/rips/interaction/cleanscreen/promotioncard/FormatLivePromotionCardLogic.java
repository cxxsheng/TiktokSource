package com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard;

import X.C11HH;
import X.C11HI;
import X.C12M5;
import X.C1637570sbg;
import X.C2277401DyJ;
import X.C2277461DyP;
import X.C2277781Dyv;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLivePromotionCardLogic extends BasicRipsLogic<C2277401DyJ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277781Dyv Companion;
    public final CompositeDisposable cd;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public final Map<Long, Long> productIdRequestTs;

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        this.cd.dispose();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Dyv] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLivePromotionCardLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLivePromotionCardLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.1Dyv
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePromotionCardLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.cd = new CompositeDisposable();
        this.productIdRequestTs = new LinkedHashMap();
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
    }

    public final void triggerPromotionCardShow(C2277461DyP promotionData) {
        int iIntValue;
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        Intrinsics.checkNotNullParameter(promotionData, "promotionData");
        if (promotionData.LIZJ() > 0) {
            iIntValue = promotionData.LIZJ();
        } else {
            FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
            if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162204ZtKl1 = c2277931DzA.Kl1()) != null) {
                iIntValue = interfaceC1162204ZtKl1.getValue().intValue();
            } else {
                iIntValue = 0;
            }
        }
        getPromotionCardData(promotionData, iIntValue);
    }

    public final void log(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            logServiceLogic.LJIIZILJ(eventName, map);
        }
    }

    public final boolean canRequest(long j, Pair<String, Boolean> pair) {
        Long l;
        Intrinsics.checkNotNullParameter(pair, "pair");
        String first = pair.getFirst();
        if (!pair.getSecond().booleanValue() || !Intrinsics.areEqual(first, String.valueOf(j)) || (l = this.productIdRequestTs.get(Long.valueOf(j))) == null) {
            return true;
        }
        if (System.currentTimeMillis() - l.longValue() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return true;
        }
        return false;
    }

    private final void getPromotionCardData(C2277461DyP c2277461DyP, final int i) {
        final long jLIZIZ = c2277461DyP.LIZIZ();
        long jLIZ = c2277461DyP.LIZ();
        final String str = c2277461DyP.LJ;
        this.productIdRequestTs.put(Long.valueOf(jLIZIZ), Long.valueOf(System.currentTimeMillis()));
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/window/product");
            logServiceLogic.LJIJI("format_live_tech_request_common", linkedHashMap);
        }
        Observable observableLIZIZ = C2277901Dz7.LIZIZ(jLIZ, jLIZIZ, i);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.cd.add(observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new Function1<C12M5<CommodityData>, Unit>() { // from class: com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardLogic$getPromotionCardData$disposable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<CommodityData> c12m5) {
                CommodityData commodityData = c12m5.LIZJ;
                String str2 = str;
                FormatLivePromotionCardLogic formatLivePromotionCardLogic = this.this$0;
                int i2 = i;
                long j = jLIZIZ;
                CommodityData commodityData2 = commodityData;
                commodityData2.setCardSource(str2);
                formatLivePromotionCardLogic.postState(new ALambdaS933S0100000_49(commodityData2, 43));
                if (i2 == FormatLivePlayInfo.TaskType.E_Commerce.getType()) {
                    EventBusWrapper.post(new C11HI(commodityData2.getGoodDetailSchema(), j));
                } else if (i2 == FormatLivePlayInfo.TaskType.Local_Service.getType()) {
                    EventBusWrapper.post(new C11HH(commodityData2.getGoodDetailSchema(), j));
                }
                FormatLiveLogServiceLogic logServiceLogic2 = this.this$0.getLogServiceLogic();
                if (logServiceLogic2 != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/window/product");
                    linkedHashMap2.put("status", ProfileManager.VERSION);
                    logServiceLogic2.LJIJI("format_live_tech_request_common_success", linkedHashMap2);
                }
                return Unit.INSTANCE;
            }
        }, 19), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(this, c2277461DyP, 6), 19)));
    }

    public final void openGoodDetail(CommodityData commodityData, String str) {
        C2277931DzA c2277931DzA;
        Intrinsics.checkNotNullParameter(commodityData, "commodityData");
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        String goodDetailSchema = commodityData.getGoodDetailSchema();
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null) {
            c2277931DzA = liveServiceLogic.c;
        } else {
            c2277931DzA = null;
        }
        SmartRouter.buildRoute((Context) getInjectionAware().get(Context.class, null), FormatUtil.LJ(goodDetailSchema, c2277931DzA, commodityData.getProductId(), str)).open();
        log("avatar_live_card_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("commodity_id", String.valueOf(commodityData.getProductId()))));
    }

    public final void mobPromoteCardShowFail(C2277461DyP c2277461DyP, int i, String str) {
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("product_id", String.valueOf(c2277461DyP.LIZIZ()));
            linkedHashMap.put("card_source", c2277461DyP.LJ);
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "request_error");
            linkedHashMap.put("error_code", String.valueOf(i));
            linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
            logServiceLogic.LJIJ("format_live_tech_explain_card_show_fail", linkedHashMap);
        }
    }
}
