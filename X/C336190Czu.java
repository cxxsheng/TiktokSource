package X;

import O.O;
import X.AbstractC327660Cm9;
import X.C336190Czu;
import X.C336200Czv;
import X.InterfaceC335580Cyv;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.event.AddShopCartSuccessEvent;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.helper.ECHostUIService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.ExecuteContext;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.bcm.track.api.EcomBcmTracker;
import com.bytedance.android.shopping.anchorv4.data.api.AnchorV4Api;
import com.bytedance.android.shopping.anchorv4.dto.AddCartResponse;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONObject;

/* renamed from: X.0Czu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336190Czu extends AbstractC327660Cm9<C336200Czv> implements ByteXGenericLifecycleObserver {
    public final AnchorV4VM a;
    public final LifecycleOwner b;
    public final CompositeDisposable c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.c.clear();
    }

    public C336190Czu(AnchorV4VM anchorV4VM, LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
        this.b = lifecycleOwner;
        this.c = new CompositeDisposable();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    public static void LIZLLL(Map map, Map map2) {
        String strValueOf;
        if (map2 == null) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            Object value = entry.getValue();
            if (value == null || (strValueOf = value.toString()) == null) {
                strValueOf = "";
            }
            Object value2 = entry.getValue();
            if (value2 != null && (value2 instanceof Number)) {
                Number number = (Number) value2;
                if (number.intValue() == number.doubleValue()) {
                    strValueOf = String.valueOf(number.intValue());
                }
            }
            map.put(entry.getKey(), strValueOf);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C336200Czv> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        String str;
        Map map2;
        Map map3;
        Map map4;
        Intrinsics.checkNotNullParameter(action, "action");
        Map map5 = null;
        if (map == null) {
            return CheckParamResult.Companion.errorResult("params is null");
        }
        Object obj = map.get("btm_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        boolean z = map.get("business_line_id") instanceof Integer;
        Object obj2 = map.get("add_cart_params");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        Object obj3 = map.get("add_cart_extra_params");
        if (obj3 instanceof Map) {
            map3 = (Map) obj3;
        } else {
            map3 = null;
        }
        Object obj4 = map.get("sku_info");
        if (obj4 instanceof Map) {
            map4 = (Map) obj4;
        } else {
            map4 = null;
        }
        Object obj5 = map.get("add_cart_track_meta");
        if (obj5 instanceof Map) {
            map5 = (Map) obj5;
        }
        return CheckParamResult.Companion.normalResult(new C336200Czv(str, map2, map3, map4, map5));
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(final ActionContext actionContext, final SlcCommonAction action, Object obj, final ActionUIContext actionUIContext, final ExecuteContext executeContext) {
        String strTakeIfNotEmpty;
        PageFinder pageFinderVia;
        final String btmShowId;
        Object obj2;
        String strAppendEntranceInfoWhenCartAdd;
        String str;
        String str2;
        View view;
        final C336200Czv c336200Czv = (C336200Czv) obj;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        final Function3<AddCartResponse, String, Map<String, ? extends String>, Unit> function3 = new Function3<AddCartResponse, String, Map<String, ? extends String>, Unit>() { // from class: com.bytedance.android.shopping.slice.action.addcart.PDPAddCartActionHandler$onHandle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(AddCartResponse addCartResponse, String str3, Map<String, ? extends String> map) {
                Map<String, Object> map2;
                String string;
                Lifecycle lifecycle;
                AddCartResponse addCartRes = addCartResponse;
                String str4 = str3;
                Map<String, ? extends String> reqParams = map;
                Intrinsics.checkNotNullParameter(addCartRes, "addCartRes");
                Intrinsics.checkNotNullParameter(reqParams, "reqParams");
                LifecycleOwner lifecycleOwner = this.this$0.b;
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.this$0);
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AutoAddCart");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request success, count=");
                sb.append(addCartRes.getCount());
                eCLoggerTag.i(StringBuilderCache.release(sb));
                ExecuteContext executeContext2 = executeContext;
                if (executeContext2 != null) {
                    C336190Czu c336190Czu = this.this$0;
                    Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("cart_res", addCartRes));
                    c336190Czu.getClass();
                    AbstractC327660Cm9.LIZIZ(executeContext2, mapMapOf);
                }
                C336190Czu c336190Czu2 = this.this$0;
                String cartId = addCartRes.getCartId();
                C336200Czv c336200Czv2 = c336200Czv;
                if (c336200Czv2 != null) {
                    map2 = c336200Czv2.LJ;
                } else {
                    map2 = null;
                }
                c336190Czu2.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("btm_show_id", str4);
                    jSONObject.put("cart_id", cartId);
                    if (map2 != null) {
                        for (Map.Entry<String, Object> entry : map2.entrySet()) {
                            if (entry.getValue() != null) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value != null) {
                                    string = value.toString();
                                } else {
                                    string = null;
                                }
                                jSONObject.put(key, string);
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.add6.pdp1", "racar1su", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ECEventService.INSTANCE.logV3("add_cart_success", jSONObject);
                this.this$0.getClass();
                EventBus.getDefault().post(new AddShopCartSuccessEvent(addCartRes.getCount(), null, 101, reqParams.get("product_id"), addCartRes.getCartNumWithBusinessLine(), reqParams.get("combo_id"), reqParams.get("combo_num"), null, null, null, null, null, null, null, addCartRes.getSchema(), true, null));
                return Unit.INSTANCE;
            }
        };
        final Function3<String, String, String, Unit> function32 = new Function3<String, String, String, Unit>() { // from class: com.bytedance.android.shopping.slice.action.addcart.PDPAddCartActionHandler$onHandle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4, String str5) {
                Map<String, Object> map;
                String string;
                Lifecycle lifecycle;
                String str6 = str3;
                String str7 = str4;
                String str8 = str5;
                LifecycleOwner lifecycleOwner = this.this$0.b;
                if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.this$0);
                }
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("AutoAddCart");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request fail, ");
                sb.append(str6);
                eCLoggerTag.i(StringBuilderCache.release(sb));
                ECHostUIService eCHostUIService = ECHostUIService.INSTANCE;
                Activity activity = actionContext.getActivity();
                if (str7 == null) {
                    str7 = "网络异常";
                }
                eCHostUIService.showToast(activity, str7, false, false);
                ExecuteContext executeContext2 = executeContext;
                if (executeContext2 != null) {
                    AbstractC327660Cm9.LIZ(this.this$0, executeContext2);
                }
                C336190Czu c336190Czu = this.this$0;
                C336200Czv c336200Czv2 = c336200Czv;
                if (c336200Czv2 != null) {
                    map = c336200Czv2.LJ;
                } else {
                    map = null;
                }
                c336190Czu.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("btm_show_id", str8);
                    if (map != null) {
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            if (entry.getValue() != null) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (value != null) {
                                    string = value.toString();
                                } else {
                                    string = null;
                                }
                                jSONObject.put(key, string);
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.add6.pdp1", "racar1fa", "java/lang/Throwable", ProfileManager.VERSION);
                }
                ECEventService.INSTANCE.logV3("add_cart_fail", jSONObject);
                return Unit.INSTANCE;
            }
        };
        if (c336200Czv == null) {
            function32.invoke("params is null", null, null);
            return;
        }
        BtmModel btmModel = new BtmModel();
        String str3 = c336200Czv.LIZ;
        if (str3 == null || (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str3)) == null) {
            strTakeIfNotEmpty = "a1.b8094.c7963.d8736";
        }
        btmModel.setBtm(strTakeIfNotEmpty);
        if (actionUIContext == null || (view = actionUIContext.getView()) == null || (pageFinderVia = PageFinder.via(view)) == null) {
            pageFinderVia = PageFinder.via("a1.b8094.c0.d0");
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        }
        btmModel.setPageFinder(pageFinderVia);
        btmModel.setBcm(new BcmParams());
        BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(btmModel.getPageFinder());
        String str4 = "";
        if (btmPageInfo == null || (btmShowId = btmPageInfo.getBtmShowId()) == null) {
            btmShowId = "";
        }
        String bcmChainWhenCartAdd = EcomBcmTracker.getBcmChainWhenCartAdd(btmModel);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (bcmChainWhenCartAdd == null) {
            bcmChainWhenCartAdd = "";
        }
        linkedHashMap.put("bcm_chain", bcmChainWhenCartAdd);
        LIZLLL(linkedHashMap, c336200Czv.LIZIZ);
        LIZLLL(linkedHashMap, c336200Czv.LIZLLL);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Map<String, Object> map = c336200Czv.LIZJ;
        if (map != null) {
            linkedHashMap2.putAll(map);
        }
        Map<String, Object> map2 = c336200Czv.LIZJ;
        if (map2 != null) {
            obj2 = map2.get("cart_track");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
            strAppendEntranceInfoWhenCartAdd = EcomBcmTracker.appendEntranceInfoWhenCartAdd(btmModel, str2);
        } else {
            strAppendEntranceInfoWhenCartAdd = null;
        }
        linkedHashMap2.put("cart_track", strAppendEntranceInfoWhenCartAdd);
        linkedHashMap2.put("btm_show_id", btmShowId);
        String strLJIJJ = C337620D5h.LJIJJ(linkedHashMap2);
        if (strLJIJJ != null) {
            str4 = strLJIJJ;
        }
        linkedHashMap.put(MiPushMessage.KEY_EXTRA, str4);
        try {
            Map<String, ECParamTracker> map3 = ECParamTrackerCenter.LIZ;
            InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.a.c);
            if (interfaceC335580CyvLIZJ != null) {
                interfaceC335580CyvLIZJ.LJ("/cart/cartAdd", new ALambdaS838S0100000_7((Map) linkedHashMap, 1007));
            }
            C335110CyA c335110CyA = AnchorV4Api.LIZ;
            str = btmShowId;
        } catch (Exception e) {
            e = e;
            str = btmShowId;
        }
        try {
            final String str5 = btmShowId;
            this.c.add(SchedulerUtilKt.io2main(C335110CyA.LIZIZ.addShopCartWithParams("native", linkedHashMap)).subscribe(new AConsumerS95S0100000_7((Function1) new Function1<AddCartResponse, Unit>() { // from class: com.bytedance.android.shopping.slice.action.addcart.PDPAddCartActionHandler$tryAddCart$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AddCartResponse addCartResponse) {
                    AddCartResponse addCartResponse2 = addCartResponse;
                    if (addCartResponse2.getStatusCode() == 0) {
                        Function3<AddCartResponse, String, Map<String, String>, Unit> function33 = function3;
                        Intrinsics.checkNotNull(addCartResponse2);
                        function33.invoke(addCartResponse2, btmShowId, linkedHashMap);
                    } else {
                        C336190Czu c336190Czu = this;
                        ActionContext actionContext2 = actionContext;
                        SlcCommonAction slcCommonAction = action;
                        ActionUIContext actionUIContext2 = actionUIContext;
                        ExecuteContext executeContext2 = executeContext;
                        Pair[] pairArr = new Pair[2];
                        pairArr[0] = TuplesKt.to("status_code", String.valueOf(addCartResponse2.getStatusCode()));
                        String message = addCartResponse2.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        pairArr[1] = TuplesKt.to("status_message", message);
                        c336190Czu.reportActionError("request failed", actionContext2, slcCommonAction, actionUIContext2, executeContext2, "1004", MapsKt__MapsKt.mapOf(pairArr));
                        Function3<String, String, String, Unit> function34 = function32;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("status_code=");
                        sb.append(addCartResponse2.getStatusCode());
                        sb.append(" message=");
                        sb.append(addCartResponse2.getMessage());
                        function34.invoke(StringBuilderCache.release(sb), addCartResponse2.getStatusMsg(), btmShowId);
                    }
                    Map<String, ECParamTracker> map4 = ECParamTrackerCenter.LIZ;
                    InterfaceC335580Cyv interfaceC335580CyvLIZJ2 = ECParamTrackerCenter.LIZJ(this.a.c);
                    if (interfaceC335580CyvLIZJ2 != null) {
                        interfaceC335580CyvLIZJ2.LJ("/cart/cartAdd", new ALambdaS838S0100000_7(addCartResponse2, 1008));
                    }
                    return Unit.INSTANCE;
                }
            }, 95), new AConsumerS95S0100000_7((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.shopping.slice.action.addcart.PDPAddCartActionHandler$tryAddCart$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Intrinsics.checkNotNull(th2);
                    ECExceptionMonitor.ensureNotReachHere(th2);
                    Function3<String, String, String, Unit> function33 = function32;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request error: ");
                    sb.append(th2.getMessage());
                    function33.invoke(StringBuilderCache.release(sb), null, str5);
                    CommonActionHandler.reportActionError$default(this, "request error", actionContext, action, actionUIContext, executeContext, "1004", null, 64, null);
                    return Unit.INSTANCE;
                }
            }, 95)));
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.act1.add6.pdp1", "tracar1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            function32.invoke(O.C("request exception: ", e.getMessage()), null, str);
            CommonActionHandler.reportActionError$default(this, O.C("exception: ", e.getMessage()), actionContext, action, actionUIContext, executeContext, "1004", null, 64, null);
        }
    }
}
