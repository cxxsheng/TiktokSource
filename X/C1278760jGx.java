package X;

import O.O;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.splash.hook.JumpMarketInterceptConfig;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278760jGx {
    public static boolean LIZ(Intent intent) {
        Uri data;
        if (intent == null) {
            return false;
        }
        try {
            data = intent.getData();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.hoo.jum", "intmar3ju", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("interceptMarketJump", e.toString());
        }
        if (MarketUriUtils.isMarketUri(data)) {
            if (data.getAuthority().equals("details")) {
                return LIZIZ(data, MarketUriUtils.getPackageNameFromUri(data));
            }
        } else {
            if (data != null) {
            }
            return false;
        }
        if (data.getHost().contains("samsungapps")) {
            String string = data.toString();
            new StringBuilder();
            return LIZIZ(data, string.split(O.C(data.getAuthority(), "/"))[1]);
        }
        return false;
    }

    public static boolean LIZIZ(Uri uri, String str) throws JSONException {
        JumpMarketInterceptConfig jumpMarketInterceptConfig;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("current_page", ActivityStack.getTopActivity().getComponentName().getClassName());
            jSONObject.put("previous_page", ActivityStack.getPreviousActivity().getComponentName().getClassName());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spl.hoo.jum", "shoint", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String queryParameter = uri.getQueryParameter("ignoreIntercept");
        String queryParameter2 = uri.getQueryParameter("startDownload");
        if ((queryParameter == null || !queryParameter.equals(ProfileManager.VERSION)) && (!C440380H8n.LIZIZ() || queryParameter2 == null || !queryParameter2.equals("true"))) {
            try {
                jumpMarketInterceptConfig = (JumpMarketInterceptConfig) SettingsManager.getInstance().getValueSafely("jump_market_intercept", JumpMarketInterceptConfig.class, C320410CaS.LIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spl.hoo.jum8", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (jumpMarketInterceptConfig == null) {
                Result.m1866constructorimpl(null);
                jumpMarketInterceptConfig = C320410CaS.LIZ;
            }
            String str2 = "0";
            if (jumpMarketInterceptConfig.getEnable()) {
                List<String> whiteList = jumpMarketInterceptConfig.getWhiteList();
                try {
                    jSONObject.put("uri", uri.toString());
                    jSONObject.put("package", str);
                    if (!whiteList.contains(str)) {
                        str2 = ProfileManager.VERSION;
                    }
                    jSONObject.put("result", str2);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spl.hoo.jum", "shoint", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_intercept_market_jump_log", jSONObject, "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "shouldIntercept", "(Landroid/net/Uri;Ljava/lang/String;)Z", ProfileManager.VERSION);
                MonitorUtils.monitorCommonLog("rd_intercept_market_jump_log", jSONObject);
                return !whiteList.contains(str);
            }
            try {
                jSONObject.put("uri", uri.toString());
                jSONObject.put("package", str);
                jSONObject.put("result", "0");
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.spl.hoo.jum", "shoint", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_intercept_market_jump_log", jSONObject, "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "shouldIntercept", "(Landroid/net/Uri;Ljava/lang/String;)Z", ProfileManager.VERSION);
            MonitorUtils.monitorCommonLog("rd_intercept_market_jump_log", jSONObject);
            return false;
        }
        try {
            jSONObject.put("uri", uri.toString());
            jSONObject.put("result", "01");
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.spl.hoo.jum", "shoint", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_intercept_market_jump_log", jSONObject, "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "com.ss.android.ugc.aweme.splash.hook.JumpMarketLancet", "shouldIntercept", "(Landroid/net/Uri;Ljava/lang/String;)Z", ProfileManager.VERSION);
        MonitorUtils.monitorCommonLog("rd_intercept_market_jump_log", jSONObject);
        return false;
    }
}
