package com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard;

import X.AbstractC1443570nYm;
import X.C0L3Y;
import X.C1621630sBy;
import X.C19900912my;
import X.C2277311DyA;
import X.C2277401DyJ;
import X.C2277461DyP;
import X.C2277841Dz1;
import X.C2277931DzA;
import X.C506000Jm7;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import Y.ACListenerS53S0200000_41;
import Y.ACListenerS78S0100000_41;
import Y.AConsumerS136S0100000_49;
import Y.AUListenerS198S0100000_13;
import android.animation.ValueAnimator;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import android.view.animation.ScaleAnimation;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputApi;
import com.bytedance.android.format.live.rips.api.IFormatLivePromotionCardApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.promotioncard.FormatLivePromotionCardUI;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.CommodityData;
import com.bytedance.android.format.ui.ECDraweeView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.commerce.coupon.LiveCouponPriceView;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes46.dex */
public final class FormatLivePromotionCardUI extends RipsUI<FormatLivePromotionCardLogic, C2277401DyJ> implements IFormatLivePromotionCardApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277841Dz1 Companion;
    public CommodityData commodityData;
    public String containerId;
    public TextView descView;
    public ECDraweeView draweeView;
    public View exitIcon;
    public boolean isCardShow;
    public CommodityData lastCommodityData;
    public final ReadOnlyProperty liveInputApi$delegate;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public AnimationSet mCardAnimation;
    public ViewGroup mPromotionContainer;
    public LiveCouponPriceView priceView;
    public final MutableLiveData<C19900912my> promotionCardStatus;
    public long showTime;
    public final C0L3Y subscriber;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b8a;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLivePromotionCardApi
    public MutableLiveData<C19900912my> getPromotionCardStatus() {
        return this.promotionCardStatus;
    }

    private final Interpolator getHideLinkedInterpolator() {
        return new Interpolator() { // from class: X.1Dyz
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return f > 0.42857143f ? 1.03f - (((f - 0.42857143f) * 1.03f) / (1 - 0.42857143f)) : 1 + ((f * 0.03f) / 0.42857143f);
            }
        };
    }

    private final Interpolator getShowLinkedInterpolator() {
        return new Interpolator() { // from class: X.1Dz0
            @Override // android.animation.TimeInterpolator
            public final float getInterpolation(float f) {
                return f > 0.5714286f ? 1.03f - (((f - 0.5714286f) * 0.03f) / (1 - 0.5714286f)) : (f * 1.03f) / 0.5714286f;
            }
        };
    }

    private final IFormatLiveInputApi getLiveInputApi() {
        return (IFormatLiveInputApi) this.liveInputApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C2277401DyJ initialState() {
        return new C2277401DyJ(null);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onResume() {
        super.onResume();
        if (this.isCardShow) {
            this.showTime = System.currentTimeMillis();
        }
    }

    private final Pair<String, Boolean> getProductIdVisibility() {
        String productId;
        CommodityData commodityData = this.commodityData;
        if (commodityData != null) {
            productId = commodityData.getProductId();
        } else {
            productId = null;
        }
        ViewGroup viewGroup = this.mPromotionContainer;
        boolean z = false;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            z = true;
        }
        return new Pair<>(productId, Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        if (this.isCardShow) {
            mobPromoteCardHide("exit");
        }
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("eventToSubscribe", this.subscriber);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        if (this.isCardShow) {
            mobPromoteCardDuration(this.commodityData);
        }
        this.showTime = 0L;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Dz1] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLivePromotionCardUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLivePromotionCardUI.class, "liveInputApi", "getLiveInputApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveInputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLivePromotionCardUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        Companion = new Object() { // from class: X.1Dz1
        };
    }

    public final void mobPromoteCardShowSuccess() {
        String productId;
        String goodDetailSchema;
        String cardSource;
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CommodityData commodityData = this.commodityData;
            String str = "";
            if (commodityData == null || (productId = commodityData.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("product_id", productId);
            CommodityData commodityData2 = this.commodityData;
            if (commodityData2 == null || (goodDetailSchema = commodityData2.getGoodDetailSchema()) == null) {
                goodDetailSchema = "";
            }
            linkedHashMap.put("schema", goodDetailSchema);
            CommodityData commodityData3 = this.commodityData;
            if (commodityData3 != null && (cardSource = commodityData3.getCardSource()) != null) {
                str = cardSource;
            }
            linkedHashMap.put("card_source", str);
            logServiceLogic.LJIJ("format_live_tech_explain_card_show_success", linkedHashMap);
        }
    }

    private final String formatPriceString(double d) {
        if (d % 1 == 0.0d) {
            return String.valueOf((int) d);
        }
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    private final void loadImage(String str) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setProgressiveRenderingEnabled(true);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        ECDraweeView eCDraweeView = this.draweeView;
        if (eCDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(eCDraweeView.getController());
            eCDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            eCDraweeView.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(8.0f), UtilityKotlinExtentionsKt.LJIIIZ(8.0f), 0.0f, 0.0f);
            eCDraweeView.invalidate();
        }
    }

    private final void mobPromoteCardShow(C2277461DyP c2277461DyP) {
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("product_id", String.valueOf(c2277461DyP.LIZIZ()));
            linkedHashMap.put("card_source", c2277461DyP.LJ);
            logServiceLogic.LJIJ("format_live_tech_explain_card_show", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.priceView = (LiveCouponPriceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.qhh);
        this.draweeView = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.u37);
        this.descView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.oe__res_0x7f0a60a1);
        this.exitIcon = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.unb);
        this.mPromotionContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.u36);
        return viewOnCreateView;
    }

    public final void updatePromotionCard(C2277461DyP c2277461DyP) {
        if (c2277461DyP.LIZLLL) {
            if (getLogic().canRequest(c2277461DyP.LIZIZ(), getProductIdVisibility())) {
                ALogger.e("FormatLivePromotionCardLogic", "can't request");
                mobPromoteCardShow(c2277461DyP);
                getLogic().triggerPromotionCardShow(c2277461DyP);
            }
        } else {
            updateVisibility(8, this.commodityData, "sei_close");
        }
        sendProductUpdateEvent(c2277461DyP.LIZIZ());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0L3Y] */
    public FormatLivePromotionCardUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.liveInputApi$delegate = getInjectionAware().LJI(this, IFormatLiveInputApi.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.subscriber = new JsEventSubscriber() { // from class: X.0L3Y
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                if (Intrinsics.areEqual(jsEvent.getEventName(), "format_live_product_list_show")) {
                    XReadableMap params = jsEvent.getParams();
                    if (params != null) {
                        string = params.getString("container_id");
                    } else {
                        string = null;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive js containerid is ");
                    sb.append(string);
                    ALogger.i("FormatLivePromotionCardUI", StringBuilderCache.release(sb));
                    if (StringExtKt.isNotNullOrEmpty(string)) {
                        this.a.containerId = string;
                    }
                }
            }
        };
        this.promotionCardStatus = new MutableLiveData<>();
    }

    private final void sendProductUpdateEvent(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send product update to js productId is ");
        sb.append(j);
        sb.append(" containerId is  ");
        sb.append(this.containerId);
        ALogger.i("FormatLivePromotionCardUI", StringBuilderCache.release(sb));
        Event event = new Event("format_live_product_update", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("product_id", String.valueOf(j))));
        event.setTargetContainerID(this.containerId);
        EventCenter.enqueueEvent(event);
    }

    public final void mobPromoteCardDuration(CommodityData commodityData) {
        String productId;
        String goodDetailSchema;
        String cardSource;
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = "";
            if (commodityData == null || (productId = commodityData.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("product_id", productId);
            if (commodityData == null || (goodDetailSchema = commodityData.getGoodDetailSchema()) == null) {
                goodDetailSchema = "";
            }
            linkedHashMap.put("schema", goodDetailSchema);
            if (commodityData != null && (cardSource = commodityData.getCardSource()) != null) {
                str = cardSource;
            }
            linkedHashMap.put("card_source", str);
            linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - this.showTime));
            logServiceLogic.LJIJ("format_live_tech_explain_card_show_duration", linkedHashMap);
        }
    }

    public final void mobPromoteCardHide(String str) {
        String productId;
        String goodDetailSchema;
        String cardSource;
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CommodityData commodityData = this.lastCommodityData;
            String str2 = "";
            if (commodityData == null || (productId = commodityData.getProductId()) == null) {
                productId = "";
            }
            linkedHashMap.put("product_id", productId);
            CommodityData commodityData2 = this.lastCommodityData;
            if (commodityData2 == null || (goodDetailSchema = commodityData2.getGoodDetailSchema()) == null) {
                goodDetailSchema = "";
            }
            linkedHashMap.put("schema", goodDetailSchema);
            CommodityData commodityData3 = this.lastCommodityData;
            if (commodityData3 != null && (cardSource = commodityData3.getCardSource()) != null) {
                str2 = cardSource;
            }
            linkedHashMap.put("card_source", str2);
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
            logServiceLogic.LJIJ("format_live_tech_explain_card_hide", linkedHashMap);
        }
    }

    @Subscribe
    public final void onFormatInputHeightChangeEvent(C2277311DyA event) {
        int iLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        int iLIZIZ = event.LIZ;
        View myView = getMyView();
        if (myView != null) {
            iLJ = LayoutParamExtensionsKt.LJ(myView);
        } else {
            iLJ = 0;
        }
        if (iLIZIZ <= C1621630sBy.LIZIZ(89.0f)) {
            iLIZIZ = (int) C1621630sBy.LIZIZ(89.0f);
        }
        if (iLJ == iLIZIZ) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iLJ, iLIZIZ);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS198S0100000_13(this, 1));
        valueAnimatorOfInt.start();
    }

    public final void setData(CommodityData commodityData) {
        String str;
        TextView textView;
        CommodityData commodityData2 = this.commodityData;
        if (commodityData2 == null) {
            commodityData2 = commodityData;
        }
        this.lastCommodityData = commodityData2;
        this.commodityData = commodityData;
        Long price = commodityData.getPrice();
        if (price != null && price.longValue() > 0) {
            double dLongValue = price.longValue() / 100;
            LiveCouponPriceView liveCouponPriceView = this.priceView;
            if (liveCouponPriceView != null) {
                liveCouponPriceView.setPriceText(formatPriceString(dLongValue));
            }
        }
        LiveCouponPriceView liveCouponPriceView2 = this.priceView;
        if (liveCouponPriceView2 != null) {
            liveCouponPriceView2.setPriceBold(true);
        }
        List<String> imgUrlList = commodityData.getImgUrlList();
        if (imgUrlList != null && (!imgUrlList.isEmpty())) {
            str = imgUrlList.get(0);
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        } else {
            str = "";
        }
        loadImage(str);
        String name = commodityData.getName();
        if (name != null && name.length() > 0 && (textView = this.descView) != null) {
            textView.setText(commodityData.getName());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMyView(), new ACListenerS53S0200000_41(this, commodityData, 0));
        updateVisibility(0, commodityData, "");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl1;
        Observable<AbstractC1443570nYm<C2277461DyP>> observableOnValueChanged;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl12;
        C2277461DyP value;
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        View view = this.exitIcon;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS78S0100000_41(this, 0));
        }
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA2 = liveServiceLogic.c) != null && (interfaceC1162704ZyCl12 = c2277931DzA2.Cl1()) != null && (value = interfaceC1162704ZyCl12.getValue()) != null) {
            updatePromotionCard(value);
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA = liveServiceLogic2.c) != null && (interfaceC1162704ZyCl1 = c2277931DzA.Cl1()) != null && (observableOnValueChanged = interfaceC1162704ZyCl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 44), 20));
        }
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("eventToSubscribe", this.subscriber);
        getUiState().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506000Jm7(new ALambdaS933S0100000_49(this, 45)));
    }

    private final ScaleAnimation getScaleAnimation(View view, int i) {
        int[] promotionCardAnchorLocation;
        int i2;
        int i3;
        IFormatLiveInputApi liveInputApi = getLiveInputApi();
        if (liveInputApi != null) {
            promotionCardAnchorLocation = liveInputApi.getPromotionCardAnchorLocation();
        } else {
            promotionCardAnchorLocation = null;
        }
        if (promotionCardAnchorLocation != null) {
            i2 = promotionCardAnchorLocation[0];
        } else {
            i2 = 0;
        }
        if (promotionCardAnchorLocation != null) {
            i3 = promotionCardAnchorLocation[1];
        } else {
            i3 = 0;
        }
        if (i2 != 0 && i3 != 0) {
            if (i == 0) {
                float fLIZIZ = C1621630sBy.LIZIZ(112.0f);
                return new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, (i2 - ((C1621630sBy.LJJI() - C1621630sBy.LIZIZ(10.0f)) - fLIZIZ)) / fLIZIZ, 1, 1.2f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            return new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 0, i2 - r0[0], 0, i3 - r0[1]);
        }
        return new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.0f, 1, 1.0f);
    }

    private final void doAnimation(final View view, final int i, final String str) {
        Interpolator hideLinkedInterpolator;
        AnimationSet animationSet;
        ScaleAnimation scaleAnimation = getScaleAnimation(view, i);
        if (i == 0) {
            view.setVisibility(0);
            hideLinkedInterpolator = getShowLinkedInterpolator();
        } else {
            hideLinkedInterpolator = getHideLinkedInterpolator();
        }
        scaleAnimation.setInterpolator(hideLinkedInterpolator);
        scaleAnimation.setFillAfter(true);
        scaleAnimation.setDuration(280L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(230L);
        AnimationSet animationSet2 = new AnimationSet(false);
        this.mCardAnimation = animationSet2;
        animationSet2.addAnimation(scaleAnimation);
        if (i == 0 && (animationSet = this.mCardAnimation) != null) {
            animationSet.addAnimation(alphaAnimation);
        }
        AnimationSet animationSet3 = this.mCardAnimation;
        if (animationSet3 != null) {
            view.startAnimation(animationSet3);
        }
        AnimationSet animationSet4 = this.mCardAnimation;
        if (animationSet4 != null) {
            animationSet4.setAnimationListener(new Animation.AnimationListener() { // from class: X.1Dyy
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    if (i == 8) {
                        this.isCardShow = false;
                        view.setVisibility(8);
                        this.getPromotionCardStatus().setValue(new C19900912my(false, (int) UtilityKotlinExtentionsKt.LJIIIZ(112.0f)));
                        this.mobPromoteCardHide(str);
                        FormatLivePromotionCardUI formatLivePromotionCardUI = this;
                        formatLivePromotionCardUI.mobPromoteCardDuration(formatLivePromotionCardUI.commodityData);
                    }
                    if (i == 0) {
                        FormatLivePromotionCardUI formatLivePromotionCardUI2 = this;
                        formatLivePromotionCardUI2.isCardShow = true;
                        formatLivePromotionCardUI2.showTime = System.currentTimeMillis();
                        this.mobPromoteCardShowSuccess();
                    }
                }
            });
        }
    }

    public final void updateVisibility(int i, CommodityData commodityData, String str) {
        if (i == 0) {
            getPromotionCardStatus().setValue(new C19900912my(true, (int) UtilityKotlinExtentionsKt.LJIIIZ(112.0f)));
            if (commodityData != null) {
                getLogic().log("avatar_live_card_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("commodity_id", String.valueOf(commodityData.getProductId()))));
            }
        }
        ViewGroup viewGroup = this.mPromotionContainer;
        if (viewGroup != null && viewGroup.getVisibility() == i) {
            if (i == 0) {
                mobPromoteCardHide("next");
                mobPromoteCardDuration(this.lastCommodityData);
                this.showTime = System.currentTimeMillis();
                mobPromoteCardShowSuccess();
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.mPromotionContainer;
        if (viewGroup2 != null) {
            doAnimation(viewGroup2, i, str);
        }
    }
}
