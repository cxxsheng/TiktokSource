package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.BdpActivityResultRequest;
import com.bytedance.bdp.bdpbase.util.MiniGameAppInfoUtil;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpGetAddressCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpOpenMarketCallback;
import com.bytedance.bdp.serviceapi.hostimpl.router.listener.BdpScanCodeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressListActivity;
import com.ss.android.ugc.aweme.miniapp_impl.bdp.ipc.AwemeIpcProvider;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.OpenSchemaMiddleActivity;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.router.RouterHelper;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.qrcode.data.TargetFragment;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HMJ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HMJ extends BdpRouterServiceImpl {
    public BdpActivityResultRequest a;

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final boolean supportCustomerService() {
        return true;
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openChooseAddress(Activity activity, BdpGetAddressCallback bdpGetAddressCallback) {
        openChooseAddress(activity, "", bdpGetAddressCallback);
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final boolean openCustomerService(Context context, String str) {
        jumpToWebView(context, str, "", false);
        return true;
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openScanCode(Activity activity, BdpScanCodeCallback bdpScanCodeCallback) {
        Intent intent = new Intent(activity, QrCodeScanImpl.LJIIL().LJFF());
        intent.putExtra("is_from_user_qr_code_card", false);
        intent.putExtra("is_kill_self_after_scan", true);
        intent.putExtra("target_fragment", TargetFragment.SCAN);
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new C1HMM(new BdpActivityResultRequest(activity), intent, bdpScanCodeCallback));
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final boolean openVideoView(Activity activity, String str) {
        SmartRouter.buildRoute(activity, new Uri.Builder().scheme("aweme").authority("detail").appendQueryParameter("id", str).build().toString()).open();
        return true;
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final boolean openWebBrowser(Context context, String str, boolean z) {
        return super.openWebBrowser(context, str, z);
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openMarket(Context context, String str, final BdpOpenMarketCallback bdpOpenMarketCallback) {
        DeepLinkServiceImpl.LIZ().jumpMarketByZLink(context, str, new InterfaceC1270330j3M() { // from class: X.1HMN
            @Override // X.InterfaceC1270330j3M
            public final void openMarketFail(String str2) {
                bdpOpenMarketCallback.onFail(str2);
            }

            @Override // X.InterfaceC1270330j3M
            public final void startActivity(Context context2, Intent intent) {
                bdpOpenMarketCallback.startActivity(context2, intent);
            }
        });
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openChooseAddress(Activity activity, String str, BdpGetAddressCallback bdpGetAddressCallback) {
        if (bdpGetAddressCallback != null) {
            bdpGetAddressCallback.isSupport(true);
        }
        this.a = new BdpActivityResultRequest(activity);
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new C1HMK(this, new Intent(activity, (Class<?>) AddressListActivity.class), bdpGetAddressCallback));
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openSchema(Context context, String str, final Function2<Boolean, String, Unit> function2) {
        Activity activityLIZ = C1220130hkO.LIZ(context);
        if (activityLIZ != null) {
            openSchema(activityLIZ, str, MiniGameAppInfoUtil.getInstance().getAppId(), "", "", function2);
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withCallback(new OpenResultCallback() { // from class: X.0ypx
            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str2) {
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                Function2 function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.TRUE, null);
                }
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str2, String str3) {
                Function2 function22 = function2;
                if (function22 != null) {
                    function22.invoke(Boolean.FALSE, str3);
                }
            }
        });
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.ro.bdp23", "opsc", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openSchema:RouterService#open occurred ofg exception! err=");
            sb.append(e);
            String strRelease = StringBuilderCache.release(sb);
            BdpLogger.i("BdpCustomRouterServiceImpl", strRelease);
            if (function2 != null) {
                function2.invoke(Boolean.FALSE, strRelease);
            }
        }
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void jumpToWebView(Context context, String str, String str2, boolean z) {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal://webview?url=");
        sb.append(Uri.encode(str));
        sb.append("&title=");
        sb.append(Uri.encode(str2));
        sb.append("&hide_bar=");
        if (z) {
            obj = ProfileManager.VERSION;
        } else {
            obj = 0;
        }
        sb.append(obj);
        try {
            RouterService_extension.open(SmartRouter.buildRoute(context, StringBuilderCache.release(sb)), new OfgAppIdToken(ClientKey.MicroGame, MiniGameAppInfoUtil.getInstance().getAppId()));
        } catch (OfgException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.ro.bdp23", "jutwev", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("RouterService_extension open error:");
            sb2.append(MiniGameAppInfoUtil.getInstance().getAppId());
            BdpLogger.e("BdpCustomRouterServiceImpl", StringBuilderCache.release(sb2));
        }
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final boolean openProfile(Activity activity, String str, String str2, String str3) throws JSONException {
        try {
            final JSONObject jSONObject = new JSONObject();
            jSONObject.put("to_user_id", str);
            jSONObject.put("enter_from", "mp_ranklist");
            BdpPool.execute(new Runnable() { // from class: X.0wj0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((AwemeIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AwemeIpcProvider.class)).logEventV3("enter_personal_detail", jSONObject);
                }
            });
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.ro.bdp23", "oppro", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//user/profile");
        smartRouteBuildRoute.withParam("uid", str);
        smartRouteBuildRoute.withParam("sec_user_id", str2);
        smartRouteBuildRoute.withParam("enter_from", "mp_ranklist");
        smartRouteBuildRoute.withParam("enter_method", "follow_button");
        smartRouteBuildRoute.withParam("is_notify_miniapp_follow_status", false);
        smartRouteBuildRoute.withParam("is_have_intents", true);
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroGame, str3));
            return true;
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.bd.se.ro.bdp23", "oppro", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openProfile:RouterService#open occurred ofg exception! err=");
            sb.append(e2);
            BdpLogger.i("BdpCustomRouterServiceImpl", StringBuilderCache.release(sb));
            return false;
        }
    }

    @Override // com.bytedance.minigame.merge.bdpplatform.service.router.BdpRouterServiceImpl, com.byted.mgl.merge.service.api.router.BdpRouterService
    public final void openSchema(Activity activity, String str, String str2, String str3, String str4, Function2<Boolean, String, Unit> function2) throws JSONException {
        if (OpenSchemaMiddleActivity.h.contains(Uri.parse(str).getHost())) {
            Intent intent = new Intent(activity, (Class<?>) OpenSchemaMiddleActivity.class);
            intent.putExtra("schema", str);
            intent.putExtra("appId", str2);
            ((HashMap) RouterHelper.LIZIZ.getValue()).put(OpenSchemaMiddleActivity.class.getName(), function2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appIcon", str3);
            jSONObject.put("appName", str4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.bd.se.ro.bdp23", "opsc", "org/json/JSONException", ProfileManager.VERSION);
        }
        RouterHelper.LIZ(activity, str, str2, function2, jSONObject);
    }
}
