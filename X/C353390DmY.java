package X;

import O.O;
import Y.AActionS573S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.async.DisposableScopeKt;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.utils.CarModelSelectInfo;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.model.event.UltimateBuyUpdateFromLiveNoticeEvent;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import com.bytedance.android.ec.model.response.ProductSelectPoiInfo;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.chain.event.EventState;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.event.common.AbsYataEventCenter;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.text.ISlcTextView;
import com.bytedance.android.shopping.api.host.CertResult;
import com.bytedance.android.shopping.api.host.CertStatus;
import com.bytedance.android.shopping.api.host.ICertResultCallback;
import com.bytedance.android.shopping.api.host.IECCertService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.buynow.eventcenter.handle.SelfJsBridgeFunction;
import com.bytedance.android.shopping.buynow.eventcenter.handle.SelfScrollToBottomFunction;
import com.bytedance.android.shopping.buynow.eventcenter.handle.SelfSubmitFunction;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowOrderNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfCalCurIdFunction;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfPreviewImageFunction;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfSaveSpecShowModeFunction;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfToastFunction;
import com.bytedance.android.shopping.buynow.ultimate.func.SelfUpdateCommonEventParamsFunction;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowUIAbility;
import com.bytedance.android.shopping.sku.common.ability.SkuCommonAbility;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import com.bytedance.android.shopping.sku.common.utils.SkuBuyNowPanelHeightHelper;
import com.bytedance.android.shopping.yata.business.function.SelfCrossTriggerFunction;
import com.bytedance.android.shopping.yata.business.function.SelfDelayFunction;
import com.bytedance.android.shopping.yata.business.function.SelfMultiRegexCheckFunction;
import com.bytedance.android.shopping.yata.business.function.SelfScrollComponentToPositionFunction;
import com.bytedance.android.shopping.yata.business.function.SelfTTPayFunction;
import com.bytedance.android.shopping.yata.business.function.common.RegexCheck;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353390DmY {
    public final Activity LIZ;
    public final BuyNowFragment LIZIZ;
    public final RecyclerView LIZJ;
    public final LinearLayout LIZLLL;
    public final BuyNowViewModel LJ;
    public final YaTaInstance LJFF;
    public final CheckPayStatusController LJI;
    public final C350500Dht LJII;
    public final Map<String, RecyclerView> LJIIIIZZ;
    public final Map<String, IECJsEventSubscriber> LJIIIZ;
    public final Map<String, List<IECJsEventSubscriber>> LJIIJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2, types: [X.0DnP] */
    public final void LIZ() {
        final C353920DnP c353920DnP;
        EventBusWrapper.register(this);
        boolean z = false;
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to("buynow_trade_event", new ALambdaS891S0100000_7(this, 273)), TuplesKt.to("buynow_trade_event_async", new ALambdaS891S0100000_7(this, 274)), TuplesKt.to("buynow_trade_track_proxy", new ALambdaS891S0100000_7(this, 275)), TuplesKt.to("H5_visibilityChange", new ALambdaS891S0100000_7(this, 276))).entrySet()) {
            final C320840Cb9 c320840Cb9 = new C320840Cb9((String) entry.getKey(), (Function1) entry.getValue());
            IECJsEventSubscriber iECJsEventSubscriber = new IECJsEventSubscriber() { // from class: X.0CbA
                @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
                public void onReceiveJsEvent(JSONObject params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Function1<JSONObject, Unit> function1 = c320840Cb9.LIZIZ;
                    if (function1 != null) {
                        function1.invoke(params);
                    }
                }
            };
            ((HashMap) this.LJIIIZ).put(c320840Cb9.LIZ, iECJsEventSubscriber);
            ECLiveHybridUtil.registerJsEventSubscriber(c320840Cb9.LIZ, iECJsEventSubscriber);
        }
        final YaTaInstance yaTaInstance = this.LJFF;
        String queryParam = null;
        if (yaTaInstance != null) {
            final Activity activity = this.LIZ;
            final BuyNowFragment buyNowFragment = this.LIZIZ;
            final BuyNowViewModel buyNowViewModel = this.LJ;
            c353920DnP = new InterfaceC354070Dne(activity, buyNowFragment, buyNowViewModel, yaTaInstance, buyNowFragment) { // from class: X.0DnP
                public final Activity LIZ;
                public final BuyNowFragment LIZIZ;
                public final BuyNowViewModel LIZJ;
                public final YaTaInstance LIZLLL;
                public final IDisposableScope LJ;

                @Override // X.InterfaceC354070Dne
                public final C354010DnY LIZJ() {
                    return new C354010DnY(this.LIZLLL);
                }

                @Override // X.InterfaceC354070Dne
                public final C353940DnR LIZLLL() {
                    return new C353940DnR(this.LIZ);
                }

                @Override // X.InterfaceC354070Dne
                public final C354050Dnc LJ() {
                    return new C354050Dnc(this.LJ);
                }

                @Override // X.InterfaceC354070Dne
                public final C353970DnU LJFF() {
                    return new C353970DnU();
                }

                @Override // X.InterfaceC354070Dne
                public final C353910DnO LIZ() {
                    return new C353910DnO(this.LIZJ.c);
                }

                @Override // X.InterfaceC354070Dne
                public final C354140Dnl LIZIZ() {
                    return new C354140Dnl(this.LIZIZ.q);
                }

                @Override // X.InterfaceC354070Dne
                public final BuyNowUIAbility uiAbility() {
                    return new BuyNowUIAbility(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
                }

                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(buyNowFragment, "buyNowFragment");
                    Intrinsics.checkNotNullParameter(buyNowViewModel, "viewModel");
                    Intrinsics.checkNotNullParameter(yaTaInstance, "yataInstance");
                    Intrinsics.checkNotNullParameter(buyNowFragment, "disposableScope");
                    this.LIZ = activity;
                    this.LIZIZ = buyNowFragment;
                    this.LIZJ = buyNowViewModel;
                    this.LIZLLL = yaTaInstance;
                    this.LJ = buyNowFragment;
                }
            };
        } else {
            c353920DnP = null;
        }
        C352460Dl3 staticState = this.LJ.a;
        Intrinsics.checkNotNullParameter(staticState, "staticState");
        IBuyNowQuery iBuyNowQuery = staticState.LIZ;
        if (iBuyNowQuery != null) {
            queryParam = iBuyNowQuery.getQueryParam("use_new_self_event");
        }
        if (Intrinsics.areEqual(queryParam, ProfileManager.VERSION) || (staticState.LIZIZ() && ECSettingKeys.getECOM_BUYNOW_SELF_EVENT_REFACTOR() == 1)) {
            z = true;
        }
        if (z) {
            YaTaInstance yaTaInstance2 = this.LJFF;
            if (yaTaInstance2 != null && c353920DnP != null) {
                yaTaInstance2.LJJ("selfDelay", new SelfDelayFunction(c353920DnP));
                yaTaInstance2.LJJ("selfLoading", new AbsASyncHandleFunction(c353920DnP) { // from class: X.0DnQ
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                        Object obj;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                        C639902Uw.LIZ("selfLoading", "selfLoading starts");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("flag");
                        } else {
                            obj = null;
                        }
                        if (!(obj instanceof Boolean)) {
                            obj = null;
                        }
                        if (this.LIZ.LJFF().isTruthyValue(obj)) {
                            this.LIZ.uiAbility().setLoading(true);
                        } else {
                            this.LIZ.uiAbility().setLoading(false);
                        }
                        C639902Uw.LIZ("selfLoading", "selfLoading finishes");
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                    }
                });
                yaTaInstance2.LJJ("selfQuitPage", new C0E64(c353920DnP) { // from class: X.0DnI
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        C639902Uw.LIZ("selfLoading", "selfQuitPage starts");
                        this.LIZ.uiAbility().quitPage();
                        C639902Uw.LIZ("selfLoading", "selfQuitPage finishes");
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfScrollItemToPosition", new C0E64(c353920DnP) { // from class: X.0DnX
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Object obj;
                        String str;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("position");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        View triggerView = this.LIZ.LIZJ().getTriggerView(input);
                        if (this.LIZ.LJFF().isFalsyValue(triggerView)) {
                            C354060Dnd.LIZ(this.LIZ, "selfScrollItemToPosition", "touch view is null", input);
                            return C0E67.LIZJ(false, null, null, 7);
                        }
                        if (Intrinsics.areEqual(str, "horizontal_center")) {
                            BuyNowUIAbility buyNowUIAbilityUiAbility = this.LIZ.uiAbility();
                            Intrinsics.checkNotNull(triggerView);
                            buyNowUIAbilityUiAbility.scrollItemToPosition(triggerView, str);
                        } else {
                            C354060Dnd.LIZ(this.LIZ, "selfScrollItemToPosition", "position is not support", input);
                        }
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfScrollToPosition", new C0E64(c353920DnP) { // from class: X.0DnZ
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Object obj;
                        String str;
                        Object obj2;
                        String str2;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("view_code");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        if (eventFields != null) {
                            obj2 = eventFields.get("position");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof String) {
                            str2 = (String) obj2;
                        } else {
                            str2 = null;
                        }
                        View viewByCode = this.LIZ.uiAbility().getViewByCode(str);
                        if (this.LIZ.LJFF().isFalsyValue(viewByCode)) {
                            viewByCode = this.LIZ.LIZJ().getPopupView(str);
                        }
                        if (this.LIZ.LJFF().isFalsyValue(viewByCode)) {
                            viewByCode = this.LIZ.LIZJ().getViewByCode(str);
                        }
                        if (this.LIZ.LJFF().isFalsyValue(viewByCode)) {
                            C354060Dnd.LIZ(this.LIZ, "selfScrollToPosition", "target view is empty", input);
                            return C0E67.LIZJ(false, null, null, 7);
                        }
                        if (!Intrinsics.areEqual(str2, "bottom") && !Intrinsics.areEqual(str2, "top")) {
                            C354060Dnd.LIZ(this.LIZ, "selfScrollToPosition", "position is not support", input);
                        } else {
                            BuyNowUIAbility buyNowUIAbilityUiAbility = this.LIZ.uiAbility();
                            Intrinsics.checkNotNull(viewByCode);
                            buyNowUIAbilityUiAbility.scrollToPosition(viewByCode, str2);
                        }
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfOpenDialog", new C0E64(c353920DnP) { // from class: X.0DnL
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        this.LIZ.uiAbility().setDialog(true);
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfCloseDialog", new C0E64(c353920DnP) { // from class: X.0DnJ
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        C639902Uw.LIZ("selfCloseDialog", "selfCloseDialog starts");
                        this.LIZ.uiAbility().setDialog(false);
                        C639902Uw.LIZ("selfCloseDialog", "selfCloseDialog finishes");
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfRegexCheck", new C0E64(c353920DnP) { // from class: X.0Dna
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Object obj;
                        List list;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("regex_rules");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof List) {
                            list = (List) obj;
                        } else {
                            list = null;
                        }
                        if (RegexCheck.LIZ("selfRegexCheck", this.LIZ, list, this.LIZ.LIZJ().getNodeFields(input), input, this.LIZ.LIZJ().getNodeId(input))) {
                            return C0E67.LIZJ(false, null, null, 7);
                        }
                        return C0E67.LIZ(false, true, "no match", null, null, 57);
                    }
                });
                yaTaInstance2.LJJ("selfMultiRegexCheck", new SelfMultiRegexCheckFunction(c353920DnP));
                yaTaInstance2.LJJ("selfSendEvent", new C0E64(c353920DnP) { // from class: X.0DnT
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Object obj;
                        String str;
                        Object obj2;
                        Map map;
                        Object obj3;
                        List<String> list;
                        Map<String, ? extends Object> linkedHashMap;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("event_name");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str = (String) obj;
                        } else {
                            str = null;
                        }
                        Map<String, Object> eventFields2 = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields2 != null) {
                            obj2 = eventFields2.get("event_params");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof Map) {
                            map = (Map) obj2;
                        } else {
                            map = null;
                        }
                        Map<String, Object> eventFields3 = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields3 != null) {
                            obj3 = eventFields3.get("event_params_keys");
                        } else {
                            obj3 = null;
                        }
                        if (obj3 instanceof List) {
                            list = (List) obj3;
                        } else {
                            list = null;
                        }
                        if (this.LIZ.LJFF().isFalsyValue(str)) {
                            C354060Dnd.LIZ(this.LIZ, "selfSendEvent", "event_name is empty", input);
                            return C0E67.LIZ(false, false, "event_name is empty", null, null, 57);
                        }
                        if (map == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(map)) == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                        if (list != null) {
                            for (String str2 : list) {
                                linkedHashMap.put(str2, this.LIZ.uiAbility().getPageStatusValueForKey(str2));
                            }
                        }
                        C353910DnO c353910DnOLIZ = this.LIZ.LIZ();
                        Intrinsics.checkNotNull(str);
                        c353910DnOLIZ.tracker(str, linkedHashMap);
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfReadFieldAndTrigger", new C0E64(c353920DnP) { // from class: X.0DnW
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        String string;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Object objLJJIFFI = input.LJJIFFI("field_path", Reflection.getOrCreateKotlinClass(String.class));
                        if (!(objLJJIFFI instanceof String)) {
                            objLJJIFFI = null;
                        }
                        String str = (String) objLJJIFFI;
                        if (this.LIZ.LJFF().isFalsyValue(str)) {
                            C354060Dnd.LIZ(this.LIZ, "selfReadFieldAndTrigger", "field_path is empty", input);
                            return C0E67.LIZ(false, false, "field_path is empty", null, null, 57);
                        }
                        Object obj = this.LIZ.LJFF().get(this.LIZ.LIZJ().getNodeFields(input), str, null);
                        if (this.LIZ.LJFF().isFalsyValue(obj)) {
                            InterfaceC354070Dne interfaceC354070Dne = this.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("target ");
                            sb.append(str);
                            sb.append(" is empty");
                            C354060Dnd.LIZ(interfaceC354070Dne, "selfReadFieldAndTrigger", StringBuilderCache.release(sb), input);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("target ");
                            sb2.append(str);
                            sb2.append(" is empty");
                            return C0E67.LIZ(false, false, StringBuilderCache.release(sb2), null, null, 57);
                        }
                        String nodeId = this.LIZ.LIZJ().getNodeId(input);
                        C354010DnY c354010DnYLIZJ = this.LIZ.LIZJ();
                        if (obj != null) {
                            string = obj.toString();
                        } else {
                            string = null;
                        }
                        c354010DnYLIZJ.triggerEvent(null, nodeId, string, null);
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
                yaTaInstance2.LJJ("selfTTPay", new SelfTTPayFunction(c353920DnP));
            }
        } else {
            YaTaInstance yaTaInstance3 = this.LJFF;
            if (yaTaInstance3 != null) {
                final IDisposableScope iDisposableScope = this.LJI.LIZLLL;
                final BuyNowViewModel buyNowViewModel2 = this.LJ;
                yaTaInstance3.LJJ("selfDelay", new AbsASyncHandleFunction(iDisposableScope, buyNowViewModel2) { // from class: X.0Dn2
                    public final IDisposableScope LIZ;
                    public final BuyNowViewModel LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(iDisposableScope, "disposableScope");
                        Intrinsics.checkNotNullParameter(buyNowViewModel2, "viewModel");
                        this.LIZ = iDisposableScope;
                        this.LIZIZ = buyNowViewModel2;
                    }

                    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) throws Throwable {
                        Object obj;
                        Integer num;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                        BuyNowLog.LIZLLL("selfDelay", "selfDelay starts");
                        Map<String, Object> mapLJJII = input.LJJII();
                        Long lValueOf = null;
                        if (mapLJJII != null) {
                            obj = mapLJJII.get("duration");
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                            lValueOf = Long.valueOf(num.intValue());
                        }
                        long jLJII = C337620D5h.LJII(lValueOf);
                        if (jLJII == 0) {
                            BuyNowLog.LIZLLL("selfDelay", "duration is 0");
                            C352810Dlc.LIZLLL(this.LIZIZ.c, "selfDelay", "duration is null", input);
                        }
                        Disposable disposableSubscribe = Completable.timer(jLJII, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).subscribe(new AActionS573S0100000_7(chainNextCallback, 4));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                        DisposableScopeKt.addTo(disposableSubscribe, this.LIZ);
                    }
                });
            }
            YaTaInstance yaTaInstance4 = this.LJFF;
            if (yaTaInstance4 != null) {
                final C352400Dkx c352400Dkx = this.LJI.LIZJ;
                yaTaInstance4.LJJ("selfLoading", new AbsASyncHandleFunction(c352400Dkx) { // from class: X.0Dmb
                    public final C352400Dkx LIZ;

                    {
                        this.LIZ = c352400Dkx;
                    }

                    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                        Object obj;
                        String string;
                        Intrinsics.checkNotNullParameter(input, "input");
                        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                        BuyNowLog.LIZLLL("selfLoading", "selfLoading starts");
                        Map<String, Object> mapLJJII = input.LJJII();
                        if (mapLJJII != null && (obj = mapLJJII.get("flag")) != null && (string = obj.toString()) != null && C337620D5h.LJIIJJI(string, false)) {
                            C352400Dkx c352400Dkx2 = this.LIZ;
                            if (c352400Dkx2 != null) {
                                c352400Dkx2.LIZIZ(new C352520Dl9(false, false));
                            }
                        } else {
                            C352400Dkx c352400Dkx3 = this.LIZ;
                            if (c352400Dkx3 != null) {
                                c352400Dkx3.LIZJ();
                            }
                        }
                        BuyNowLog.LIZLLL("selfLoading", "selfLoading finishes");
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                    }
                });
            }
            YaTaInstance yaTaInstance5 = this.LJFF;
            if (yaTaInstance5 != null) {
                final BuyNowFragment buyNowFragment2 = this.LIZIZ;
                yaTaInstance5.LJJ("selfQuitPage", new C0E64(buyNowFragment2) { // from class: X.0Dma
                    public final BuyNowFragment LIZ;

                    {
                        Intrinsics.checkNotNullParameter(buyNowFragment2, "fragment");
                        this.LIZ = buyNowFragment2;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        JSONObject jSONObjectAnyToJSONObject;
                        String strOptString;
                        Intrinsics.checkNotNullParameter(input, "input");
                        BuyNowLog.LIZLLL("selfQuitPage", "selfQuitPage starts");
                        Object objLJJII = input.LJJII();
                        if (objLJJII != null) {
                            try {
                                if (objLJJII instanceof String) {
                                    jSONObjectAnyToJSONObject = new JSONObject((String) objLJJII);
                                } else {
                                    jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), objLJJII);
                                    if (jSONObjectAnyToJSONObject != null) {
                                    }
                                    strOptString = null;
                                }
                                strOptString = jSONObjectAnyToJSONObject.optString("close_method");
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.SelfQuitPageFunction", "oexesy", "java/lang/Exception", ProfileManager.VERSION);
                                BuyNowLog.LIZLLL("selfQuitPage", "error transforming fields to JSONObject");
                                C352810Dlc.LIZLLL(this.LIZ.xV().c, "selfQuitPage", "error when transform yata fields to JSON", input);
                                return C0E67.LIZ(false, false, "json exception", e, null, 49);
                            }
                        } else {
                            strOptString = null;
                        }
                        String strLJIIIZ = C337620D5h.LJIIIZ(strOptString);
                        if (strLJIIIZ.length() == 0) {
                            BuyNowLog.LIZLLL("selfQuitPage", "close_method is empty");
                            C352810Dlc.LIZLLL(this.LIZ.xV().c, "selfQuitPage", "close_method is empty", input);
                            return C0E67.LIZ(false, false, "close_method is empty", null, null, 57);
                        }
                        C352390Dkw.LIZIZ(this.LIZ.getContext(), strLJIIIZ, this.LIZ);
                        BuyNowLog.LIZLLL("selfQuitPage", "selfQuitPage finishes");
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
            }
            YaTaInstance yaTaInstance6 = this.LJFF;
            if (yaTaInstance6 != null) {
                final C352740DlV c352740DlV = this.LIZIZ.r;
                yaTaInstance6.LJJ("selfOpenDialog", new C0E64(c352740DlV) { // from class: X.0Dmi
                    public final C352740DlV LIZ;

                    {
                        this.LIZ = c352740DlV;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        C352740DlV c352740DlV2 = this.LIZ;
                        if (c352740DlV2 != null) {
                            c352740DlV2.LIZ.setVisibility(0);
                        }
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
            }
            YaTaInstance yaTaInstance7 = this.LJFF;
            if (yaTaInstance7 != null) {
                final C352740DlV c352740DlV2 = this.LIZIZ.r;
                yaTaInstance7.LJJ("selfCloseDialog", new C0E64(c352740DlV2) { // from class: X.0Dmg
                    public final C352740DlV LIZ;

                    {
                        this.LIZ = c352740DlV2;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        C352740DlV c352740DlV3 = this.LIZ;
                        if (c352740DlV3 != null) {
                            c352740DlV3.LIZ.setVisibility(8);
                        }
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
            }
            YaTaInstance yaTaInstance8 = this.LJFF;
            if (yaTaInstance8 != null) {
                final YaTaInstance yaTaInstance9 = this.LJFF;
                final BuyNowViewModel buyNowViewModel3 = this.LJ;
                yaTaInstance8.LJJ("selfRegexCheck", new C0E64(yaTaInstance9, buyNowViewModel3) { // from class: X.0DnB
                    public final YaTaInstance LIZ;
                    public final BuyNowViewModel LIZIZ;

                    /* JADX WARN: Removed duplicated region for block: B:48:0x0118  */
                    @Override // X.C0E64
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final X.C0E66 LIZJ(X.C0E62 r22) {
                        /*
                            Method dump skipped, instructions count: 315
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C353780DnB.LIZJ(X.0E62):X.0E66");
                    }

                    {
                        Intrinsics.checkNotNullParameter(yaTaInstance9, "yataInstance");
                        Intrinsics.checkNotNullParameter(buyNowViewModel3, "viewModel");
                        this.LIZ = yaTaInstance9;
                        this.LIZIZ = buyNowViewModel3;
                    }
                });
            }
            YaTaInstance yaTaInstance10 = this.LJFF;
            if (yaTaInstance10 != null) {
                final YaTaInstance yaTaInstance11 = this.LJFF;
                final BuyNowViewModel buyNowViewModel4 = this.LJ;
                yaTaInstance10.LJJ("selfMultiRegexCheck", new C0E64(yaTaInstance11, buyNowViewModel4) { // from class: X.0Dn6
                    public final YaTaInstance LIZ;
                    public final BuyNowViewModel LIZIZ;

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        Object objLJJIFFI = input.LJJIFFI("filter_key", Reflection.getOrCreateKotlinClass(String.class));
                        if (!(objLJJIFFI instanceof String)) {
                            objLJJIFFI = null;
                        }
                        String str = (String) objLJJIFFI;
                        if (str != null && str.length() != 0) {
                            com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck regexCheck = com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck.LIZ;
                            YaTaInstance yaTaInstance12 = this.LIZ;
                            BuyNowViewModel buyNowViewModel5 = this.LIZIZ;
                            regexCheck.getClass();
                            return com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck.LIZ(yaTaInstance12, buyNowViewModel5, input, str);
                        }
                        C352810Dlc.LIZLLL(this.LIZIZ.c, "selfMultiRegexCheck", "filter key is null or empty", input);
                        return C0E67.LIZ(false, false, "filter key is null or empty", null, null, 57);
                    }

                    {
                        Intrinsics.checkNotNullParameter(yaTaInstance11, "yataInstance");
                        Intrinsics.checkNotNullParameter(buyNowViewModel4, "viewModel");
                        this.LIZ = yaTaInstance11;
                        this.LIZIZ = buyNowViewModel4;
                    }
                });
            }
            YaTaInstance yaTaInstance12 = this.LJFF;
            if (yaTaInstance12 != null) {
                yaTaInstance12.LJJ("selfTTPay", new com.bytedance.android.shopping.buynow.eventcenter.handle.SelfTTPayFunction(this.LIZ, this.LJ));
            }
            YaTaInstance yaTaInstance13 = this.LJFF;
            if (yaTaInstance13 != null) {
                final YaTaInstance yaTaInstance14 = this.LJFF;
                final BuyNowViewModel buyNowViewModel5 = this.LJ;
                yaTaInstance13.LJJ("selfReadFieldAndTrigger", new C0E64(yaTaInstance14, buyNowViewModel5) { // from class: X.0DnD
                    public final YaTaInstance LIZ;
                    public final BuyNowViewModel LIZIZ;

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Map<String, Object> mapLJIILLIIL;
                        List listSplit$default;
                        String key;
                        String string;
                        Intrinsics.checkNotNullParameter(input, "input");
                        BuyNowLog.LIZLLL("selfReadFieldAndTrigger", "selfReadFieldAndTrigger start");
                        Object objLJJIFFI = input.LJJIFFI("field_path", Reflection.getOrCreateKotlinClass(String.class));
                        if (!(objLJJIFFI instanceof String)) {
                            objLJJIFFI = null;
                        }
                        String str = (String) objLJJIFFI;
                        input.LJJII();
                        if (str == null || str.length() == 0) {
                            BuyNowLog.LIZLLL("selfReadFieldAndTrigger", "field_path is empty");
                            C352810Dlc.LIZLLL(this.LIZIZ.c, "selfReadFieldAndTrigger", "field_path is empty", input);
                        }
                        C0E6Y c0e6yLJIJI = input.LJIJI();
                        if (c0e6yLJIJI != null) {
                            mapLJIILLIIL = c0e6yLJIJI.LJIILLIIL();
                        } else {
                            mapLJIILLIIL = null;
                        }
                        if (str != null) {
                            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                        } else {
                            listSplit$default = null;
                        }
                        Object objLIZ = C02TS.LIZ(0, listSplit$default, mapLJIILLIIL);
                        if (objLIZ == null) {
                            BuyNowLog.LIZLLL("selfReadFieldAndTrigger", "trigger is empty");
                            C352810Dlc.LIZLLL(this.LIZIZ.c, "selfReadFieldAndTrigger", O.C("target ", str, " is empty"), input);
                        }
                        BuyNowLog.LIZLLL("selfReadFieldAndTrigger", "about to execute yata event");
                        AbsYataEventCenter absYataEventCenterLJIIJJI = this.LIZ.LJIIJJI();
                        C0E63 c0e63 = C0E62.LIZIZ;
                        YaTaInstance yaTaInstance15 = this.LIZ;
                        C0E6Y c0e6yLJIJI2 = input.LJIJI();
                        if (c0e6yLJIJI2 != null) {
                            key = c0e6yLJIJI2.getKey();
                        } else {
                            key = null;
                        }
                        if (objLIZ != null) {
                            string = objLIZ.toString();
                        } else {
                            string = null;
                        }
                        absYataEventCenterLJIIJJI.LJII(c0e63.LIZ(yaTaInstance15, null, key, string, null, "selfReadFieldAndTrigger"));
                        BuyNowLog.LIZLLL("selfReadFieldAndTrigger", "selfReadFieldAndTrigger finishes");
                        return C0E67.LIZJ(false, null, null, 7);
                    }

                    {
                        Intrinsics.checkNotNullParameter(yaTaInstance14, "yataInstance");
                        Intrinsics.checkNotNullParameter(buyNowViewModel5, "viewModel");
                        this.LIZ = yaTaInstance14;
                        this.LIZIZ = buyNowViewModel5;
                    }
                });
            }
        }
        YaTaInstance yaTaInstance15 = this.LJFF;
        if (yaTaInstance15 != null) {
            yaTaInstance15.LJJ("selfScrollToBottom", new SelfScrollToBottomFunction(this.LJ, this.LJIIIIZZ, this.LIZJ));
        }
        YaTaInstance yaTaInstance16 = this.LJFF;
        if (yaTaInstance16 != null) {
            final BuyNowViewModel buyNowViewModel6 = this.LJ;
            yaTaInstance16.LJJ("selfScrollItemToCenter", new C0E64(buyNowViewModel6) { // from class: X.0DnF
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel6, "viewModel");
                    this.LIZ = buyNowViewModel6;
                }

                public final HorizontalScrollView LIZLLL(View view) {
                    View view2;
                    Object parent = view.getParent();
                    if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                        return null;
                    }
                    if (view2 instanceof HorizontalScrollView) {
                        return (HorizontalScrollView) view2;
                    }
                    return LIZLLL(view2);
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    View viewLJIJJLI = input.LJIJJLI();
                    Object objLJJIFFI = input.LJJIFFI("orientation", Reflection.getOrCreateKotlinClass(String.class));
                    if (!(objLJJIFFI instanceof String)) {
                        objLJJIFFI = null;
                    }
                    if (viewLJIJJLI == null) {
                        C352810Dlc.LIZLLL(this.LIZ.c, "selfScrollItemToCenter", "touch view is null", input);
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                    HorizontalScrollView horizontalScrollViewLIZLLL = LIZLLL(viewLJIJJLI);
                    if (horizontalScrollViewLIZLLL == null) {
                        C352810Dlc.LIZLLL(this.LIZ.c, "selfScrollItemToCenter", "parent scrollview is null", input);
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                    if (Intrinsics.areEqual(objLJJIFFI, "horizontal")) {
                        C353950DnS.LIZJ(viewLJIJJLI, horizontalScrollViewLIZLLL);
                    } else {
                        C352810Dlc.LIZLLL(this.LIZ.c, "selfScrollItemToCenter", "orientation is not support", input);
                    }
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
        }
        YaTaInstance yaTaInstance17 = this.LJFF;
        if (yaTaInstance17 != null) {
            yaTaInstance17.LJJ("selfSubmit", new SelfSubmitFunction(this.LIZ, this.LJFF, this.LJI.LIZJ, this.LIZIZ, this.LJ, this.LJII));
        }
        YaTaInstance yaTaInstance18 = this.LJFF;
        if (yaTaInstance18 != null) {
            yaTaInstance18.LJJ("selfPayAndCheck", new C353760Dn9(this.LJ, this.LIZ, this.LJI, this.LJII));
        }
        YaTaInstance yaTaInstance19 = this.LJFF;
        if (yaTaInstance19 != null) {
            yaTaInstance19.LJJ("selfJSBridge", new SelfJsBridgeFunction(this.LIZ, this.LJ));
        }
        YaTaInstance yaTaInstance20 = this.LJFF;
        if (yaTaInstance20 != null) {
            final YaTaInstance yaTaInstance21 = this.LJFF;
            final BuyNowViewModel buyNowViewModel7 = this.LJ;
            yaTaInstance20.LJJ("selfValidate", new C0E64(yaTaInstance21, buyNowViewModel7) { // from class: X.0DnE
                public final YaTaInstance LIZ;
                public final BuyNowViewModel LIZIZ;
                public int LIZJ;

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    BuyNowLog.LIZLLL("selfValidate", "Validate run");
                    if (!this.LIZIZ.s && ECSettingKeys.getIEC_BUYNOW_ORDER_SUBMIT_REPEAT()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Validate repeat times ");
                        sb.append(this.LIZJ);
                        BuyNowLog.LIZLLL("selfValidate", StringBuilderCache.release(sb));
                        C353740Dn7 c353740Dn7 = this.LIZIZ.c;
                        int i = this.LIZJ;
                        c353740Dn7.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("repeat_submit_");
                        sb2.append(i);
                        c353740Dn7.LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsKt.mapOf(TuplesKt.to("type", "repeat_submit"), TuplesKt.to("desc", StringBuilderCache.release(sb2))));
                        return C0E67.LIZ(false, true, null, null, null, 57);
                    }
                    this.LIZJ++;
                    BuyNowViewModel buyNowViewModel8 = this.LIZIZ;
                    buyNowViewModel8.s = false;
                    C353740Dn7 c353740Dn72 = buyNowViewModel8.c;
                    c353740Dn72.getClass();
                    c353740Dn72.LIZ("order_submit_yata", MapsKt__MapsKt.emptyMap());
                    com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck regexCheck = com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck.LIZ;
                    YaTaInstance yaTaInstance22 = this.LIZ;
                    BuyNowViewModel buyNowViewModel9 = this.LIZIZ;
                    regexCheck.getClass();
                    C0E66 c0e66LIZ = com.bytedance.android.shopping.buynow.eventcenter.common.RegexCheck.LIZ(yaTaInstance22, buyNowViewModel9, input, "__validate_conf__");
                    if (c0e66LIZ.LIZ == EventState.FAILED) {
                        this.LIZIZ.s = true;
                    }
                    return c0e66LIZ;
                }

                {
                    Intrinsics.checkNotNullParameter(yaTaInstance21, "yataInstance");
                    Intrinsics.checkNotNullParameter(buyNowViewModel7, "viewModel");
                    this.LIZ = yaTaInstance21;
                    this.LIZIZ = buyNowViewModel7;
                }
            });
        }
        YaTaInstance yaTaInstance22 = this.LJFF;
        if (yaTaInstance22 != null) {
            final C350500Dht c350500Dht = this.LJII;
            yaTaInstance22.LJJ("selfSubmitBtnClick", new C0E64(c350500Dht) { // from class: X.0DnG
                public final C350500Dht LIZ;

                {
                    this.LIZ = c350500Dht;
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    C353770DnA c353770DnA;
                    C353770DnA c353770DnA2;
                    Intrinsics.checkNotNullParameter(input, "input");
                    BuyNowLog.LIZLLL("selfSubmitBtnClick", "selfSubmitBtnClick starts");
                    C350500Dht c350500Dht2 = this.LIZ;
                    if (c350500Dht2 != null && (c353770DnA2 = c350500Dht2.LIZIZ) != null) {
                        c353770DnA2.LIZ(BuyNowOrderNode.INITIAL, System.currentTimeMillis());
                    }
                    C350500Dht c350500Dht3 = this.LIZ;
                    if (c350500Dht3 != null && (c353770DnA = c350500Dht3.LIZIZ) != null) {
                        c353770DnA.LIZ(BuyNowOrderNode.ORDER_SUBMIT, System.currentTimeMillis());
                    }
                    BuyNowLog.LIZLLL("selfSubmitBtnClick", "selfSubmitBtnClick finishes");
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
        }
        YaTaInstance yaTaInstance23 = this.LJFF;
        if (yaTaInstance23 != null) {
            final BuyNowViewModel buyNowViewModel8 = this.LJ;
            yaTaInstance23.LJJ("selfTracker", new C0E64(buyNowViewModel8) { // from class: X.0DmZ
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel8, "viewModel");
                    this.LIZ = buyNowViewModel8;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
                /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
                /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00ef  */
                @Override // X.C0E64
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final X.C0E66 LIZJ(X.C0E62 r11) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 250
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C353400DmZ.LIZJ(X.0E62):X.0E66");
                }
            });
        }
        YaTaInstance yaTaInstance24 = this.LJFF;
        if (yaTaInstance24 != null) {
            final YaTaInstance yaTaInstance25 = this.LJFF;
            final BuyNowViewModel buyNowViewModel9 = this.LJ;
            yaTaInstance24.LJJ("selfToggleSubmit", new C0E64(yaTaInstance25, buyNowViewModel9) { // from class: X.0Dmc
                public final BuyNowViewModel LIZ;

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Object obj;
                    boolean zBooleanValue;
                    Boolean bool;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Map<String, Object> mapLJJII = input.LJJII();
                    if (mapLJJII != null) {
                        obj = mapLJJII.get("flag");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    BuyNowViewModel buyNowViewModel10 = this.LIZ;
                    buyNowViewModel10.s = zBooleanValue;
                    C353740Dn7 c353740Dn7 = buyNowViewModel10.c;
                    c353740Dn7.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("selfToggleSubmit_");
                    sb.append(zBooleanValue);
                    c353740Dn7.LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", StringBuilderCache.release(sb))));
                    return C0E67.LIZJ(false, null, null, 7);
                }

                {
                    Intrinsics.checkNotNullParameter(yaTaInstance25, "yataInstance");
                    Intrinsics.checkNotNullParameter(buyNowViewModel9, "viewModel");
                    this.LIZ = buyNowViewModel9;
                }
            });
        }
        YaTaInstance yaTaInstance26 = this.LJFF;
        if (yaTaInstance26 != null) {
            final Activity activity2 = this.LIZ;
            yaTaInstance26.LJJ("selfDouyinVerify", new AbsASyncHandleFunction(activity2) { // from class: X.0Dr8
                public final Context LIZ;

                {
                    Intrinsics.checkNotNullParameter(activity2, "context");
                    this.LIZ = activity2;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(final C0E62 input, final Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Lazy lazy = BuyNowLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("selfDouyinVerify starts input: ");
                    sb.append(input.LJJII());
                    BuyNowLog.LIZ("selfDouyinVerify", StringBuilderCache.release(sb));
                    Object objLJJIFFI = input.LJJIFFI("sdk_params", Reflection.getOrCreateKotlinClass(Map.class));
                    if (!(objLJJIFFI instanceof Map)) {
                        objLJJIFFI = null;
                    }
                    Map<String, ? extends Object> mapEmptyMap = (Map) objLJJIFFI;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    IECCertService certService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCertService();
                    if (certService != null) {
                        certService.startCertFlow(this.LIZ, mapEmptyMap, new ICertResultCallback() { // from class: X.0DrB
                            @Override // com.bytedance.android.shopping.api.host.ICertResultCallback
                            public final void onCertResult(CertResult certResult) {
                                CertStatus status;
                                CertStatus status2;
                                Lazy lazy2 = BuyNowLog.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("selfDouyinVerify callback: ");
                                sb2.append(certResult);
                                BuyNowLog.LIZ("selfDouyinVerify", StringBuilderCache.release(sb2));
                                if (certResult != null) {
                                    status = certResult.getStatus();
                                } else {
                                    status = null;
                                }
                                if (status != null) {
                                    CertStatus status3 = certResult.getStatus();
                                    if (status3 == null || status3.getCertStatus() != 0) {
                                        input.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 3)), "selfDouyinVerify");
                                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                                        return;
                                    }
                                } else {
                                    if (certResult != null) {
                                    }
                                    input.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 0)), "selfDouyinVerify");
                                    chainNextCallback.invoke(C0E67.LIZ(false, true, "实名认证失败，其他场景", null, null, 57));
                                }
                                CertStatus status4 = certResult.getStatus();
                                if (status4 != null && Integer.valueOf(status4.getManualStatus()) != null && (certResult == null || (status2 = certResult.getStatus()) == null || status2.getManualStatus() != 0)) {
                                    input.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 1)), "selfDouyinVerify");
                                    chainNextCallback.invoke(C0E67.LIZ(false, true, "实名认证失败，为审核状态", null, null, 57));
                                    return;
                                }
                                input.LIZJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("verify_status", 0)), "selfDouyinVerify");
                                chainNextCallback.invoke(C0E67.LIZ(false, true, "实名认证失败，其他场景", null, null, 57));
                            }
                        });
                    }
                }
            });
        }
        YaTaInstance yaTaInstance27 = this.LJFF;
        if (yaTaInstance27 != null) {
            final Activity activity3 = this.LIZ;
            yaTaInstance27.LJJ("selfFaceAuth", new AbsASyncHandleFunction(activity3) { // from class: X.0Dr7
                public final Context LIZ;

                {
                    Intrinsics.checkNotNullParameter(activity3, "context");
                    this.LIZ = activity3;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, final Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Lazy lazy = BuyNowLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("selfFaceAuth starts input: ");
                    sb.append(input.LJJII());
                    BuyNowLog.LIZ("selfFaceAuth", StringBuilderCache.release(sb));
                    Object objLJJIFFI = input.LJJIFFI("sdk_params", Reflection.getOrCreateKotlinClass(Map.class));
                    if (!(objLJJIFFI instanceof Map)) {
                        objLJJIFFI = null;
                    }
                    Map<String, ? extends Object> mapEmptyMap = (Map) objLJJIFFI;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    IECCertService certService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCertService();
                    if (certService != null) {
                        certService.startFaceAuth(this.LIZ, mapEmptyMap, new ICertResultCallback() { // from class: X.0DrC
                            @Override // com.bytedance.android.shopping.api.host.ICertResultCallback
                            public final void onCertResult(CertResult certResult) {
                                Lazy lazy2 = BuyNowLog.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("selfFaceAuth callback: ");
                                sb2.append(certResult);
                                BuyNowLog.LIZ("selfFaceAuth", StringBuilderCache.release(sb2));
                                if (certResult != null && certResult.getErrorCode() == 0) {
                                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                                } else {
                                    chainNextCallback.invoke(C0E67.LIZ(false, true, "人脸识别失败", null, null, 57));
                                }
                            }
                        });
                    }
                }
            });
        }
        YaTaInstance yaTaInstance28 = this.LJFF;
        if (yaTaInstance28 != null) {
            final BuyNowViewModel buyNowViewModel10 = this.LJ;
            yaTaInstance28.LJJ("selfPublishEvent", new AbsASyncHandleFunction(buyNowViewModel10) { // from class: X.0DkZ
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel10, "viewModel");
                    this.LIZ = buyNowViewModel10;
                }

                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0061 -> B:24:0x007c). Please report as a decompilation issue!!! */
                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    JSONObject jSONObject;
                    Object obj;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Object objLJJIFFI = input.LJJIFFI("event_name", Reflection.getOrCreateKotlinClass(String.class));
                    if (!(objLJJIFFI instanceof String)) {
                        objLJJIFFI = null;
                    }
                    String str = (String) objLJJIFFI;
                    if (str == null) {
                        str = "";
                    }
                    if (str.length() == 0) {
                        chainNextCallback.invoke(C0E67.LIZ(false, false, "event_name is null", null, null, 57));
                        return;
                    }
                    Map<String, Object> mapLJJII = input.LJJII();
                    if (mapLJJII != null && (obj = mapLJJII.get("params")) != null) {
                        try {
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.sel30", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                            BuyNowLog.LIZLLL("selfPublishEvent", "error transforming fields to json");
                            C352810Dlc.LIZLLL(this.LIZ.c, "selfPublishEvent", "error when transform yata fields to JSON", input);
                        }
                        if (obj instanceof String) {
                            jSONObject = new JSONObject((String) obj);
                        } else {
                            jSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), obj);
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    ECLiveHybridUtil.enqueueEvent(str, jSONObject);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
        }
        YaTaInstance yaTaInstance29 = this.LJFF;
        if (yaTaInstance29 != null) {
            final Activity activity4 = this.LIZ;
            final BuyNowViewModel buyNowViewModel11 = this.LJ;
            final BuyNowFragment buyNowFragment3 = this.LIZIZ;
            yaTaInstance29.LJJ("selfOpenSchema", new C0E64(activity4, buyNowViewModel11, buyNowFragment3) { // from class: X.0Dlk
                public final Context LIZ;
                public final BuyNowViewModel LIZIZ;
                public final BuyNowFragment LIZJ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) throws JSONException {
                    String strLJIJJ;
                    JSONObject jSONObjectAnyToJSONObject;
                    Map map;
                    Object obj;
                    String strOptString;
                    Object objOpt;
                    Collection<String> collectionEmptyList;
                    Object objOpt2;
                    JSONObject jSONObject;
                    float fFloatValue;
                    String orNull;
                    String strOptString2;
                    Map<String, Object> mapLJIILLIIL;
                    List listSplit$default;
                    String string;
                    JSONArray jSONArray;
                    Intrinsics.checkNotNullParameter(input, "input");
                    BuyNowLog.LIZLLL("selfOpenSchema", "selfOpenSchema starts");
                    C0E6Y c0e6yLJIJI = input.LJIJI();
                    if (c0e6yLJIJI != null) {
                        strLJIJJ = c0e6yLJIJI.LJIJJ();
                    } else {
                        strLJIJJ = null;
                    }
                    C352760DlX.LIZ = strLJIJJ;
                    Object objLJJII = input.LJJII();
                    if (objLJJII != null) {
                        try {
                            if (objLJJII instanceof String) {
                                jSONObjectAnyToJSONObject = new JSONObject((String) objLJJII);
                            } else {
                                jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), objLJJII);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.SelfOpenSchemaFunction", "oexesy", "java/lang/Exception", ProfileManager.VERSION);
                            BuyNowLog.LIZLLL("selfOpenSchema", "error transforming fields to json");
                            C352810Dlc.LIZLLL(this.LIZIZ.c, "selfOpenSchema", "error when transform yata fields to JSON", input);
                        }
                    } else {
                        jSONObjectAnyToJSONObject = null;
                    }
                    Object objLJIILJJIL = input.LJIILJJIL();
                    if (objLJIILJJIL instanceof Map) {
                        map = (Map) objLJIILJJIL;
                    } else {
                        map = null;
                    }
                    if ((jSONObjectAnyToJSONObject == null || jSONObjectAnyToJSONObject.length() == 0) && (map == null || map.isEmpty())) {
                        BuyNowLog.LIZLLL("selfOpenSchema", "yata fields and data are both nullOrEmpty");
                        C352810Dlc.LIZLLL(this.LIZIZ.c, "selfOpenSchema", "yata fields and data are both nullOrEmpty", input);
                    }
                    if (map != null) {
                        obj = map.get("schema");
                    } else {
                        obj = null;
                    }
                    if ((!(obj instanceof String) || (strOptString = (String) obj) == null) && (jSONObjectAnyToJSONObject == null || (strOptString = jSONObjectAnyToJSONObject.optString("schema")) == null)) {
                        strOptString = "";
                    }
                    if (jSONObjectAnyToJSONObject != null) {
                        objOpt = jSONObjectAnyToJSONObject.opt("append_keys");
                    } else {
                        objOpt = null;
                    }
                    if ((objOpt instanceof JSONArray) && (jSONArray = (JSONArray) objOpt) != null) {
                        collectionEmptyList = StringExtensionsKt.LIZJ(jSONArray);
                    } else {
                        collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (jSONObjectAnyToJSONObject != null) {
                        objOpt2 = jSONObjectAnyToJSONObject.opt("mega_object");
                    } else {
                        objOpt2 = null;
                    }
                    if (!(objOpt2 instanceof JSONObject) || (jSONObject = (JSONObject) objOpt2) == null) {
                        jSONObject = new JSONObject();
                    }
                    if (strOptString.length() == 0) {
                        BuyNowLog.LIZLLL("selfOpenSchema", "schema is empty");
                        C352810Dlc.LIZLLL(this.LIZIZ.c, "selfOpenSchema", "schema is empty", input);
                    }
                    if (!collectionEmptyList.isEmpty()) {
                        for (String str : collectionEmptyList) {
                            C0E6Y c0e6yLJIJI2 = input.LJIJI();
                            if (c0e6yLJIJI2 != null) {
                                mapLJIILLIIL = c0e6yLJIJI2.LJIILLIIL();
                            } else {
                                mapLJIILLIIL = null;
                            }
                            if (str != null) {
                                listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
                            } else {
                                listSplit$default = null;
                            }
                            Object objLIZ = C02TS.LIZ(0, listSplit$default, mapLJIILLIIL);
                            if (objLIZ != null) {
                                string = objLIZ.toString();
                            } else {
                                string = null;
                            }
                            strOptString = C5804027z.LIZ(strOptString, str, string);
                        }
                    }
                    if (jSONObject.keys().hasNext()) {
                        String string2 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        ECMegaUrlDataUtils.INSTANCE.setMegaObjectById(string2, jSONObject);
                        strOptString = C5804027z.LIZ(strOptString, "mega_object_id", string2);
                    }
                    if (jSONObjectAnyToJSONObject != null && (strOptString2 = jSONObjectAnyToJSONObject.optString("btm")) != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((Fragment) this.LIZJ);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        strOptString = C5804027z.LIZ(strOptString, "source_btm_token", btmSDK.createJumpSourceBtmToken(strOptString2, pageFinderVia, BcmParams.Companion.fromJSON(jSONObjectAnyToJSONObject.optString("bcm"))));
                    }
                    Float f = this.LIZIZ.a.LJFF;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    BuyNowLog.LIZLLL("selfOpenSchema", "ECLiveHybridUtil opening schema");
                    Context context = this.LIZ;
                    Lazy lazy = SkuBuyNowPanelHeightHelper.LIZ;
                    ECLiveHybridUtil.LIZLLL(context, SkuBuyNowPanelHeightHelper.LIZLLL(Integer.valueOf((int) (fFloatValue * 100.0f)), strOptString), null, false, true);
                    C353740Dn7 c353740Dn7 = this.LIZIZ.c;
                    c353740Dn7.getClass();
                    List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strOptString, new String[]{"&url="}, false, 0, 6, (Object) null);
                    if (listSplit$default2 != null) {
                        orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, 1);
                    } else {
                        orNull = null;
                    }
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("type", "selfOpenSchema_run");
                    if (orNull != null) {
                        strOptString = orNull;
                    }
                    pairArr[1] = TuplesKt.to("desc", strOptString);
                    c353740Dn7.LIZ("ies_ecommerce_fe_custom_log", MapsKt__MapsKt.mapOf(pairArr));
                    BuyNowLog.LIZLLL("selfOpenSchema", "selfOpenSchema finishes");
                    return C0E67.LIZJ(false, null, null, 7);
                }

                {
                    Intrinsics.checkNotNullParameter(activity4, "context");
                    Intrinsics.checkNotNullParameter(buyNowViewModel11, "buyNowViewModel");
                    Intrinsics.checkNotNullParameter(buyNowFragment3, "fragment");
                    this.LIZ = activity4;
                    this.LIZIZ = buyNowViewModel11;
                    this.LIZJ = buyNowFragment3;
                }
            });
        }
        YaTaInstance yaTaInstance30 = this.LJFF;
        if (yaTaInstance30 != null) {
            final BuyNowViewModel buyNowViewModel12 = this.LJ;
            yaTaInstance30.LJJ("selfSaveRenderNode", new C0E64(buyNowViewModel12) { // from class: X.0Dlm
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel12, "buyNowViewModel");
                    this.LIZ = buyNowViewModel12;
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    JSONObject jSONObjectAnyToJSONObject;
                    String strOptString;
                    Intrinsics.checkNotNullParameter(input, "input");
                    BuyNowLog.LIZLLL("selfSaveRenderNode", "selfSaveRenderNode starts");
                    Object objLJJII = input.LJJII();
                    if (objLJJII != null) {
                        try {
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.sel24", "oexesy", "java/lang/Exception", ProfileManager.VERSION);
                            BuyNowLog.LIZLLL("selfSaveRenderNode", "error transforming fields to json");
                            C352810Dlc.LIZLLL(this.LIZ.c, "selfSaveRenderNode", "error when transform yata fields to JSON", input);
                        }
                        if (objLJJII instanceof String) {
                            jSONObjectAnyToJSONObject = new JSONObject((String) objLJJII);
                        } else {
                            jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), objLJJII);
                            if (jSONObjectAnyToJSONObject != null) {
                            }
                            strOptString = null;
                        }
                        strOptString = jSONObjectAnyToJSONObject.optString("render_node_key");
                    } else {
                        strOptString = null;
                    }
                    C352760DlX.LIZ = strOptString;
                    BuyNowLog.LIZLLL("selfSaveRenderNode", "selfSaveRenderNode finishes");
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
        }
        if (c353920DnP != null) {
            YaTaInstance yaTaInstance31 = this.LJFF;
            if (yaTaInstance31 != null) {
                yaTaInstance31.LJJ("selfTransformLocation", new C0E64(c353920DnP) { // from class: X.0DnV
                    public final InterfaceC354070Dne LIZ;

                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                        this.LIZ = c353920DnP;
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Object obj;
                        Map<String, ?> map;
                        Object obj2;
                        String str;
                        Map<String, Integer> boundingRect;
                        Intrinsics.checkNotNullParameter(input, "input");
                        C639902Uw.LIZ("selfTransformLocation", "SelfTransformLocation starts");
                        Map<String, Object> eventFields = this.LIZ.LIZJ().getEventFields(input);
                        if (eventFields != null) {
                            obj = eventFields.get("match_vo");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Map) {
                            map = (Map) obj;
                        } else {
                            map = null;
                        }
                        if (eventFields != null) {
                            obj2 = eventFields.get("slice_key");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof String) {
                            str = (String) obj2;
                        } else {
                            str = null;
                        }
                        if (map != null && !map.isEmpty()) {
                            View viewFindSliceView = this.LIZ.uiAbility().findSliceView(map);
                            if (viewFindSliceView != null && str != null) {
                                viewFindSliceView = this.LIZ.LIZIZ().findViewBySliceKey(viewFindSliceView, str);
                            }
                            boundingRect = this.LIZ.uiAbility().getBoundingRect(viewFindSliceView);
                        } else {
                            View triggerView = this.LIZ.LIZJ().getTriggerView(input);
                            if (triggerView != null && str != null) {
                                triggerView = this.LIZ.LIZIZ().findViewBySliceKey(triggerView, str);
                            }
                            boundingRect = this.LIZ.uiAbility().getBoundingRect(triggerView);
                        }
                        if (this.LIZ.LJFF().isFalsyValue(boundingRect)) {
                            C354060Dnd.LIZ(this.LIZ, "selfTransformLocation", "boundingRect is empty", input);
                            return C0E67.LIZ(false, false, "boundingRect is empty", null, null, 57);
                        }
                        C639902Uw.LIZ("selfTransformLocation", "SelfTransformLocation finishes");
                        return C0E67.LIZJ(false, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("boundingRect", boundingRect)), null, 5);
                    }
                });
            }
            YaTaInstance yaTaInstance32 = this.LJFF;
            if (yaTaInstance32 != null) {
                yaTaInstance32.LJJ("selfScrollComponentToPosition", new SelfScrollComponentToPositionFunction(c353920DnP));
            }
            YaTaInstance yaTaInstance33 = this.LJFF;
            if (yaTaInstance33 != null) {
                yaTaInstance33.LJJ("selfCrossTrigger", new SelfCrossTriggerFunction(c353920DnP));
            }
            YaTaInstance yaTaInstance34 = this.LJFF;
            if (yaTaInstance34 != null) {
                yaTaInstance34.LJJ("selfScrollOverKeyboard", new C0E64(c353920DnP) { // from class: X.0Dmk
                    {
                        Intrinsics.checkNotNullParameter(c353920DnP, "abilities");
                    }

                    @Override // X.C0E64
                    public final C0E66 LIZJ(C0E62 input) {
                        Intrinsics.checkNotNullParameter(input, "input");
                        return C0E67.LIZJ(false, null, null, 7);
                    }
                });
            }
        }
        YaTaInstance yaTaInstance35 = this.LJFF;
        if (yaTaInstance35 != null) {
            final C352750DlW c352750DlW = this.LIZIZ.u;
            yaTaInstance35.LJJ("selfOpenMaskLayer", new C0E64(c352750DlW) { // from class: X.0Dmj
                public final C352750DlW LIZ;

                {
                    this.LIZ = c352750DlW;
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    C352750DlW c352750DlW2 = this.LIZ;
                    if (c352750DlW2 != null) {
                        c352750DlW2.LIZ.setVisibility(0);
                    }
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
        }
        YaTaInstance yaTaInstance36 = this.LJFF;
        if (yaTaInstance36 != null) {
            final C352750DlW c352750DlW2 = this.LIZIZ.u;
            yaTaInstance36.LJJ("selfCloseMaskLayer", new C0E64(c352750DlW2) { // from class: X.0Dmh
                public final C352750DlW LIZ;

                {
                    this.LIZ = c352750DlW2;
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    C352750DlW c352750DlW3 = this.LIZ;
                    if (c352750DlW3 != null) {
                        c352750DlW3.LIZ.setVisibility(8);
                    }
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
        }
        YaTaInstance yaTaInstance37 = this.LJFF;
        if (yaTaInstance37 != null) {
            yaTaInstance37.LJJ("selfCalCurSkuIdToUpdate", new SelfCalCurIdFunction(this.LIZIZ, this.LJ));
            final BuyNowViewModel buyNowViewModel13 = this.LJ;
            final BuyNowFragment buyNowFragment4 = this.LIZIZ;
            yaTaInstance37.LJJ("selfChangeBuyNum", new AbsASyncHandleFunction(buyNowFragment4, buyNowViewModel13) { // from class: X.0Dl0
                public final BuyNowViewModel LIZ;
                public final BuyNowFragment LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel13, "buyNowViewModel");
                    Intrinsics.checkNotNullParameter(buyNowFragment4, "fragment");
                    this.LIZ = buyNowViewModel13;
                    this.LIZIZ = buyNowFragment4;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Object obj;
                    Integer num;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Map<String, Object> mapLJJII = input.LJJII();
                    if (mapLJJII != null) {
                        obj = mapLJJII.get("next_count");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof Integer) {
                        num = (Integer) obj;
                    } else {
                        num = null;
                    }
                    Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
                    boolean zLJ = UltimateBuyCacheHelper.LJ(this.LIZ.e, input);
                    Lazy lazy = BuyNowLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isClientCache:");
                    sb.append(zLJ);
                    BuyNowLog.LIZLLL("SelfChangeBuyNumFunction", StringBuilderCache.release(sb));
                    if (zLJ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("nextCount:");
                        sb2.append(num);
                        BuyNowLog.LIZLLL("SelfChangeBuyNumFunction", StringBuilderCache.release(sb2));
                        this.LIZIZ.BV(new C350250DhU(null, num, null, 5));
                        chainNextCallback.invoke(C0E67.LIZ(false, true, "isClientCache so not do next", null, null, 57));
                        return;
                    }
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowFragment buyNowFragment5 = this.LIZIZ;
            yaTaInstance37.LJJ("selfOpenCoupon", new AbsASyncHandleFunction(buyNowFragment5) { // from class: X.0DmN
                public final BuyNowFragment LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment5, "fragment");
                    this.LIZ = buyNowFragment5;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    PageFinder pageFinder = this.LIZ.xV().a.LIZLLL;
                    if (pageFinder == null) {
                        chainNextCallback.invoke(C0E67.LIZ(false, false, "pageFinder is null", null, null, 57));
                        return;
                    }
                    this.LIZ.xV().c.LJ.LIZLLL();
                    SkuCommonAbility skuCommonAbility = this.LIZ.xV().d;
                    FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    skuCommonAbility.LJIJ(fragmentActivityRequireActivity, pageFinder, input, this.LIZ.xV().c.LJ.LIZLLL());
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowFragment buyNowFragment6 = this.LIZIZ;
            yaTaInstance37.LJJ("selfOpenDetail", new AbsASyncHandleFunction(buyNowFragment6) { // from class: X.0DmO
                public final BuyNowFragment LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment6, "fragment");
                    this.LIZ = buyNowFragment6;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    PageFinder pageFinder = this.LIZ.xV().a.LIZLLL;
                    if (pageFinder == null) {
                        chainNextCallback.invoke(C0E67.LIZ(false, false, "pageFinder is null", null, null, 57));
                        return;
                    }
                    SkuCommonAbility skuCommonAbility = this.LIZ.xV().d;
                    FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    skuCommonAbility.LJII(fragmentActivityRequireActivity, pageFinder, input);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowFragment buyNowFragment7 = this.LIZIZ;
            yaTaInstance37.LJJ("selfOpenSkuSchema", new AbsASyncHandleFunction(buyNowFragment7) { // from class: X.0DmM
                public final BuyNowFragment LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment7, "fragment");
                    this.LIZ = buyNowFragment7;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) throws JSONException {
                    float fFloatValue;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    PageFinder pageFinder = this.LIZ.xV().a.LIZLLL;
                    if (pageFinder == null) {
                        chainNextCallback.invoke(C0E67.LIZ(false, false, "pageFinder is null", null, null, 57));
                        return;
                    }
                    SkuCommonAbility skuCommonAbility = this.LIZ.xV().d;
                    FragmentActivity fragmentActivityRequireActivity = this.LIZ.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    Float f = this.LIZ.xV().a.LJFF;
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.73f;
                    }
                    skuCommonAbility.LJIJI(fragmentActivityRequireActivity, input, pageFinder, (int) (fFloatValue * 100.0f));
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            yaTaInstance37.LJJ("selfPreviewImg", new SelfPreviewImageFunction(this.LIZIZ, this.LJFF));
            yaTaInstance37.LJJ("selfToast", new SelfToastFunction(this.LJ));
            final BuyNowViewModel buyNowViewModel14 = this.LJ;
            yaTaInstance37.LJJ("selfAddCurVersion", new AbsASyncHandleFunction(buyNowViewModel14) { // from class: X.0DmX
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel14, "viewModel");
                    this.LIZ = buyNowViewModel14;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    this.LIZ.d.LJIJJLI(input);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowViewModel buyNowViewModel15 = this.LJ;
            yaTaInstance37.LJJ("selfHandleEventWhenAppear", new AbsASyncHandleFunction(buyNowViewModel15) { // from class: X.0Dmd
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel15, "viewModel");
                    this.LIZ = buyNowViewModel15;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    this.LIZ.d.LJIL(input);
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowFragment buyNowFragment8 = this.LIZIZ;
            yaTaInstance37.LJJ("selfUpdateStatusInfo", new AbsASyncHandleFunction(buyNowFragment8) { // from class: X.0DmV
                public final BuyNowFragment LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment8, "fragment");
                    this.LIZ = buyNowFragment8;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Context context = this.LIZ.getContext();
                    if (context == null) {
                        chainNextCallback.invoke(C0E67.LIZ(false, false, "context is null", null, null, 57));
                    } else {
                        this.LIZ.xV().d.LJIIJJI(context, input);
                        chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                    }
                }
            });
            final BuyNowViewModel buyNowViewModel16 = this.LJ;
            yaTaInstance37.LJJ("selfUpdateSkipTriggers", new C0E64(buyNowViewModel16) { // from class: X.0Dmf
                public final BuyNowViewModel LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowViewModel16, "viewModel");
                    this.LIZ = buyNowViewModel16;
                }

                @Override // X.C0E64
                public final C0E66 LIZJ(C0E62 input) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    this.LIZ.d.LJIILIIL(input);
                    return C0E67.LIZJ(false, null, null, 7);
                }
            });
            yaTaInstance37.LJJ("selfUpdateCommonEventParams", new SelfUpdateCommonEventParamsFunction(this.LJ));
            yaTaInstance37.LJJ("selfSaveSpecShowMode", new SelfSaveSpecShowModeFunction(this.LIZIZ));
            final BuyNowFragment buyNowFragment9 = this.LIZIZ;
            yaTaInstance37.LJJ("selfScrollToView", new AbsASyncHandleFunction(buyNowFragment9) { // from class: X.0DmT
                public final BuyNowFragment LIZ;

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment9, "fragment");
                    this.LIZ = buyNowFragment9;
                }

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    RecyclerView recyclerView;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    View view = this.LIZ.getView();
                    if (view != null) {
                        recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a0c);
                    } else {
                        recyclerView = null;
                    }
                    BuyNowFragment buyNowFragment10 = this.LIZ;
                    SlcRenderContext slcRenderContext = buyNowFragment10.q;
                    if (recyclerView != null && slcRenderContext != null) {
                        buyNowFragment10.xV().d.LJIIJ(input, recyclerView, slcRenderContext);
                    }
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            yaTaInstance37.LJJ("selfDoNothing", new AbsASyncHandleFunction() { // from class: X.0Dme
                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    BuyNowLog.LIZLLL("selfDoNothing", "selfDoNothing");
                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                }
            });
            final BuyNowFragment buyNowFragment10 = this.LIZIZ;
            final YaTaInstance yaTaInstance38 = this.LJFF;
            final LinearLayout linearLayout = this.LIZLLL;
            yaTaInstance37.LJJ("selfExposePayCashierBar", new AbsASyncHandleFunction(buyNowFragment10, yaTaInstance38, linearLayout) { // from class: X.0DnC
                public final BuyNowFragment LIZ;
                public final YaTaInstance LIZIZ;
                public final LinearLayout LIZJ;

                @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
                public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
                    Map linkedHashMap;
                    String key;
                    Map<String, ? extends Object> linkedHashMap2;
                    KeyEvent.Callback callbackFindViewBySliceKey;
                    Integer numValueOf;
                    ISlcTextView iSlcTextView;
                    Map map;
                    Intrinsics.checkNotNullParameter(input, "input");
                    Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
                    Map<String, Object> mapLJJII = input.LJJII();
                    if (mapLJJII == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLJJII)) == null) {
                        linkedHashMap = new LinkedHashMap();
                    }
                    String strValueOf = String.valueOf(linkedHashMap.get("slice_key"));
                    List<C0E6Y> listLJIILLIIL = this.LIZIZ.LJIILLIIL("footer");
                    if (listLJIILLIIL != null) {
                        Iterator<C0E6Y> it = listLJIILLIIL.iterator();
                        int i = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            InterfaceC363410E6m nodeInfo = it.next().getNodeInfo();
                            if (nodeInfo != null && (key = nodeInfo.getKey()) != null && StringsKt__StringsKt.contains$default((CharSequence) key, (CharSequence) strValueOf, false, 2, (Object) null)) {
                                if (i >= 0) {
                                    String eventName = String.valueOf(linkedHashMap.get("event_name"));
                                    Object obj = linkedHashMap.get("params");
                                    if (!(obj instanceof Map) || (map = (Map) obj) == null || (linkedHashMap2 = MapsKt__MapsKt.toMutableMap(map)) == null) {
                                        linkedHashMap2 = new LinkedHashMap<>();
                                    }
                                    View view = (View) CollectionsKt___CollectionsKt.getOrNull(ViewKt.getChildren(this.LIZJ), i);
                                    if (view == null) {
                                        chainNextCallback.invoke(C0E67.LIZ(false, false, "targetView is null", null, null, 57));
                                        return;
                                    }
                                    SlcRenderContext slcRenderContext = this.LIZ.q;
                                    if (slcRenderContext != null) {
                                        callbackFindViewBySliceKey = slcRenderContext.findViewBySliceKey(view, strValueOf);
                                    } else {
                                        callbackFindViewBySliceKey = null;
                                    }
                                    if ((callbackFindViewBySliceKey instanceof ISlcTextView) && (iSlcTextView = (ISlcTextView) callbackFindViewBySliceKey) != null) {
                                        numValueOf = Integer.valueOf(iSlcTextView.getSlcLineCount());
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (C337620D5h.LJI(numValueOf) > 1) {
                                        linkedHashMap2.put("is_new_line", 1);
                                    }
                                    C353740Dn7 c353740Dn7 = this.LIZ.xV().c;
                                    c353740Dn7.getClass();
                                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                                    c353740Dn7.LIZ(eventName, linkedHashMap2);
                                    chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                                    return;
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                    chainNextCallback.invoke(C0E67.LIZ(false, false, "targetIndex<0", null, null, 57));
                }

                {
                    Intrinsics.checkNotNullParameter(buyNowFragment10, "buyNowFragment");
                    Intrinsics.checkNotNullParameter(yaTaInstance38, "yataInstance");
                    Intrinsics.checkNotNullParameter(linearLayout, "footerContainer");
                    this.LIZ = buyNowFragment10;
                    this.LIZIZ = yaTaInstance38;
                    this.LIZJ = linearLayout;
                }
            });
        }
        this.LJ.d.LJIILJJIL(this.LIZIZ, new InterfaceC350000Dh5() { // from class: X.0Djk
            @Override // X.InterfaceC350000Dh5
            public void onChartEvent() {
                this.LIZ.LJ.d.LJJ(SkuHandleEventOpportunity.CLOTHES_SIZE_ASSISTANT, null);
            }

            @Override // X.InterfaceC350000Dh5
            public void onCarModelEvent(CarModelSelectInfo carModelSelectInfo) {
                C351640Djj.onCarModelEvent(this, carModelSelectInfo);
            }

            @Override // X.InterfaceC350000Dh5
            public void onIMClosedEvent(String str) {
                C351640Djj.onIMClosedEvent(this, str);
            }

            @Override // X.InterfaceC350000Dh5
            public void onPoiInfoEvent(ProductSelectPoiInfo productSelectPoiInfo) {
                C351640Djj.onPoiInfoEvent(this, productSelectPoiInfo);
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZ(C352930Dlo nextPageEventData) {
                Intrinsics.checkNotNullParameter(nextPageEventData, "nextPageEventData");
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZIZ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.InterfaceC350000Dh5
            public final void LIZJ(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveTopFragmentStatusChanged(UltimateBuyUpdateFromLiveNoticeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event.getSessionId(), this.LJ.a.LIZIZ)) {
            this.LJ.d.LJJ(SkuHandleEventOpportunity.RECEIVE_LIVE_ROOM_NOTICE, null);
        }
    }

    public C353390DmY(FragmentActivity activity, BuyNowFragment fragment, RecyclerView bodyContainer, LinearLayout footerContainer, BuyNowViewModel viewModel, YaTaInstance yaTaInstance, CheckPayStatusController checkPayStatusController, C350500Dht c350500Dht, Map popupBodyMap) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(bodyContainer, "bodyContainer");
        Intrinsics.checkNotNullParameter(footerContainer, "footerContainer");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(checkPayStatusController, "checkPayStatusController");
        Intrinsics.checkNotNullParameter(popupBodyMap, "popupBodyMap");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = bodyContainer;
        this.LIZLLL = footerContainer;
        this.LJ = viewModel;
        this.LJFF = yaTaInstance;
        this.LJI = checkPayStatusController;
        this.LJII = c350500Dht;
        this.LJIIIIZZ = popupBodyMap;
        this.LJIIIZ = new HashMap(2);
        this.LJIIJ = new HashMap(2);
    }
}
