package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.frontendapiinterface.ApiCallResultHelper;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.util.ToolUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0JTR, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JTR {
    public static final List<WebView> LIZ = new ArrayList();

    public static boolean LIZJ(Activity activity, String str, C0JTU c0jtu) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            if (ToolUtils.isInstalledApp(activity, intent)) {
                c0jtu.onTriggerClientPay();
                ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("1019459330", "pay", intent);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                return true;
            }
            c0jtu.onClientNotInstalled();
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.se.bu.pay1.pay11", "paybint2", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("PayManager", "payByIntent", th);
            c0jtu.onPayFail(ApiCallResultHelper.generateThrowableExtraInfo(th));
            return false;
        }
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, String str, String str2, boolean z) {
        String str3;
        Event.Builder builder = Event.builder("mp_wx_payment_load_result", bdpAppContext, null, null);
        builder.kv("url", str);
        if (z) {
            str3 = "success";
        } else {
            str3 = "fail";
        }
        builder.kv("result_type", str3);
        builder.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str2);
        builder.flush();
    }

    public static void LIZ(BdpAppContext bdpAppContext, String str, boolean z, long j, long j2) {
        String str2;
        Event.Builder builder = Event.builder("mp_pay_cost_time", bdpAppContext, null, null);
        builder.kv("url", str);
        builder.kv("max_pay_time", Long.valueOf(j));
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        builder.kv("result_type", str2);
        builder.kv("cost_time", Long.valueOf(j2));
        builder.flush();
    }
}
