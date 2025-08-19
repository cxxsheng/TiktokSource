package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.ClipboardHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150650fwK {
    public boolean LIZ;
    public boolean LIZIZ;

    @BridgeMethod("openTreasureBox")
    public void openTreasureBox(@BridgeContext IBridgeContext iBridgeContext) {
        C1147680frX.LIZ.LIZ("openTreasureBox");
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
    }

    @BridgeMethod("signIn")
    public void signIn(@BridgeContext IBridgeContext iBridgeContext) {
        C1147680frX.LIZ.LIZ("signIn");
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
    }

    @BridgeMethod("appCommonParams")
    public void addCommonParams(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        HashMap map = new HashMap();
        LuckyCatConfigManager.getInstance().putCommonParams(map, false);
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "acomp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
    }

    @BridgeMethod("luckycatAppCommonParams")
    public void luckycatAddCommonParams(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        HashMap map = new HashMap();
        LuckyCatConfigManager.getInstance().putCommonParams(map, false);
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "luckycatAddCommonParams", "org/json/JSONException", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, e.toString()));
        }
    }

    @BridgeMethod("checkClipboard")
    public void checkClipboard(@BridgeContext IBridgeContext iBridgeContext) throws JSONException {
        String clipBoardText;
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        if (appContext != null) {
            clipBoardText = ClipboardHelper.getClipBoardText(appContext, "jsb");
        } else {
            clipBoardText = "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", clipBoardText);
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkClipboard", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "fail"));
    }

    @BridgeMethod("toast")
    public void oldToast(@BridgeParam("text") String str, @BridgeParam("icon_type") String str2) {
        Activity topActivity = LifecycleSDK.getTopActivity();
        if (topActivity != null && !TextUtils.isEmpty(str)) {
            LuckyCatConfigManager.getInstance().showToast(topActivity, str);
        }
    }

    @BridgeMethod("luckycatSendRedDot")
    public void sendRedDot(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("key") String str) {
        C1147680frX.LIZ.LIZ(str);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatScanQrcode")
    public void startQrScan(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("data") JSONObject jSONObject) {
        Activity activity = iBridgeContext.getActivity();
        if (activity == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context null"));
        } else {
            LuckyCatConfigManager.getInstance().starQrScan(activity, jSONObject, new InterfaceC1159930gBI() { // from class: X.0fwN
                @Override // X.InterfaceC1159930gBI
                public final void onFailed(int i, String str) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_code", i);
                        jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge$2", "ofai", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject2, "failed"));
                }

                @Override // X.InterfaceC1159930gBI
                public final void onSuccess(boolean z, String str, String str2) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("jump_url", str);
                        jSONObject2.put("raw_data", str2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge$2", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject2, "success"));
                }
            });
        }
    }

    @BridgeMethod("luckycatSyncTime")
    public void syncTime(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Scene.SCENE_SERVICE) String str) {
        if (TextUtils.isEmpty(str)) {
            str = "unkonw";
        }
        LuckyCatConfigManager.getInstance().syncTime(str);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatUpdateInviteCode")
    public void updateInviteCode(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("invite_code") String str) {
        C1150310fvm.LIZ().LJI("self_invite_code", str);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatWebViewSettings")
    public void updateWebViewSetting(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text_zoom") int i) {
        WebView webView = iBridgeContext.getWebView();
        if (webView != null) {
            webView.getSettings().setTextZoom(i);
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("page_state_change")
    public void pageStateChange(@BridgeParam("type") String str, @BridgeParam("status") int i) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        if (str.equals("task_action") && i == 1) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("code", ProfileManager.VERSION);
                jSONObject.put("from_tab", this.LIZ);
                C0WDG.LIZ.LJIIIIZZ("visible", jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "pagsta1cha", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(WebView webView, boolean z) throws JSONException {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("message", "success");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bridge_version", UPnP.VERSION);
            jSONObject.put("data", jSONObject2);
            LIZJ(jSONObject2, z);
            if (!z) {
                str = "invisible";
            } else {
                str = "visible";
            }
            JsbridgeEventHelper.INSTANCE.sendEvent(str, jSONObject2, webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "sendOldPageVisibilityEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(WebView webView, boolean z) throws JSONException {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bridge_version", UPnP.VERSION);
            jSONObject.put("data", jSONObject2);
            LIZJ(jSONObject2, z);
            jSONObject.put("message", "success");
            if (!z) {
                str = "luckycatInvisible";
            } else {
                str = "luckycatVisible";
            }
            JsbridgeEventHelper.INSTANCE.sendEvent(str, jSONObject2, webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "sendPageVisibilityEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(JSONObject jSONObject, boolean z) throws JSONException {
        int i;
        try {
            int i2 = 1;
            if (this.LIZ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_task_tab", i);
            if (!this.LIZIZ) {
                i2 = 0;
            }
            jSONObject.put("is_selected_tab", i2);
            if (z) {
                jSONObject.put("page_name", LifecycleSDK.getLastCoverActivityName());
                LifecycleSDK.getLastCoverActivityName();
                C1160410gC4.LIZJ("LuckyCatCommonBridge", O.C("pre_activity_name:", LifecycleSDK.getLastCoverActivityName()));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "updateVisibleParams", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @BridgeMethod("luckycatCacheShareToken")
    public void cacheShareToken(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("token") String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
            if (appContext == null) {
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", "context_null");
                iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
            } else if (TextUtils.isEmpty(str)) {
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", "token is empty");
                iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
            } else if (LuckyCatConfigManager.getInstance().cacheShareTokenContent(appContext, str)) {
                jSONObject.put("error_code", 1);
                jSONObject.put("error_msg", "success");
                iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
            } else {
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", "cache failed");
                iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "cacheShareToken", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
        }
    }

    @BridgeMethod("luckycatCheckAppsInstalled")
    public void checkAppsInstalled(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("pkg_list") JSONArray jSONArray) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (jSONArray != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                    if (C0IJR.LIZIZ(string)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put(string, i);
                }
                jSONObject.put("apps_installed", jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkAppsInstalled", "java/lang/Throwable", ProfileManager.VERSION);
                iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, th.toString()));
                return;
            }
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
    }

    @BridgeMethod("check_apps_installed")
    public void checkAppsInstalledForHelo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("pkg_list") JSONArray jSONArray) {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i2);
                    if (C0IJR.LIZIZ(string)) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put(string, i);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkAppsInstalledForHelo", "java/lang/Throwable", ProfileManager.VERSION);
                    th.getMessage();
                    return;
                }
            }
        }
        jSONObject.put("code", 0);
        iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "success"));
    }

    @BridgeMethod("luckycatCheckClipboard")
    public void checkClipboard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(defaultBoolean = true, value = "is_forced") boolean z) {
        if (!z && !LuckyCatConfigManager.getInstance().isEnableClipboardRead()) {
            iBridgeContext.callback(C1151830fyE.LIZ(-1, null, "disable_read"));
            return;
        }
        String clipBoardText = ClipboardHelper.getClipBoardText(LuckyCatConfigManager.getInstance().getAppContext(), "jsb");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", clipBoardText);
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkClipboard", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("luckycatCheckAppsInfo")
    public void checkAppsInfo(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("pkg_list") JSONArray jSONArray) {
        int i;
        Throwable th;
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        int i2 = 0;
        if (appContext == null) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context_null"));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (jSONArray != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                int i3 = 0;
                while (i3 < jSONArray.length()) {
                    JSONObject jSONObject3 = new JSONObject();
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i3);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContext.getPackageManager(), string, i2);
                            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                                if (Build.VERSION.SDK_INT < 28) {
                                    jSONObject3.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                                } else {
                                    jSONObject3.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.getLongVersionCode());
                                }
                                jSONObject3.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo.enabled) {
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                jSONObject3.put("is_install", i);
                            } else {
                                jSONObject3.put("is_install", i2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkAppsInfo", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject3.put("is_install", 0);
                        }
                    }
                    jSONObject2.put(string, jSONObject3);
                    i3++;
                    i2 = 0;
                }
                jSONObject.put("apps_info", jSONObject2);
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkAppsInfo", "java/lang/Throwable", ProfileManager.VERSION);
                iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, th.toString()));
            }
        }
        try {
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (Throwable th3) {
            th = th3;
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "checkAppsInfo", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, th.toString()));
        }
    }

    @BridgeMethod("luckycatActivate")
    public void activate(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(Scene.SCENE_SERVICE) String str, @BridgeParam("status") int i) {
        LuckyCatConfigManager.getInstance().activate(str, i);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("awardToast")
    public void awardToast(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") String str, @BridgeParam("show_short") boolean z) {
        Context appContext = LuckyCatConfigManager.getInstance().getAppContext();
        if (!TextUtils.isEmpty(str) && appContext != null) {
            LuckyCatConfigManager.getInstance().showToast(appContext, str);
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
    }

    @BridgeMethod("copyToClipboard")
    public void copyToClipboard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam(MiPushMessage.KEY_CONTENT) String str, @BridgeParam("is_append_end") boolean z) throws JSONException {
        int i;
        if (!TextUtils.isEmpty(str)) {
            if (z) {
                ClipboardHelper.appendText(LuckyCatConfigManager.getInstance().getAppContext(), str, "jsb");
            } else {
                ClipboardHelper.setText(LuckyCatConfigManager.getInstance().getAppContext(), "", str, "jsb");
            }
            i = 1;
        } else {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", i);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "coptcli2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
    }

    @BridgeMethod("luckycatSaveImageToAlbum")
    public void saveImageToAlbum(@BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("base64Code") String str, @BridgeParam(defaultBoolean = false, value = "is_cached") boolean z) {
        final JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject.put("error_code", -1);
                jSONObject.put("error_msg", "base64Code is empty");
                iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
                return;
            }
            C1150740fwT.LIZIZ(iBridgeContext.getActivity(), str, z, new InterfaceC1150720fwR() { // from class: X.0fwO
                @Override // X.InterfaceC1150720fwR
                public final void onResult(boolean z2) throws JSONException {
                    try {
                        if (z2) {
                            jSONObject.put("error_code", 1);
                            jSONObject.put("error_msg", "success");
                            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
                        } else {
                            jSONObject.put("error_code", -1);
                            jSONObject.put("error_msg", "save image failed");
                            iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                        iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCommonBridge", "saveImageToAlbum", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(-1, jSONObject, "failed"));
        }
    }

    @BridgeMethod("luckycatCopyToClipboard")
    public void copyToClipboard(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") String str, @BridgeParam("is_append_end") boolean z, @BridgeParam(defaultBoolean = true, value = "is_forced") boolean z2) {
        if (!z2 && !LuckyCatConfigManager.getInstance().isEnableClipboardWrite()) {
            iBridgeContext.callback(C1151830fyE.LIZ(-1, null, "disable_write"));
            return;
        }
        if (z) {
            ClipboardHelper.appendText(LuckyCatConfigManager.getInstance().getAppContext(), str, "jsb");
        } else {
            ClipboardHelper.setText(LuckyCatConfigManager.getInstance().getAppContext(), "", str, "jsb");
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }
}
