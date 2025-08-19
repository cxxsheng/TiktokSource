package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* renamed from: X.0Inm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481550Inm {
    public static void LIZIZ(BdpAppContext bdpAppContext, String str) {
        LIZJ(bdpAppContext, str, "");
    }

    public static void LIZ(final Context context, String str) {
        if (ProcessUtils.isMainProcess(context)) {
            AppBrandLogger.e("LoadHelper", "showLoadFailDialog fail", new Throwable());
            LIZLLL(null, str, "");
            final StringBuilder sb = new StringBuilder();
            sb.append(C496360JRv.LJIIJJI(R.string.__res_0x7f1159e7));
            sb.append(str);
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0Inn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context2 = context;
                    if (context2 == null) {
                        return;
                    }
                    if ((context2 instanceof Activity) && !((Activity) context2).isFinishing()) {
                        BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                        builder.setParams(null);
                        builder.setTitle(null);
                        builder.setContent(sb.toString());
                        builder.showCancel(false);
                        builder.setCancelText(null);
                        builder.setCancelColor(null);
                        builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f11598c));
                        builder.setConfirmColor(null);
                        ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal((Activity) context, builder.build(), new BdpShowModalCallback() { // from class: X.0Inp
                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onCancelClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final void onConfirmClick() {
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                                BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                            }

                            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                            public final /* synthetic */ void onShow() {
                                BdpShowModalCallback.CC.$default$onShow(this);
                            }
                        });
                        return;
                    }
                    if (!HostAppInfoUtil.getHostInfo().isDebugMode()) {
                        return;
                    }
                    ToastManager.getGlobalInstance().showToast(context, sb.toString(), 0L);
                }
            });
        }
    }

    public static void LIZLLL(BdpAppContext bdpAppContext, String str, String str2) {
        BdpLogger.e("LoadHelper", "errorCode:", str, "errMsg:", str2);
        C477550IhK c477550IhK = new C477550IhK();
        ((ArrayMap) c477550IhK.LIZIZ).put("errCode", 5000);
        ((ArrayMap) c477550IhK.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        ((ArrayMap) c477550IhK.LIZIZ).put("errCode2", str);
        JSONObject jSONObjectLIZ = c477550IhK.LIZ();
        C477550IhK c477550IhK2 = new C477550IhK();
        ((ArrayMap) c477550IhK2.LIZIZ).put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        ((ArrayMap) c477550IhK2.LIZIZ).put("errCode2", str);
        C486640Ivz.LIZ(bdpAppContext, null, "mp_start_error", jSONObjectLIZ, null, c477550IhK2.LIZ());
    }

    public static void LIZJ(final BdpAppContext bdpAppContext, final String str, String str2) {
        int i;
        final Activity currentActivity = bdpAppContext.getCurrentActivity();
        if (currentActivity == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("err_code", Integer.parseInt(str));
            bundle.putString("err_msg", str2);
            MiniGameEventBridge.INSTANCE.dispatchEvent(bdpAppContext.getAppInfo().getAppId(), "on_game_load_process", bundle);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stack: ");
        sb.append(Log.getStackTraceString(new Throwable()));
        LIZLLL(bdpAppContext, str, StringBuilderCache.release(sb));
        IAppInfo appInfo = bdpAppContext.getAppInfo();
        if (appInfo != null && appInfo.getSchemeInfo() != null && ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).handleAppDisablePage(currentActivity, appInfo.getSchemeInfo().toSchema())) {
            ((LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, str);
            return;
        }
        final StringBuilder sb2 = new StringBuilder();
        if (bdpAppContext.getAppInfo().isGame()) {
            i = R.string.__res_0x7f115a26;
        } else {
            i = R.string.__res_0x7f115a25;
        }
        String strLJIIJJI = C496360JRv.LJIIJJI(i);
        String strReplaceMicroAppCallName = ((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).replaceMicroAppCallName();
        if (!bdpAppContext.getAppInfo().isGame() && !TextUtils.isEmpty(strReplaceMicroAppCallName)) {
            strLJIIJJI = strReplaceMicroAppCallName;
        }
        if (!NetUtil.isNetworkAvailable(currentActivity)) {
            sb2.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a2d));
        } else if (TextUtils.equals(str, ErrorCode.META.PERMISSION_DENY.getCode())) {
            sb2.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a13));
        } else if (TextUtils.equals(str, ErrorCode.META.QRCODE_EXPIRED.getCode())) {
            sb2.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a14));
        } else if (TextUtils.equals(str, ErrorCode.MAIN.REMOTE_DEBUG_LOCAL_FAST_CONNECT_FAIL.getCode())) {
            sb2.append(strLJIIJJI);
            sb2.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a77));
        } else {
            sb2.append(strLJIIJJI);
            sb2.append(C496360JRv.LJIIJJI(R.string.__res_0x7f115a12));
        }
        if (C0JTV.LIZIZ()) {
            sb2.append("(");
            sb2.append(str);
            sb2.append(")");
            sb2.append(str2);
        }
        AppBrandLogger.e("LoadHelper", "showLoadFailDialog fail", new Throwable());
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.0Inl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity2 = bdpAppContext.getCurrentActivity();
                if ((currentActivity2 instanceof ActivityC489520J1n) && (((ActivityC489520J1n) currentActivity2).c instanceof AbstractC484000Irj)) {
                    MiniGameLaunchViewService miniGameLaunchViewService = (MiniGameLaunchViewService) bdpAppContext.getService(MiniGameLaunchViewService.class);
                    String string = bdpAppContext.getApplicationContext().getString(R.string.__res_0x7f11597d);
                    String str3 = str;
                    String string2 = sb2.toString();
                    final BdpAppContext bdpAppContext2 = bdpAppContext;
                    miniGameLaunchViewService.showGameLoadingFail(str3, string2, string, new InterfaceC492940JEr() { // from class: X.0Iro
                        @Override // X.InterfaceC492940JEr
                        public final void btnClick() {
                            BdpAppContext bdpAppContext3 = bdpAppContext2;
                            C484090Irs.LIZ = "others";
                            C484090Irs.LIZIZ = true;
                            ((LaunchScheduler) bdpAppContext3.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, "LoadingView showFailMessage");
                        }
                    });
                    return;
                }
                final BdpAppContext bdpAppContext3 = bdpAppContext;
                Activity activity = currentActivity;
                String string3 = sb2.toString();
                final String str4 = str;
                StringBuilder sb3 = new StringBuilder(string3);
                if (C0JTV.LIZIZ()) {
                    sb3.append(Constants.COLON_SEPARATOR);
                    sb3.append(str4);
                }
                if (activity == null || activity.isFinishing()) {
                    return;
                }
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setParams(null);
                builder.setTitle(null);
                builder.setContent(sb3.toString());
                builder.showCancel(false);
                builder.setCancelText(null);
                builder.setCancelColor(null);
                builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f115982));
                builder.setConfirmColor(null);
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(activity, builder.build(), new BdpShowModalCallback() { // from class: X.0Irn
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str5) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str5);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        C484090Irs.LIZ = "others";
                        C484090Irs.LIZIZ = true;
                        ((LaunchScheduler) bdpAppContext3.getService(LaunchScheduler.class)).tryFinishApp(1000, ExitReason.LAUNCH_ERROR, str4);
                    }
                });
            }
        });
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("code: ");
        sb3.append(str);
        String strRelease = StringBuilderCache.release(sb3);
        C482310Ip0.LJJII(bdpAppContext, ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getDuration(), "fail", strRelease, ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getOpenDuration(), ((LoadStateManager) bdpAppContext.getService(LoadStateManager.class)).getTotalDuration(), false, false);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("load fail! ");
        sb4.append(strRelease);
        AppBrandLogger.i("LoadHelper", StringBuilderCache.release(sb4));
        AutoTestManager autoTestManager = (AutoTestManager) bdpAppContext.getService(AutoTestManager.class);
        autoTestManager.addEventWithValue("miniProcessFail", strRelease);
        autoTestManager.endAutoTest();
    }
}
