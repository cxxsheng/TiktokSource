package com.bytedance.android.ec.common.impl.sku;

import X.C331610CsW;
import X.C335990Cza;
import X.C337970D6q;
import X.C338520D8t;
import X.C348060Ddx;
import X.C348120De3;
import X.C348150De6;
import X.C348160De7;
import X.C348170De8;
import X.C348270DeI;
import X.C348310DeM;
import X.C348360DeR;
import X.C348370DeS;
import X.C348890DfI;
import X.C349040DfX;
import X.C349180Dfl;
import X.C349210Dfo;
import X.C349310Dfy;
import X.C349420Dg9;
import X.InterfaceC349030DfW;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.common.impl.sku.model.ClothesSizeAssistantStruct;
import com.bytedance.android.ec.common.impl.sku.model.SkuInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuInstallmentItemInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuItemInfoVO;
import com.bytedance.android.ec.common.impl.sku.model.SkuLimit;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfo;
import com.bytedance.android.ec.common.impl.sku.model.SkuTermInfoItem;
import com.bytedance.android.ec.common.impl.sku.model.SpecInfo;
import com.bytedance.android.ec.common.impl.sku.repository.SkuRepository;
import com.bytedance.android.ec.common.impl.sku.repository.api.NewSkuApi;
import com.bytedance.android.ec.common.impl.sku.repository.api.SkuApi;
import com.bytedance.android.ec.common.impl.sku.repository.dto.APIAction;
import com.bytedance.android.ec.common.impl.sku.repository.dto.CommonSkusUpdateRequest;
import com.bytedance.android.ec.common.impl.sku.repository.dto.CommonSkusUpdateResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuAppointmentResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuInstallmentItemResponse;
import com.bytedance.android.ec.common.impl.sku.repository.dto.UpdateActionOption;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.core.monitor.MonitorScenes;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ListUtilKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.PromotionBenefitLabel;
import com.bytedance.android.ec.model.response.ECCheckPayNotificationVO;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.model.sku.ButtonTipComponent;
import com.bytedance.android.ec.model.sku.CarAdaptComponent;
import com.bytedance.android.ec.model.sku.SkuBottomButtons;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.TradeModeSelection;
import com.bytedance.android.ec.model.sku.UpdatedSkuItemInfo;
import com.bytedance.android.ec.model.sku.UpdatedSkuPanelInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.shopping.api.address.AddressResult;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.android.shopping.data.api.ChainPoint;
import com.bytedance.android.shopping.data.api.IChainMonitor;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS133S1100000_7;
import kotlin.jvm.internal.ALambdaS7S3100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class SkuViewModel extends BaseViewModel {
    public String A;
    public int A4;
    public int B;
    public int B4;
    public Boolean C;
    public Function1<? super SkuCartResult, Unit> C1;
    public Long C2;
    public Long C3;
    public String C4;
    public final QLiveData<String> D;
    public ECCheckPayNotificationVO D4;
    public final QLiveData<String> E;
    public final QLiveData<ECCheckPayNotificationVO> E4;
    public List<String> F;
    public final C349180Dfl F4;
    public List<String> G;
    public String G2;
    public String G3;
    public final SkuRepository G4;
    public List<String> H;
    public int H0;
    public Function0<String> H1;
    public String H2;
    public String H3;
    public Function1<? super SkuCheckResult, Unit> H4;
    public Boolean I;
    public String I4;

    /* renamed from: J, reason: collision with root package name */
    public String f5289J;
    public final QLiveData<Action<String>> J4;
    public final QLiveData<Action<Function0<Unit>>> K;
    public final List<String> K4;
    public final QLiveData<Action<Function0<Unit>>> L;
    public final QLiveData<Action<String>> L0;
    public Function1<? super SkuProductDetailInfo, Unit> L1;
    public final List<String> L4;
    public final QLiveData<Action<Unit>> M;
    public final List<String> M4;
    public final QLiveData<Boolean> N;
    public final List<String> N4;

    /* renamed from: O, reason: collision with root package name */
    public final List<Integer> f5290O;
    public WeakReference<Object> O4;
    public boolean P;
    public final QLiveData<C348310DeM> P0;
    public boolean P1;
    public Boolean P2;
    public String P3;
    public final C349040DfX P4;
    public String Q;
    public final C349420Dg9 Q4;
    public final List<String> R;
    public final ArrayList<Runnable> R4;
    public String S;
    public Disposable S4;
    public final QLiveData<SkuInstallmentItemInfo> T;
    public Long T1;
    public Long T2;
    public boolean T4;
    public final QLiveData<SkuTermInfoItem> U;
    public final WeakReference<Map<String, SkuInstallmentItemInfo>> V;
    public final QLiveData<Action<Triple<String, IChainMonitor, String>>> V0;
    public String V1;
    public Long V2;
    public final QLiveData<Integer> V3;
    public int W;

    /* renamed from: X, reason: collision with root package name */
    public final QLiveData<Integer> f5291X;

    /* renamed from: Y, reason: collision with root package name */
    public final QLiveData<TradeModeSelection> f5292Y;
    public final QLiveData<ButtonTipComponent> Z;
    public final QLiveData<SkuInfoVO> a;
    public SkuParams b;
    public String b1;
    public String b2;
    public boolean b4;
    public ISkuLiveService c;
    public boolean d;
    public final QLiveData<String> e;
    public final QLiveData<Long> f;
    public final QLiveData<Long> g;
    public final QLiveData<Action<Boolean>> g1;
    public Boolean g2;
    public final QLiveData<Boolean> h;
    public final QLiveData<Integer> i;
    public long j;
    public long k;
    public boolean k4;
    public long l;
    public boolean l4;

    /* renamed from: m, reason: collision with root package name */
    public String f5293m;
    public boolean m4;
    public String n;
    public boolean n4;
    public Integer o;
    public String o3;
    public boolean o4;
    public String p;
    public SkuRestoreState p1;
    public Long p2;
    public String p4;
    public final QLiveData<Long> q;
    public String q4;
    public final QLiveData<SkuLimit> r;
    public final QLiveData<Integer> r4;
    public final QLiveData<SkuLimit> s;
    public final List<String> s4;

    /* renamed from: t, reason: collision with root package name */
    public final QLiveData<String> f5294t;
    public final String t4;
    public final QLiveData<String> u;
    public final QLiveData<ProductSelectPoiInfo> u1;
    public String u2;
    public String u4;
    public final QLiveData<List<PromotionBenefitLabel>> v;
    public String v1;
    public String v2;
    public final SkuPageState v4;
    public final QLiveData<CarAdaptComponent> w;
    public volatile boolean w4;
    public final QLiveData<Integer> x;
    public Function2<? super SkuParams, ? super Long, Unit> x1;
    public Boolean x2;
    public Integer x4;
    public String y;
    public Function1<? super String, Unit> y1;
    public Boolean y2;
    public Integer y4;
    public List<String> z;
    public Integer z4;

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.S4;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final long il1() {
        Long value = this.q.getValue();
        if (value != null) {
            return value.longValue();
        }
        if (ECExperiments.LJJIJL()) {
            return 0L;
        }
        return 1L;
    }

    public final long jl1() {
        Long value = this.g.getValue();
        if (value != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final long ml1() {
        SkuLimit value = this.s.getValue();
        if (value != null) {
            return value.getCount();
        }
        if (ECExperiments.LJJIJL()) {
            return 0L;
        }
        return 1L;
    }

    public final long sl1() {
        SkuLimit value = this.r.getValue();
        if (value != null) {
            return value.getCount();
        }
        return Long.MAX_VALUE;
    }

    public final boolean ul1() {
        SkuItemInfoVO skuItemInfoVONl1 = nl1();
        if (skuItemInfoVONl1 != null) {
            return skuItemInfoVONl1.isInDepositPresale();
        }
        SkuInfoVO value = this.a.getValue();
        if (value != null && value.isInDepositPresaleDefault()) {
            return true;
        }
        return false;
    }

    public final boolean vl1() {
        SkuItemInfoVO skuItemInfoVONl1 = nl1();
        if (skuItemInfoVONl1 != null) {
            return skuItemInfoVONl1.isInPreSecKill();
        }
        SkuInfoVO value = this.a.getValue();
        if (value != null && value.isInPreSecKillDefault()) {
            return true;
        }
        return false;
    }

    public final boolean wl1() {
        SkuItemInfoVO skuItemInfoVONl1 = nl1();
        if (skuItemInfoVONl1 != null) {
            return skuItemInfoVONl1.isInSecKill();
        }
        SkuInfoVO value = this.a.getValue();
        if (value != null && value.isInSecKillDefault()) {
            return true;
        }
        return false;
    }

    public final void Al1() {
        if (this.R4.isEmpty()) {
            return;
        }
        Iterator<Runnable> it = this.R4.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.R4.clear();
    }

    public final String getPreviousPage() {
        String entranceInfo = this.I4;
        if (entranceInfo == null) {
            entranceInfo = this.b.getEntranceInfo();
            if (entranceInfo != null) {
                try {
                    new JSONObject(entranceInfo).optString("previous_page", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku3", "gpre14pag", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                entranceInfo = null;
            }
            this.I4 = entranceInfo;
            if (entranceInfo == null) {
                return "";
            }
        }
        return entranceInfo;
    }

    public final String kl1() {
        String strPeekContent;
        Map<String, SkuItemInfoVO> skuList;
        SkuItemInfoVO skuItemInfoVO;
        SkuInfoVO value = this.a.getValue();
        Action<String> value2 = this.J4.getValue();
        if (value2 != null) {
            strPeekContent = value2.peekContent();
        } else {
            strPeekContent = null;
        }
        if (value == null || (skuList = value.getSkuList()) == null || (skuItemInfoVO = skuList.get(strPeekContent)) == null) {
            return null;
        }
        return skuItemInfoVO.getPromiseType();
    }

    public final SkuItemInfoVO nl1() {
        Map<String, SkuItemInfoVO> skuList;
        SkuInfoVO value = this.a.getValue();
        if (value != null && (skuList = value.getSkuList()) != null) {
            return skuList.get(ListUtilKt.toStringWithLinkSymbol(this.z, "0", "_"));
        }
        return null;
    }

    public final boolean yl1() {
        List<SpecInfo> specInfoList;
        SkuInfoVO value = this.a.getValue();
        if (value != null && (specInfoList = value.getSpecInfoList()) != null && (!(specInfoList instanceof Collection) || !specInfoList.isEmpty())) {
            Iterator<T> it = specInfoList.iterator();
            while (it.hasNext()) {
                if (((SpecInfo) it.next()).getSizeComponent() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void bl1() {
        String productExtra;
        Observable<SkuAppointmentResponse> observableError;
        String skuExtra;
        SkuRepository skuRepository = this.G4;
        String productId = this.b.getProductId();
        String str = "";
        if (productId == null) {
            productId = "";
        }
        String appId = ECBaseHostService.INSTANCE.getIECHostAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        SkuInfoVO value = this.a.getValue();
        if (value == null || (productExtra = value.getProductExtra()) == null) {
            productExtra = "";
        }
        SkuItemInfoVO skuItemInfoVONl1 = nl1();
        if (skuItemInfoVONl1 != null && (skuExtra = skuItemInfoVONl1.getSkuExtra()) != null) {
            str = skuExtra;
        }
        skuRepository.getClass();
        skuRepository.LIZ.getClass();
        NewSkuApi.LIZ.getClass();
        NewSkuApi newSkuApi = C337970D6q.LIZIZ;
        if (newSkuApi == null || (observableError = newSkuApi.appointNoStock(productId, appId, productExtra, str, 3)) == null) {
            observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableError).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 10), 3), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 11), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void ol1() {
        long j;
        Object obj;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C349210Dfo c349210Dfo = C349310Dfy.LIZ;
        String promotionId = this.b.getPromotionId();
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        C348890DfI c348890DfI = C349310Dfy.LIZ.get(promotionId);
        SkuParams skuParams = this.b;
        int i = 1;
        if (c348890DfI == null || !c348890DfI.LIZ) {
            i = 2;
        }
        skuParams.setSpecMode(Integer.valueOf(i));
        SkuParams skuParams2 = this.b;
        if (c348890DfI != null) {
            j = c348890DfI.LIZIZ;
        } else {
            j = 0;
        }
        skuParams2.setSpecModeTime(Long.valueOf(j / 1000));
        IAddressService iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class);
        if (iAddressService != null) {
            WeakReference<Object> weakReference = this.O4;
            if (weakReference != null) {
                obj = weakReference.get();
            } else {
                obj = null;
            }
            AddressResult address$default = IAddressService.DefaultImpls.getAddress$default(iAddressService, obj, "a1.b5267.c0.d0", 0, 4, null);
            if (address$default != null && (jSONObject = address$default.toJSONObject(true, null, null)) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
                this.b.setAddressDetail(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
        C348160De7 c348160De7LIZ = C348270DeI.LIZ(this.b.getMonitorId());
        if (c348160De7LIZ != null) {
            C348170De8 c348170De8 = c348160De7LIZ.LIZIZ;
            c348170De8.getClass();
            CommerceMonitorManager.INSTANCE.startMetricDurationMonitor(c348170De8.LIZ.getMonitorId(), MetricNames.API_DURATION, null);
            c348160De7LIZ.LIZJ.getClass();
            C338520D8t.LIZ.getClass();
            C338520D8t.LJFF(null, "ec_perf_duration_sku_panel", "request_start");
        }
        this.P0.setValue(new C348310DeM(LoadingStatus.LOADING, 0));
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(this.G4.LIZLLL(this.b)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 15), 3), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 16), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C348150De6 ql1() {
        Integer abTest;
        SkuInfoVO value = this.a.getValue();
        int iAreEqual = 0;
        if (value == null) {
            return new C348150De6(0, 15);
        }
        ClothesSizeAssistantStruct clothesSizeAssistant = value.getClothesSizeAssistant();
        if (clothesSizeAssistant != null && (abTest = clothesSizeAssistant.getAbTest()) != null && abTest.intValue() == 2) {
            Boolean boolIsSupportClothesSizeRecommend = value.getClothesSizeAssistant().isSupportClothesSizeRecommend();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolIsSupportClothesSizeRecommend, bool)) {
                return new C348150De6(0, 1, Intrinsics.areEqual(value.getClothesSizeAssistant().isFillUserClothesSize(), bool) ? 1 : 0, StringUtilsKt.isNonNullOrEmpty(value.getClothesSizeAssistant().getRecommendClothesSize()) ? 1 : 0);
            }
            if (Intrinsics.areEqual(value.getClothesSizeAssistant().getHasSizeComponent(), bool)) {
                return new C348150De6(1, 12);
            }
            return new C348150De6(0, 15);
        }
        ClothesSizeAssistantStruct clothesSizeAssistant2 = value.getClothesSizeAssistant();
        if (clothesSizeAssistant2 != null) {
            iAreEqual = Intrinsics.areEqual(clothesSizeAssistant2.getHasSizeComponent(), Boolean.TRUE);
        }
        return new C348150De6(iAreEqual, 14);
    }

    public final void zl1() {
        String str;
        String string;
        String strJoinToString$default;
        List<SkuBottomButtons> buttons;
        Integer num;
        Integer num2;
        Pair[] pairArr = new Pair[4];
        Integer num3 = this.x4;
        if (num3 != null && num3.intValue() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[0] = TuplesKt.to("is_delayed_dispatch", str);
        Integer num4 = this.x4;
        if (num4 == null || (num4.intValue() != 0 ? num4.intValue() != 1 || (num = this.y4) == null || (string = num.toString()) == null : (num2 = this.z4) == null || (string = num2.toString()) == null)) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("delayed_dispatch_date", string);
        SkuItemInfoVO skuItemInfoVONl1 = nl1();
        if (skuItemInfoVONl1 != null && (buttons = skuItemInfoVONl1.getButtons()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(buttons, 10));
            Iterator<T> it = buttons.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((SkuBottomButtons) it.next()).getButtonType()));
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        pairArr[2] = TuplesKt.to("button_status", strJoinToString$default);
        pairArr[3] = TuplesKt.to("combo_id", this.y);
        hl1(this, "click_product_params_complete", pairArr, null, null, null, 28);
    }

    public final void pl1() {
        String roomId;
        String marketChannel;
        String strOptString;
        Observable<SkuInstallmentItemResponse> observableError;
        SkuInstallmentItemInfo skuInstallmentItemInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b.getPromotionId());
        sb.append('_');
        sb.append(this.b.getProductId());
        sb.append('_');
        sb.append(this.A);
        sb.append('_');
        sb.append(il1());
        sb.append('_');
        sb.append(jl1());
        String strRelease = StringBuilderCache.release(sb);
        Map<String, SkuInstallmentItemInfo> map = this.V.get();
        if (map != null && (skuInstallmentItemInfo = map.get(strRelease)) != null) {
            this.T.setValue(skuInstallmentItemInfo);
            return;
        }
        String roomId2 = this.b.getRoomId();
        if (roomId2 != null && roomId2.length() != 0) {
            roomId = this.b.getRoomId();
            Intrinsics.checkNotNull(roomId);
        } else {
            roomId = "0";
        }
        SkuRepository skuRepository = this.G4;
        String promotionId = this.b.getPromotionId();
        String productId = this.b.getProductId();
        if (productId == null) {
            productId = "";
        }
        String str = this.A;
        if (str == null) {
            str = "";
        }
        long jIl1 = il1();
        long jJl1 = jl1();
        String authorId = this.b.getAuthorId();
        String secAuthorId = this.b.getSecAuthorId();
        SkuExtraData skuExtraData = this.b.getSkuExtraData();
        if (skuExtraData == null || (marketChannel = skuExtraData.getMarketChannel()) == null) {
            marketChannel = "";
        }
        JSONObject jSONObjectLJFF = C348120De3.LJFF(this.b.getEntranceInfo());
        if (jSONObjectLJFF == null || (strOptString = jSONObjectLJFF.optString("ecom_scene_id")) == null) {
            strOptString = "";
        }
        this.b.getSceneType();
        skuRepository.getClass();
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        C348360DeR c348360DeR = skuRepository.LIZ;
        Integer numValueOf = Integer.valueOf(ECExperiments.LJJIJLIJ());
        c348360DeR.getClass();
        SkuApi.LIZ.getClass();
        SkuApi skuApi = C348370DeS.LIZIZ;
        if (skuApi == null || (observableError = skuApi.getSkuInstallmentInfo(promotionId, productId, str, jIl1, jJl1, authorId, secAuthorId, marketChannel, strOptString, roomId, numValueOf)) == null) {
            observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableError).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS133S1100000_7(this, strRelease, 2), 3), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 17), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    /* JADX WARN: Type inference failed for: r2v19, types: [X.0Dfl] */
    /* JADX WARN: Type inference failed for: r2v26, types: [X.0DfX] */
    /* JADX WARN: Type inference failed for: r2v27, types: [X.0Dg9] */
    public SkuViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new QLiveData<>();
        this.b = new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, "", "", null, true, null, null, "", "", "", null, null, false, 0, 101, null, null, 0, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, 0, null, 0.5f, null, null, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), null, "", null, 0L, "SkuViewModel", null, null, null, null, null, false, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "", "", false, null, null, null, null, null, null, null, null);
        this.d = true;
        this.e = new QLiveData<>();
        this.f = new QLiveData<>();
        this.g = new QLiveData<>();
        this.h = new QLiveData<>();
        this.i = new QLiveData<>();
        this.q = new QLiveData<>();
        this.r = new QLiveData<>();
        this.s = new QLiveData<>();
        this.f5294t = new QLiveData<>();
        this.u = new QLiveData<>();
        this.v = new QLiveData<>();
        this.w = new QLiveData<>();
        this.x = new QLiveData<>();
        this.D = new QLiveData<>();
        this.E = new QLiveData<>();
        this.K = new QLiveData<>();
        this.L = new QLiveData<>();
        this.M = new QLiveData<>();
        this.N = new QLiveData<>();
        this.f5290O = new ArrayList();
        this.Q = "";
        this.R = new ArrayList();
        this.T = new QLiveData<>();
        this.U = new QLiveData<>();
        this.V = new WeakReference<>(new HashMap());
        this.W = -1;
        this.f5291X = new QLiveData<>();
        this.f5292Y = new QLiveData<>();
        this.Z = new QLiveData<>();
        this.H0 = 1;
        this.L0 = new QLiveData<>();
        this.P0 = new QLiveData<>();
        this.V0 = new QLiveData<>();
        this.g1 = new QLiveData<>();
        this.u1 = new QLiveData<>();
        this.v1 = "others";
        this.y2 = Boolean.FALSE;
        this.V3 = new QLiveData<>();
        this.r4 = new QLiveData<>();
        this.s4 = new ArrayList();
        C331610CsW.LIZ.getClass();
        this.t4 = C331610CsW.LIZ();
        this.v4 = new SkuPageState();
        this.C4 = "";
        this.E4 = new QLiveData<>();
        this.F4 = new TickListener() { // from class: X.0Dfl
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                SkuViewModel skuViewModel = this.a;
                int i = skuViewModel.B4 + 1;
                skuViewModel.B4 = i;
                if (i >= skuViewModel.A4) {
                    skuViewModel.B4 = 0;
                    SkuViewModel.dl1(skuViewModel);
                }
                return true;
            }
        };
        this.G4 = new SkuRepository();
        this.J4 = new QLiveData<>();
        this.K4 = new ArrayList();
        this.L4 = new ArrayList();
        this.M4 = new ArrayList();
        this.N4 = new ArrayList();
        this.P4 = new InterfaceC349030DfW() { // from class: X.0DfX
            @Override // X.InterfaceC349030DfW
            public final List<String> LIZ() {
                return this.LIZ.K4;
            }

            @Override // X.InterfaceC349030DfW
            public final void LIZIZ() {
                this.LIZ.getClass();
            }

            @Override // X.InterfaceC349030DfW
            public final List<String> LIZJ() {
                return this.LIZ.N4;
            }

            @Override // X.InterfaceC349030DfW
            public final List<String> LIZLLL() {
                return this.LIZ.L4;
            }

            @Override // X.InterfaceC349030DfW
            public final List<String> getNameList() {
                return this.LIZ.M4;
            }
        };
        this.Q4 = new Object() { // from class: X.0Dg9
        };
        this.R4 = new ArrayList<>();
        this.T4 = true;
    }

    public final String rl1(int i) {
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            return PluginResourcesKt.string(currentActivity, i);
        }
        return null;
    }

    public static JSONObject ll1(String str) {
        if (str != null) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.sku3", "gentij", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public final void fl1(String str) {
        if (str != null && str.length() > 0) {
            this.L0.setValue(new Action<>(str));
        }
    }

    public final void Cl1(String str) {
        if (this.b.getEnableAddCartFailToastForSchema() || this.b.getStandardAddCartToastType() == 1) {
            if (str == null || str.length() <= 0) {
                str = rl1(R.string.__res_0x7f11822a);
            }
            fl1(str);
        }
    }

    public final void cl1(boolean z) {
        this.B4 = 0;
        this.D4 = null;
        this.C4 = "";
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "SkuViewModel_cancelQueryPromotionCheckPayNotification");
            transmitHandler.post(new Runnable() { // from class: X.0DfV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SkuViewModel skuViewModel = this.a;
                    ISkuLiveService iSkuLiveService = skuViewModel.c;
                    if (iSkuLiveService != null) {
                        iSkuLiveService.unRegisterTickListener(skuViewModel.F4);
                    }
                }
            });
        } else {
            ISkuLiveService iSkuLiveService = this.c;
            if (iSkuLiveService == null) {
                return;
            }
            iSkuLiveService.unRegisterTickListener(this.F4);
        }
    }

    public final void el1(Integer num) {
        if (num != null) {
            num.intValue();
            this.v4.updateCloseType(num.intValue());
        }
        this.K.setValue(new Action<>(null));
        Map<String, SkuInstallmentItemInfo> map = this.V.get();
        if (map != null) {
            map.clear();
        }
    }

    public final boolean xl1(int i) {
        List<SpecInfo> specInfoList;
        SpecInfo specInfo;
        SkuInfoVO value = this.a.getValue();
        if (value == null || (specInfoList = value.getSpecInfoList()) == null || (specInfo = (SpecInfo) CollectionsKt___CollectionsKt.getOrNull(specInfoList, i)) == null || specInfo.getSpecType() != 1) {
            return false;
        }
        return true;
    }

    public final void gl1(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        hl1(this, "sku_error_monitor", new Pair[]{TuplesKt.to("EVENT_PAGE_TECHNOLOGY", "Native_Android"), TuplesKt.to(PushMessageHelper.ERROR_TYPE, "SERIOUS_BUSINESS_ERROR"), TuplesKt.to("error_msg", errorMsg)}, null, null, null, 28);
        ECProcessMonitor.LJIIJ(ECProcessMonitor.LIZ, "native_sku", "SERIOUS_BUSINESS_ERROR", "SERIOUS_BUSINESS_ERROR", ECHybridGsonUtilKt.toJSONObject(getBaseParams()), null, null, null, 228);
    }

    public static void dl1(SkuViewModel skuViewModel) {
        Observable<SkuCheckPayNotificationResponse> observableError;
        Observable<SkuCheckPayNotificationResponse> observableError2;
        skuViewModel.getClass();
        ALambdaS133S1100000_7 aLambdaS133S1100000_7 = new ALambdaS133S1100000_7(skuViewModel, (String) null, 1);
        String str = skuViewModel.A;
        if (str != null && str.length() > 0) {
            SkuRepository skuRepository = skuViewModel.G4;
            String promotionId = skuViewModel.b.getPromotionId();
            String authorId = skuViewModel.b.getAuthorId();
            String secAuthorId = skuViewModel.b.getSecAuthorId();
            skuRepository.getClass();
            Intrinsics.checkNotNullParameter(promotionId, "promotionId");
            Intrinsics.checkNotNullParameter(authorId, "authorId");
            Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
            skuRepository.LIZ.getClass();
            SkuApi.LIZ.getClass();
            SkuApi skuApi = C348370DeS.LIZIZ;
            if (skuApi == null || (observableError2 = skuApi.checkSkuPayNotification(promotionId, str, authorId, secAuthorId)) == null) {
                observableError2 = Observable.error(new Exception("SkuApi.INSTANCE is null"));
                Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            }
            Disposable disposableSubscribe = SchedulerUtilKt.io2main(observableError2).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(aLambdaS133S1100000_7, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 12), 3), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(4), 3));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            if (DisposableScopeKt.addTo(disposableSubscribe, skuViewModel) != null) {
                return;
            }
        }
        SkuRepository skuRepository2 = skuViewModel.G4;
        String promotionIds = skuViewModel.b.getPromotionId();
        String authorId2 = skuViewModel.b.getAuthorId();
        String secAuthorId2 = skuViewModel.b.getSecAuthorId();
        skuRepository2.getClass();
        Intrinsics.checkNotNullParameter(promotionIds, "promotionIds");
        Intrinsics.checkNotNullParameter(authorId2, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId2, "secAuthorId");
        skuRepository2.LIZ.getClass();
        SkuApi.LIZ.getClass();
        SkuApi skuApi2 = C348370DeS.LIZIZ;
        if (skuApi2 == null || (observableError = skuApi2.checkPayNotification(promotionIds, authorId2, secAuthorId2)) == null) {
            observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Disposable disposableSubscribe2 = SchedulerUtilKt.io2main(observableError).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(aLambdaS133S1100000_7, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 13), 3), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(5), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe2, skuViewModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Dl1(Function1<? super ButtonTipComponent, Unit> firstCallBack) {
        String strPeekContent;
        SkuItemInfoVO skuItemInfoVO;
        UpdateActionOption updateActionOption;
        List<APIAction> actions;
        Observable<CommonSkusUpdateResponse> observableError;
        Map<String, SkuItemInfoVO> skuList;
        Intrinsics.checkNotNullParameter(firstCallBack, "firstCallBack");
        SkuInfoVO value = this.a.getValue();
        Action<String> value2 = this.J4.getValue();
        Object buttonTipComponent = null;
        if (value2 != null) {
            strPeekContent = value2.peekContent();
        } else {
            strPeekContent = null;
        }
        if (value != null && (skuList = value.getSkuList()) != null) {
            skuItemInfoVO = skuList.get(strPeekContent);
        } else {
            skuItemInfoVO = null;
        }
        if (this.T4) {
            if (skuItemInfoVO != null) {
                firstCallBack.invoke(skuItemInfoVO.getButtonTip());
            } else {
                if (value != null) {
                    buttonTipComponent = value.getButtonTipComponent();
                }
                firstCallBack.invoke(buttonTipComponent);
            }
            this.T4 = false;
            return;
        }
        if (skuItemInfoVO != null) {
            if (value != null && (updateActionOption = value.getUpdateActionOption()) != null && (actions = updateActionOption.getActions()) != null) {
                Iterator<T> it = actions.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((APIAction) next).getActionType(), "selectedWithCountChanged")) {
                        buttonTipComponent = next;
                        break;
                    }
                }
                APIAction aPIAction = (APIAction) buttonTipComponent;
                if (aPIAction != null && this.w4) {
                    this.w4 = false;
                    long jIl1 = il1();
                    Disposable disposable = this.S4;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    SkuRepository skuRepository = this.G4;
                    CommonSkusUpdateRequest commonSkusUpdateRequest = new CommonSkusUpdateRequest(jIl1, aPIAction.getParam());
                    skuRepository.getClass();
                    skuRepository.LIZ.getClass();
                    SkuApi.LIZ.getClass();
                    SkuApi skuApi = C348370DeS.LIZIZ;
                    if (skuApi == null || (observableError = skuApi.commonSkuUpdate(commonSkusUpdateRequest.getSelectedNum(), commonSkusUpdateRequest.getParam())) == null) {
                        observableError = Observable.error(new Exception("SkuApi.INSTANCE is null"));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
                    }
                    this.S4 = observableError.subscribeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 14), 3), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(6), 3));
                    return;
                }
            }
            this.Z.setValue(skuItemInfoVO.getButtonTip());
            return;
        }
        QLiveData<ButtonTipComponent> qLiveData = this.Z;
        if (value != null) {
            buttonTipComponent = value.getButtonTipComponent();
        }
        qLiveData.setValue(buttonTipComponent);
    }

    public final void El1(UpdatedSkuPanelInfo updatedSkuPanelInfo) {
        long jLongValue;
        long jLongValue2;
        SkuInfoVO skuInfoVOCopy;
        long jLongValue3;
        long price;
        long stockNum;
        Intrinsics.checkNotNullParameter(updatedSkuPanelInfo, "updatedSkuPanelInfo");
        SkuInfoVO value = this.a.getValue();
        if (value != null) {
            Long campaignStartTime = updatedSkuPanelInfo.getCampaignStartTime();
            long jLongValue4 = 0;
            if (campaignStartTime != null) {
                jLongValue = campaignStartTime.longValue();
            } else {
                jLongValue = 0;
            }
            value.setCampaignStartTime(jLongValue);
            Long campaignEndTime = updatedSkuPanelInfo.getCampaignEndTime();
            if (campaignEndTime != null) {
                jLongValue2 = campaignEndTime.longValue();
            } else {
                jLongValue2 = 0;
            }
            value.setCampaignEndTime(jLongValue2);
            Map<String, UpdatedSkuItemInfo> skus = updatedSkuPanelInfo.getSkus();
            if (updatedSkuPanelInfo.getUpdateSku() && skus != null) {
                for (Map.Entry<String, UpdatedSkuItemInfo> entry : skus.entrySet()) {
                    SkuItemInfoVO skuItemInfoVO = value.getSkuList().get(entry.getKey());
                    if (skuItemInfoVO != null) {
                        Long price2 = entry.getValue().getPrice();
                        if (price2 != null) {
                            price = price2.longValue();
                        } else {
                            price = skuItemInfoVO.getPrice();
                        }
                        skuItemInfoVO.setPrice(price);
                        Long discountPrice = entry.getValue().getDiscountPrice();
                        if (discountPrice == null) {
                            discountPrice = skuItemInfoVO.getDiscountPrice();
                        }
                        skuItemInfoVO.setDiscountPrice(discountPrice);
                        Long stockNum2 = entry.getValue().getStockNum();
                        if (stockNum2 != null) {
                            stockNum = stockNum2.longValue();
                        } else {
                            stockNum = skuItemInfoVO.getStockNum();
                        }
                        skuItemInfoVO.setStockNum(stockNum);
                    }
                }
                QLiveData<SkuInfoVO> qLiveData = this.a;
                SkuInfoVO value2 = qLiveData.getValue();
                if (value2 != null) {
                    Long minPrice = updatedSkuPanelInfo.getMinPrice();
                    if (minPrice != null) {
                        jLongValue3 = minPrice.longValue();
                    } else {
                        jLongValue3 = 0;
                    }
                    Long maxPrice = updatedSkuPanelInfo.getMaxPrice();
                    if (maxPrice != null) {
                        jLongValue4 = maxPrice.longValue();
                    }
                    skuInfoVOCopy = value2.copy(value2.skuList, value2.specInfoList, value2.clothesSizeAssistant, value2.cover, value2.bigCover, value2.pictureMap, value2.bigPicMap, value2.smallPicMap, jLongValue3, jLongValue4, value2.buttonLabel, value2.upperLimit, value2.lowerLimit, updatedSkuPanelInfo.getUnUseMinPrice(), value2.discountPrice, value2.discountPriceHeader, value2.presellType, value2.deliveryDelayDesc, value2.presellDelayDesc, value2.installmentInfo, value2.tradeModeComponent, value2.safeguardComponent, value2.topBannerComponent, value2.trustTags, value2.logExtra, value2.priceHeader, value2.priceHeaderStyle, value2.newBonusText, value2.skuType, value2.status, value2.depositPrice, value2.limitText, value2.campaignStartTime, value2.campaignEndTime, value2.serverTime, value2.marketPrice, value2.activityIcon, value2.poiInfo, value2.atmosphereHeader, value2.atmosphereBackground, value2.campaignSubType, value2.hasGivenProduct, value2.givenProductStock, value2.skuBanner, value2.showStock, value2.showPriceStyle, value2.discountPriceStyleType, value2.logPb, value2.defaultButtons, value2.displayConfig, value2.carAdaptComponent, value2.orderComponent, value2.firstPrice, value2.firstPricePrefix, value2.firstPriceSuffix, value2.firstPriceIsUnderline, value2.firstPriceSupplement, value2.secondPrice, value2.secondPricePrefix, value2.secondPriceSuffix, value2.secondPriceIsUnderline, value2.secondPriceIsReducePrice, value2.secondPriceSupplement, value2.priceType, value2.regularPrice, value2.regularPricePrefix, value2.regularPriceSuffix, value2.regularPriceIsUnderline, value2.regularPriceSupplement, value2.hotMinPrice, value2.hotMaxPrice, value2.hotPricePrefix, value2.hotPriceSupplement, value2.atmosphereStyle, value2.productExtra, value2.buttonTipComponent, value2.showTrackParams, value2.addCartGuideInfo, value2.updateActionOption);
                } else {
                    skuInfoVOCopy = null;
                }
                qLiveData.postValue(skuInfoVOCopy);
            }
        }
    }

    public final void Bl1(Integer num, String str, String str2, String str3) {
        Map<String, Object> addCartTrackMeta;
        try {
            String strOptString = new JSONObject(str).optString("btm_show_id");
            Intrinsics.checkNotNull(strOptString);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String entranceInfo = this.b.getEntranceInfo();
            if (entranceInfo != null) {
                linkedHashMap.put("entrance_info", entranceInfo);
            }
            SkuExtraData skuExtraData = this.b.getSkuExtraData();
            if (skuExtraData != null && (addCartTrackMeta = skuExtraData.getAddCartTrackMeta()) != null) {
                for (Map.Entry<String, Object> entry : addCartTrackMeta.entrySet()) {
                    if (entry.getValue() != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            AddCartDirectlyHelper.LJI(num, str2, strOptString, str3, linkedHashMap);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.sku3", "senacar1sue", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void al1(final Context context, final IChainMonitor iChainMonitor, final String orderUrl, final String tag, final Function1<? super String, Unit> function1) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderUrl, "orderUrl");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (iChainMonitor != null) {
            iChainMonitor.addPoint(ChainPoint.AUTO_COUPON_START, Long.valueOf(System.currentTimeMillis()));
        }
        ECProcessMonitor.LIZ.getClass();
        ECProcessMonitor.LIZIZ("ec_sku", "/aweme/v2/shop/coupon/apply/auto/").LIZLLL();
        CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
        String marketChannel = null;
        final String strCreateDurationMonitor = commerceMonitorManager.createDurationMonitor(MonitorScenes.EC_SKU_COUPON_APPLY_API_DURATION, null);
        if (this.b.isLiveSkuCheck()) {
            commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, "live");
        } else if (this.b.isFromAnchorV3()) {
            commerceMonitorManager.setCategory(strCreateDurationMonitor, Scene.SCENE_SERVICE, UGCMonitor.TYPE_VIDEO);
        }
        commerceMonitorManager.setCategory(strCreateDurationMonitor, "type", "multiple");
        commerceMonitorManager.setCategory(strCreateDurationMonitor, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "coupon/apply/auto/");
        commerceMonitorManager.startMetricDurationMonitor(strCreateDurationMonitor, MetricNames.API_DURATION, null);
        final long jJl1 = jl1() * il1();
        SkuRepository skuRepository = this.G4;
        String productId = this.b.getProductId();
        String str = "";
        if (productId == null) {
            productId = "";
        }
        String shopId = this.b.getShopId();
        if (shopId != null) {
            str = shopId;
        }
        SkuExtraData skuExtraData = this.b.getSkuExtraData();
        if (skuExtraData != null) {
            marketChannel = skuExtraData.getMarketChannel();
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(skuRepository.LIZJ(productId, str, jJl1, marketChannel, this.b.getAuthorId(), this.b.getSecAuthorId(), this.b.getChannelId(), this.b.getChannelType())).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<PromotionAutoApplyCouponResponse, Unit>() { // from class: com.bytedance.android.ec.common.impl.sku.SkuViewModel$applyCouponAuto$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PromotionAutoApplyCouponResponse promotionAutoApplyCouponResponse) throws JSONException {
                final PromotionAutoApplyCouponResponse promotionAutoApplyCouponResponse2 = promotionAutoApplyCouponResponse;
                CommerceMonitorManager commerceMonitorManager2 = CommerceMonitorManager.INSTANCE;
                commerceMonitorManager2.stopMetricDurationMonitor(strCreateDurationMonitor, MetricNames.API_DURATION);
                commerceMonitorManager2.reportAndRemoveDurationMonitor(strCreateDurationMonitor);
                IChainMonitor iChainMonitor2 = iChainMonitor;
                if (iChainMonitor2 != null) {
                    iChainMonitor2.addPoint(ChainPoint.AUTO_COUPON_END, Long.valueOf(System.currentTimeMillis()));
                }
                if (C348120De3.LIZ(this.E.getValue())) {
                    Context context2 = context;
                    UIUtils.displayToast(context2, PluginResourcesKt.string(context2, R.string.__res_0x7f118332, this.E.getValue()));
                } else if (jJl1 != this.jl1() * this.il1()) {
                    this.al1(context, iChainMonitor, orderUrl, tag, function1);
                } else {
                    ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                    if (!eCAppInfoService.isDouyinAndDefault() && !eCAppInfoService.isLegou()) {
                        String toast = promotionAutoApplyCouponResponse2.getToast();
                        if (toast != null) {
                            this.fl1(toast);
                        }
                    } else {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SkuViewModel$applyCouponAuto$2_invoke");
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0DfQ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String toast2 = promotionAutoApplyCouponResponse2.getToast();
                                if (toast2 != null) {
                                    ECHostUIService.INSTANCE.showToast(ECAppInfoService.INSTANCE.getApplicationContext(), toast2, false, false);
                                }
                            }
                        }, 1000L);
                    }
                    this.b1 = promotionAutoApplyCouponResponse2.getCouponIds();
                    Function1<String, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(orderUrl);
                    } else {
                        this.V0.setValue(new Action<>(new Triple(orderUrl, iChainMonitor, tag)));
                    }
                    ECProcessMonitor.LIZ.getClass();
                    C335990Cza c335990CzaLIZIZ = ECProcessMonitor.LIZIZ("ec_sku", "/aweme/v2/shop/coupon/apply/auto/");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("toast", promotionAutoApplyCouponResponse2.getToast());
                    jSONObject.put("coupon_ids", promotionAutoApplyCouponResponse2.getCouponIds());
                    ActionRateListener.LIZJ(c335990CzaLIZIZ, jSONObject, null, false, 6);
                    if (promotionAutoApplyCouponResponse2.getStatusCode() == 0) {
                        c335990CzaLIZIZ.LJI();
                    } else {
                        int statusCode = promotionAutoApplyCouponResponse2.getStatusCode();
                        String statusMsg = promotionAutoApplyCouponResponse2.getStatusMsg();
                        if (statusMsg == null) {
                            statusMsg = "";
                        }
                        c335990CzaLIZIZ.LJIIIIZZ(statusCode, statusMsg);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 3), new AConsumerS95S0100000_7((Function1) new ALambdaS133S1100000_7(strCreateDurationMonitor, this, 0), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public final void Zk1(int i, String comboId, String comboNum, String extra, String channelId, String str) {
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        SkuRepository skuRepository = this.G4;
        String productId = this.b.getProductId();
        if (productId == null) {
            productId = "";
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(skuRepository.LIZIZ(i, productId, comboId, comboNum, extra, channelId, str)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS7S3100000_7(this, comboId, comboNum, extra, 1), 3), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 9), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }

    public static void hl1(SkuViewModel skuViewModel, String str, Pair[] params, String str2, PageFinder pageFinder, Map map, int i) {
        String strPeekContent;
        Object obj;
        String strOptString;
        JSONObject jSONObjectLJFF;
        String strOptString2;
        String planNo;
        String materialNo;
        String resourceNo;
        String str3;
        SkuInstallmentItemInfo installmentInfo;
        SkuTermInfo termInfo;
        SkuInstallmentItemInfo installmentInfo2;
        SkuTermInfo termInfo2;
        SkuInstallmentItemInfo installmentInfo3;
        SkuTermInfo termInfo3;
        SkuInstallmentItemInfo installmentInfo4;
        SkuTermInfo termInfo4;
        String transitionTrackerData;
        JSONObject jSONObjectLJFF2;
        String transitionTrackerData2;
        JSONObject jSONObjectLJFF3;
        SkuItemInfoVO skuItemInfoVO;
        String actionName = str;
        PageFinder pageFinder2 = pageFinder;
        String str4 = str2;
        String bizType = null;
        if ((i & 4) != 0) {
            str4 = null;
        }
        if ((i & 8) != 0) {
            pageFinder2 = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        skuViewModel.getClass();
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZ = C348060Ddx.LIZ(skuViewModel.b.getRoomItemType(), actionName);
        if (skuViewModel.b.isLiveSkuCheck() || (skuViewModel.b.isFromMatchLive() && !StringsKt__StringsJVMKt.startsWith$default(strLIZ, "livesdk", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(strLIZ, "vs_", false, 2, null))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_");
            sb.append(strLIZ);
            actionName = StringBuilderCache.release(sb);
        }
        Action<String> value = skuViewModel.J4.getValue();
        if (value != null) {
            strPeekContent = value.peekContent();
        } else {
            strPeekContent = null;
        }
        SkuInfoVO value2 = skuViewModel.a.getValue();
        if (map == null) {
            if (value2 != null) {
                Map<String, SkuItemInfoVO> skuList = value2.getSkuList();
                if (skuList == null || (skuItemInfoVO = skuList.get(strPeekContent)) == null || (map = skuItemInfoVO.getShowEventTrack()) == null) {
                    map = value2.getShowTrackParams();
                }
            } else {
                map = null;
            }
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(19);
        spreadBuilder.addSpread(params);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair(entry.getKey(), entry.getValue()));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Pair[0]));
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(skuViewModel.b.getMethod());
        if (strTakeIfNotEmpty == null) {
            strTakeIfNotEmpty = "others";
        }
        spreadBuilder.add(TuplesKt.to("sku_from", strTakeIfNotEmpty));
        spreadBuilder.add(TuplesKt.to("fxh_method", skuViewModel.S));
        spreadBuilder.add(TuplesKt.to("fxh_method_list", ArraysKt___ArraysKt.joinToString$default(CollectionsKt___CollectionsKt.toIntArray(skuViewModel.f5290O), (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
        String str5 = skuViewModel.Q;
        str5.toString();
        spreadBuilder.add(TuplesKt.to("recommend_fxh_method", str5));
        boolean z = skuViewModel.P;
        String str6 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        spreadBuilder.add(TuplesKt.to("is_creavailable", obj));
        if (!skuViewModel.P1) {
            str6 = "0";
        }
        spreadBuilder.add(TuplesKt.to("if_detail_change", str6));
        SkuExtraData skuExtraData = skuViewModel.b.getSkuExtraData();
        if (skuExtraData == null || (transitionTrackerData2 = skuExtraData.getTransitionTrackerData()) == null || (jSONObjectLJFF3 = C348120De3.LJFF(transitionTrackerData2)) == null || (strOptString = jSONObjectLJFF3.optString("module_label")) == null) {
            String entranceInfo = skuViewModel.b.getEntranceInfo();
            if (entranceInfo != null && (jSONObjectLJFF = C348120De3.LJFF(entranceInfo)) != null) {
                strOptString = jSONObjectLJFF.optString("module_label");
            } else {
                strOptString = null;
            }
        }
        spreadBuilder.add(TuplesKt.to("module_label", strOptString));
        SkuExtraData skuExtraData2 = skuViewModel.b.getSkuExtraData();
        if (skuExtraData2 != null && (transitionTrackerData = skuExtraData2.getTransitionTrackerData()) != null && (jSONObjectLJFF2 = C348120De3.LJFF(transitionTrackerData)) != null) {
            strOptString2 = jSONObjectLJFF2.optString("carrier_type");
        } else {
            strOptString2 = null;
        }
        spreadBuilder.add(TuplesKt.to("carrier_type", strOptString2));
        if (value2 != null && (installmentInfo4 = value2.getInstallmentInfo()) != null && (termInfo4 = installmentInfo4.getTermInfo()) != null) {
            planNo = termInfo4.getPlanNo();
        } else {
            planNo = null;
        }
        spreadBuilder.add(TuplesKt.to("plan_no", C348120De3.LIZJ(planNo)));
        if (value2 != null && (installmentInfo3 = value2.getInstallmentInfo()) != null && (termInfo3 = installmentInfo3.getTermInfo()) != null) {
            materialNo = termInfo3.getMaterialNo();
        } else {
            materialNo = null;
        }
        spreadBuilder.add(TuplesKt.to("material_no", C348120De3.LIZJ(materialNo)));
        if (value2 != null && (installmentInfo2 = value2.getInstallmentInfo()) != null && (termInfo2 = installmentInfo2.getTermInfo()) != null) {
            resourceNo = termInfo2.getResourceNo();
        } else {
            resourceNo = null;
        }
        spreadBuilder.add(TuplesKt.to("resource_no", C348120De3.LIZJ(resourceNo)));
        if (value2 != null && (installmentInfo = value2.getInstallmentInfo()) != null && (termInfo = installmentInfo.getTermInfo()) != null) {
            bizType = termInfo.getBizType();
        }
        spreadBuilder.add(TuplesKt.to("biztype", C348120De3.LIZJ(bizType)));
        if (skuViewModel.b4) {
            str3 = "big_pic_noprice";
        } else if (skuViewModel.l4) {
            if (skuViewModel.k4) {
                str3 = "small_pic_price";
            } else {
                str3 = "small_pic_noprice";
            }
        } else if (skuViewModel.k4) {
            str3 = "small_nopic_price";
        } else {
            str3 = "small_nopic_noprice";
        }
        spreadBuilder.add(TuplesKt.to("sku_panel_model", str3));
        spreadBuilder.add(TuplesKt.to("fxh_method_voucher_list", CollectionsKt___CollectionsKt.joinToString$default(skuViewModel.R, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
        spreadBuilder.add(TuplesKt.to("show_service_code", CollectionsKt___CollectionsKt.joinToString$default(skuViewModel.s4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
        String str7 = skuViewModel.u4;
        if (str7 == null) {
            str7 = "";
        }
        spreadBuilder.add(TuplesKt.to("show_logistics_code", str7));
        spreadBuilder.add(TuplesKt.to("sku_show_session_id", skuViewModel.t4));
        skuViewModel.doEventAction(actionName, str4, pageFinder2, (Pair<String, String>[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x02d0 A[PHI: r6
      0x02d0: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v4 java.lang.String) binds: [B:63:0x02bb, B:65:0x02ce] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void tl1(com.bytedance.android.ec.model.sku.SkuParams r11, com.bytedance.android.ec.common.api.ISkuLiveService r12, java.lang.String r13, kotlin.jvm.functions.Function0<java.lang.String> r14, kotlin.jvm.functions.Function2<? super com.bytedance.android.ec.model.sku.SkuParams, ? super java.lang.Long, kotlin.Unit> r15, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r16, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuProductDetailInfo, kotlin.Unit> r17, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuCartResult, kotlin.Unit> r18, kotlin.jvm.functions.Function1<? super com.bytedance.android.ec.model.sku.SkuCheckResult, kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.SkuViewModel.tl1(com.bytedance.android.ec.model.sku.SkuParams, com.bytedance.android.ec.common.api.ISkuLiveService, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1):void");
    }

    public final void Yk1(int i, String originType, String originId, String comboId, String comboNum, String specDesc, String deviceId, String extra, String channelId, String str) {
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(comboId, "comboId");
        Intrinsics.checkNotNullParameter(comboNum, "comboNum");
        Intrinsics.checkNotNullParameter(specDesc, "specDesc");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        SkuRepository skuRepository = this.G4;
        String promotionId = this.b.getPromotionId();
        String productId = this.b.getProductId();
        if (productId == null) {
            productId = "";
        }
        Disposable disposableSubscribe = SchedulerUtilKt.io2main(skuRepository.LIZ(promotionId, productId, originType, originId, comboId, comboNum, specDesc, deviceId, extra, this.b.getAuthorId(), this.b.getSecAuthorId(), channelId, i, str)).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS7S3100000_7(this, comboId, comboNum, extra, 0), 3), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(this, 8), 3));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        DisposableScopeKt.addTo(disposableSubscribe, this);
    }
}
