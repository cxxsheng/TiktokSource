package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataExtension;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.feed.settings.AwemeDetailActionTypeSettings;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215850hdU extends AbstractC1506330pC0 {
    public final String a;
    public String b;
    public final String c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1215850hdU(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openAwemeDetail";
        this.b = "";
        this.c = "detail_extension_key";
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        EventBusWrapper.register(this);
    }

    public static void LIZJ(JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        if (strOptString2 != null) {
            try {
                if (!TextUtils.isEmpty(strOptString2) && (strOptString = new JSONObject(strOptString2).optString("search_dual_params")) != null) {
                    jSONObject.put("search_dual_params", strOptString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.OpenAwemeDetailMethod", "setSearchDualParams", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    public final FEDataContainer LIZIZ(String str) {
        Activity activity;
        Map map;
        Context context = getContext();
        if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
            return null;
        }
        Object tag = activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347);
        if (!(tag instanceof Map) || (map = (Map) tag) == null) {
            return null;
        }
        return (FEDataContainer) map.get(str);
    }

    @Subscribe
    public final void onEvent(C1215880hdX event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.b)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("play_state", event.LIZIZ);
            jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
            jSONObject2.put("current_item_id", event.LIZLLL);
            jSONObject2.put("react_id", this.b);
            jSONObject.put("data", jSONObject2);
            jSONObject.put("eventName", "video_state_change");
            sendEvent("notification", jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        boolean z;
        JSONObject jSONObject;
        View viewRealView;
        IKitViewService kitView;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int i = 1;
        if (params.has("react_id") && params.has("aweme_id") && params.has("enter_from")) {
            String strOptString = params.optString("react_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.b = strOptString;
            String strOptString2 = params.optString("aweme_id");
            String strOptString3 = params.optString("enter_from");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detail/");
            sb.append(strOptString2);
            final C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("react_session_id", this.b);
            c1b0h.LIZIZ("page_type", strOptString3);
            c1b0h.LIZIZ("refer", strOptString3);
            c1b0h.LIZIZ("video_from", "from_feeds_operate_optimized");
            c1b0h.LIZIZ("entrance_info", params.optString("entrance_info"));
            try {
                if (CollectionsKt___CollectionsKt.contains((List) AwemeDetailActionTypeSettings.LIZIZ.getValue(), strOptString3)) {
                    params.put("action_type", "click");
                }
                LIZJ(params);
                c1b0h.LIZIZ("feed_param_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.fra1.OpenAwemeDetailMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            if (params.has(this.c)) {
                String str = this.c;
                c1b0h.LIZIZ(str, params.optString(str));
            }
            if (params.has("log_extra")) {
                jSONObject = params;
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("log_extra"));
                c1b0h.LIZIZ("carrier_type", jSONObject2.optString("carrier_type"));
                c1b0h.LIZIZ("from_group_id", jSONObject2.optString("from_group_id"));
                c1b0h.LIZIZ("refer_commodity_id", jSONObject2.optString("refer_commodity_id"));
                c1b0h.LIZIZ("data_type", jSONObject2.optString("data_type"));
                c1b0h.LIZIZ("previous_page", jSONObject2.optString("previous_page"));
                c1b0h.LIZIZ("enter_from", jSONObject2.optString("enter_from"));
                c1b0h.LIZIZ("tab_name", jSONObject2.optString("tab_name"));
                try {
                    JSONObject jSONObjectOptJSONObject = params.optJSONObject("log_extra");
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    String strOptString4 = jSONObjectOptJSONObject.optString("btm");
                    if (StringExtKt.isNotNullOrEmpty(strOptString4)) {
                        BcmParams bcmParamsFromJSON = BcmParams.Companion.fromJSON(jSONObjectOptJSONObject.optString("bcm"));
                        IBulletContainer kitContainerApi = getKitContainerApi();
                        if (kitContainerApi != null && (kitView = kitContainerApi.getKitView()) != null) {
                            viewRealView = kitView.realView();
                        } else {
                            viewRealView = null;
                        }
                        PageFinder pageFinderVia = PageFinder.via(viewRealView);
                        BtmModel btmModel = new BtmModel();
                        if (strOptString4 != null) {
                            btmModel.setBtm(strOptString4);
                        }
                        if (pageFinderVia != null) {
                            PageFinder pageFinderVia2 = PageFinder.via(BtmSDK.INSTANCE.getPageId(pageFinderVia));
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                            btmModel.setPageFinder(pageFinderVia2);
                        }
                        if (bcmParamsFromJSON != null) {
                            btmModel.setBcm(bcmParamsFromJSON);
                        }
                        c1b0h.LIZIZ("source_btm_token", BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.br.fra1.OpenAwemeDetailMethod", "h", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            if (params.has("new_log_extra")) {
                c1b0h.LIZIZ("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(params.optString("new_log_extra"))));
            }
            ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
            if (strOptString3.equals("page_mission_list") && iCommerceNationalTaskServiceLJJIIJZLJL != null && iCommerceNationalTaskServiceLJJIIJZLJL.LJIL()) {
                String strLJIILJJIL = iCommerceNationalTaskServiceLJJIIJZLJL.LJIILJJIL();
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    c1b0h.LIZIZ("challenge_id", strLJIILJJIL);
                    c1b0h.LIZIZ("previous_page", "light_mission_detail");
                }
            }
            if (params.has("current_time")) {
                c1b0h.LIZ((int) (params.optDouble("current_time") * 1000.0f), "video_current_position");
            }
            final boolean zOptBoolean = params.optBoolean("useV2", false);
            if (zOptBoolean && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Context context = getContext();
                if ((context instanceof Activity) && context != null) {
                    DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                    detailFeedRouterBuildRoute.dataExtension(FEDataExtension.class, LIZIZ(this.b));
                    detailFeedRouterBuildRoute.withUrl(c1b0h.LIZJ());
                    detailFeedRouterBuildRoute.open();
                    return;
                }
                return;
            }
            Task.call(new Callable() { // from class: X.0hdV
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    AbstractC1023460cdB abstractC1023460cdB;
                    Activity activity;
                    Activity activity2;
                    if (zOptBoolean) {
                        Context context2 = this.getContext();
                        if (!(context2 instanceof Activity) || context2 == null) {
                            return null;
                        }
                        C1215850hdU c1215850hdU = this;
                        C1B0H c1b0h2 = c1b0h;
                        DetailFeedRouter detailFeedRouterBuildRoute2 = DetailFeedRouter.Companion.buildRoute(context2);
                        detailFeedRouterBuildRoute2.dataExtension(FEDataExtension.class, c1215850hdU.LIZIZ(c1215850hdU.b));
                        detailFeedRouterBuildRoute2.withUrl(c1b0h2.LIZJ());
                        detailFeedRouterBuildRoute2.open();
                        return Unit.INSTANCE;
                    }
                    Context context3 = this.getContext();
                    if ((context3 instanceof Activity) && (activity2 = (Activity) context3) != null) {
                        abstractC1023460cdB = (AbstractC1023460cdB) activity2.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345);
                    } else {
                        abstractC1023460cdB = null;
                    }
                    C562600LvD.LIZ = abstractC1023460cdB;
                    Context context4 = this.getContext();
                    if (!(context4 instanceof Activity) || (activity = (Activity) context4) == null) {
                        return null;
                    }
                    C1B0H c1b0h3 = c1b0h;
                    C2249061Cth.LIZLLL();
                    return Boolean.valueOf(C2249061Cth.LJFF.LJI(activity, c1b0h3.LIZJ()));
                }
            }, Task.UI_THREAD_EXECUTOR);
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject3 = new JSONObject();
        if (!z) {
            i = -1;
        }
        jSONObject3.put("code", i);
        iReturn.onRawSuccess(jSONObject3);
    }
}
