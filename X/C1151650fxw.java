package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151650fxw implements ByteXGenericLifecycleObserver {
    public boolean a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (this.a) {
            this.a = false;
            LuckyCatConfigManager.getInstance().stopStepMonitor();
        }
    }

    @BridgeMethod("luckycatUnregisterStepListener")
    public void unRegisterPedometerListener(@BridgeContext IBridgeContext iBridgeContext) {
        String str;
        LuckyCatConfigManager.getInstance().stopStepMonitor();
        boolean zIsSupportPedometer = LuckyCatConfigManager.getInstance().isSupportPedometer();
        if (zIsSupportPedometer) {
            str = "success";
        } else {
            str = "failed";
        }
        iBridgeContext.callback(C1151830fyE.LIZ(zIsSupportPedometer ? 1 : 0, null, str));
    }

    public static boolean LIZ(Context context) {
        if (context != null && context.getApplicationInfo() != null) {
            if ((!Build.BRAND.toLowerCase().equals("xiaomi") || !LuckyCatConfigManager.getInstance().isPedometerSupportXiaomi()) && context.getApplicationInfo().targetSdkVersion >= 29) {
                return true;
            }
            return false;
        }
        return true;
    }

    @BridgeMethod("luckycatIsStepCountSupport")
    public void isSupportPedometer(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        if (iBridgeContext == null) {
            return;
        }
        if (!LuckyCatConfigManager.getInstance().hasPermission(iBridgeContext.getActivity(), "android.permission.ACTIVITY_RECOGNITION") && LIZ(iBridgeContext.getActivity())) {
            LIZIZ(iBridgeContext, -6, false, false, false, "no activity recognition permission");
            return;
        }
        if (!LuckyCatConfigManager.getInstance().isPedometerSDKInit()) {
            LIZIZ(iBridgeContext, -16, false, true, false, "pedometer not init");
        } else if (LuckyCatConfigManager.getInstance().isSupportPedometer()) {
            LIZIZ(iBridgeContext, 1, true, true, true, "pedometer is support");
        } else {
            LIZIZ(iBridgeContext, -1000, false, true, true, "physical pedometer not work");
        }
    }

    @BridgeMethod("luckycatRegisterStepListener")
    public void registerPedometerListener(@BridgeContext final IBridgeContext iBridgeContext) throws JSONException {
        String str;
        this.a = true;
        LuckyCatConfigManager.getInstance().startStepMonitor(new InterfaceC1160070gBW() { // from class: X.0fwZ
            @Override // X.InterfaceC1160070gBW
            public final void LIZ(int i) throws JSONException {
                C1151650fxw c1151650fxw = this.LIZIZ;
                IBridgeContext iBridgeContext2 = iBridgeContext;
                c1151650fxw.getClass();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 1);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("count", i);
                    jSONObject2.put("bridge_version", UPnP.VERSION);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("message", "success");
                    JsbridgeEventHelper.INSTANCE.sendEvent("luckycatCurrentStepChange", jSONObject2, iBridgeContext2.getWebView());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatStepBridge", "sendCurrentStepCount", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (LuckyCatConfigManager.getInstance().isDebug()) {
                    Activity activity = iBridgeContext.getActivity();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("current step:");
                    sb.append(i);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, StringBuilderCache.release(sb), 0));
                }
            }
        });
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("count", LuckyCatConfigManager.getInstance().getTodaySteps());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatStepBridge", "registerPedometerListener", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (LuckyCatConfigManager.getInstance().isDebug()) {
            Activity activity = iBridgeContext.getActivity();
            if (LuckyCatConfigManager.getInstance().isSupportPedometer()) {
                str = "support pedometer";
            } else {
                str = "not support pedometer";
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(activity, str, 0));
        }
        iBridgeContext.callback(C1151830fyE.LIZ(LuckyCatConfigManager.getInstance().isSupportPedometer() ? 1 : 0, jSONObject, "success"));
    }

    @BridgeMethod("luckycatTryInitPedometerSDK")
    public void tryInitPedometerSDK(@BridgeContext final IBridgeContext iBridgeContext) throws JSONException {
        if (iBridgeContext == null) {
            return;
        }
        if (!LuckyCatConfigManager.getInstance().hasPermission(iBridgeContext.getActivity(), "android.permission.ACTIVITY_RECOGNITION") && LIZ(iBridgeContext.getActivity())) {
            LIZIZ(iBridgeContext, -6, false, false, false, "no activity recognition permission");
            return;
        }
        if (!LuckyCatConfigManager.getInstance().isPedometerSDKInit()) {
            LuckyCatConfigManager.getInstance().initPedometer(new InterfaceC1160900gCr() { // from class: X.0fy0
                @Override // X.InterfaceC1160900gCr
                public final void onFinish() throws JSONException {
                    if (LuckyCatConfigManager.getInstance().isSupportPedometer()) {
                        C1151650fxw c1151650fxw = this.LIZIZ;
                        IBridgeContext iBridgeContext2 = iBridgeContext;
                        c1151650fxw.getClass();
                        C1151650fxw.LIZIZ(iBridgeContext2, 1, true, true, true, "pedometer init success, now is support");
                        return;
                    }
                    C1151650fxw c1151650fxw2 = this.LIZIZ;
                    IBridgeContext iBridgeContext3 = iBridgeContext;
                    c1151650fxw2.getClass();
                    C1151650fxw.LIZIZ(iBridgeContext3, -1000, false, true, true, "physical pedometer not work");
                }
            });
        } else if (LuckyCatConfigManager.getInstance().isSupportPedometer()) {
            LIZIZ(iBridgeContext, 1, true, true, true, "pedometer is support");
        } else {
            LIZIZ(iBridgeContext, -1000, false, true, true, "physical pedometer not work");
        }
    }

    public static void LIZIZ(IBridgeContext iBridgeContext, int i, boolean z, boolean z2, boolean z3, String str) throws JSONException {
        String str2;
        if (iBridgeContext == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("detail_status", str);
            jSONObject.put("is_support", z);
            jSONObject.put("is_init", z3);
            jSONObject.put("has_permission", z2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatStepBridge", "sencal1", "org/json/JSONException", ProfileManager.VERSION);
            e.toString();
        }
        if (z) {
            str2 = "success";
        } else {
            str2 = "failed";
        }
        iBridgeContext.callback(C1151830fyE.LIZ(i, jSONObject, str2));
    }
}
