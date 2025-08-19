package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.annotation.BridgeContext;
import com.bytedance.sdk.bridge.annotation.BridgeMethod;
import com.bytedance.sdk.bridge.annotation.BridgeParam;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0fyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1151800fyB {
    public WeakReference<InterfaceC1151850fyG> LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @BridgeMethod("luckycatPauseWebview")
    public void pauseWebview(@BridgeContext IBridgeContext iBridgeContext) {
        WebView webView;
        this.LIZIZ = true;
        if (this.LIZJ && (webView = iBridgeContext.getWebView()) != null) {
            webView.onPause();
        }
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatGetStatusBarHeight")
    public void getStatusBarHeight(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_bar_height", C19843412dh.LIZ(LuckyCatConfigManager.getInstance().getAppContext(), false));
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("get_status_bar_height")
    public void getStatusBarHeightOld(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("height", C19843412dh.LIZ(LuckyCatConfigManager.getInstance().getAppContext(), false));
            iBridgeContext.callback(C1151830fyE.LIZ(1, jSONObject, "success"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "getStatusBarHeightOld", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("luckycatClose")
    private void close(@BridgeContext IBridgeContext iBridgeContext) {
        try {
            Activity activity = iBridgeContext.getActivity();
            if (activity == null) {
                iBridgeContext.callback(C1151830fyE.LIZ(0, null, ""));
                return;
            }
            InterfaceC1151850fyG interfaceC1151850fyG = this.LIZ.get();
            if (interfaceC1151850fyG != null && interfaceC1151850fyG.ja()) {
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "task tab close"));
                return;
            }
            boolean zIsDestroyed = activity.isDestroyed();
            if (!activity.isFinishing() && !zIsDestroyed) {
                activity.finish();
            }
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "browser close"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "clo", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("close")
    private void closePage(@BridgeContext IBridgeContext iBridgeContext) {
        Activity activity;
        try {
            if (iBridgeContext.getActivity() != null && (activity = iBridgeContext.getActivity()) != null) {
                if (!(activity instanceof LuckyCatBrowserActivity)) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "can close page is false"));
                    return;
                }
                boolean zIsDestroyed = activity.isDestroyed();
                if (!activity.isFinishing() && !zIsDestroyed) {
                    activity.finish();
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
                return;
            }
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context is null"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "closePage", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.getMessage()));
        }
    }

    @BridgeMethod("openPage")
    public void openPolarisPage(@BridgeParam("url") String str, @BridgeContext IBridgeContext iBridgeContext) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LuckyCatConfigManager.getInstance().openSchema(iBridgeContext.getActivity(), str, "jsb");
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, ""));
    }

    @BridgeMethod("luckycatToast")
    public void toast(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text") String str) {
        Activity activity = iBridgeContext.getActivity();
        Context applicationContext = activity;
        if (activity != null) {
            applicationContext = activity.getApplicationContext();
        }
        LuckyCatConfigManager.getInstance().showToast(applicationContext, str);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatHideView")
    public void hideView(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("view") String str) {
        Activity activity = iBridgeContext.getActivity();
        if (activity instanceof LuckyCatBrowserActivity) {
            ((LuckyCatBrowserActivity) activity).Z3(str);
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
        } else {
            iBridgeContext.callback(C1151830fyE.LIZ(1, null, "not LuckyCatBrowserActivity"));
        }
    }

    @BridgeMethod("luckycatOpenSchema")
    public void openLuckyCatSchema(@BridgeParam("schema") String str, @BridgeContext IBridgeContext iBridgeContext) {
        if (iBridgeContext == null) {
            return;
        }
        String str2 = "failed";
        if (TextUtils.isEmpty(str)) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "failed"));
        }
        boolean zOpenSchema = LuckyCatConfigManager.getInstance().openSchema(iBridgeContext.getActivity(), str, "jsb");
        if (zOpenSchema) {
            str2 = "success";
        }
        iBridgeContext.callback(C1151830fyE.LIZ(zOpenSchema ? 1 : 0, null, str2));
    }

    @BridgeMethod("openThirdPage")
    public void openThirdPage(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("url") String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LuckyCatConfigManager.getInstance().openHostSchema(LuckyCatConfigManager.getInstance().getAppContext(), str);
        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
    }

    @BridgeMethod("luckycatWebPageReady")
    public void webPageReady(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("is_ready") boolean z) {
        InterfaceC1151850fyG interfaceC1151850fyG = this.LIZ.get();
        if (interfaceC1151850fyG != null) {
            interfaceC1151850fyG.g0(z);
        }
        try {
            iBridgeContext.callback(C1151830fyE.LIZ(1, new JSONObject(), "success"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "webPageReady", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }

    @BridgeMethod("statusBar")
    public void changeStatusBarColorOld(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("color") String str) {
        try {
            Activity activity = iBridgeContext.getActivity();
            if (activity != null && !activity.isFinishing()) {
                if (activity.isDestroyed()) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "is destroyed"));
                    return;
                }
                if ("white".equals(str)) {
                    C19843412dh.LIZIZ(activity.getWindow(), false);
                } else if ("black".equals(str)) {
                    C19843412dh.LIZIZ(activity.getWindow(), true);
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
                return;
            }
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context null"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "changeStatusBarColorOld", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("luckycatSetStatusBar")
    public void changeStatusBarColor(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("text_color") String str, @BridgeParam("bg_color") String str2) {
        try {
            Activity activity = iBridgeContext.getActivity();
            if (activity != null && !activity.isFinishing()) {
                if (activity.isDestroyed()) {
                    iBridgeContext.callback(C1151830fyE.LIZ(0, null, "is destroyed"));
                    return;
                }
                if ("white".equals(str)) {
                    C19843412dh.LIZIZ(activity.getWindow(), false);
                } else if ("black".equals(str)) {
                    C19843412dh.LIZIZ(activity.getWindow(), true);
                }
                if (!TextUtils.isEmpty(str2)) {
                    int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
                    if (C19843412dh.LJFF) {
                        activity.getWindow().setStatusBarColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    }
                }
                iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
                return;
            }
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "context null"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "chastabarcol", "java/lang/Throwable", ProfileManager.VERSION);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, th.toString()));
        }
    }

    @BridgeMethod("luckycatOpenAppMarket")
    public void openAppMarket(@BridgeParam("pkg_name") final String str, @BridgeContext final IBridgeContext iBridgeContext, @BridgeParam("market_pkg_list") final JSONArray jSONArray) {
        if (TextUtils.isEmpty(str)) {
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, "pkg name is null"));
            return;
        }
        if (LuckyCatConfigManager.getInstance().isAutoDownloadAppInMarket() && ((C0HTS.LIZ() || C0HTS.LIZIZ()) && C1151830fyE.LIZLLL())) {
            C1151860fyH.LIZ.LIZ(iBridgeContext.getActivity(), str, new InterfaceC1151870fyI() { // from class: X.0fyD
                @Override // X.InterfaceC1151870fyI
                public final void onResult(boolean z) {
                    if (z) {
                        iBridgeContext.callback(C1151830fyE.LIZ(1, null, "success"));
                    } else {
                        C1151830fyE.LIZJ(iBridgeContext, str, jSONArray, "fe_fallback");
                    }
                }
            });
        } else {
            C1151830fyE.LIZJ(iBridgeContext, str, jSONArray, "fe");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00d8  */
    @com.bytedance.sdk.bridge.annotation.BridgeMethod("luckycatPageReload")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void pageReload(@com.bytedance.sdk.bridge.annotation.BridgeParam("url") java.lang.String r14, @com.bytedance.sdk.bridge.annotation.BridgeContext com.bytedance.sdk.bridge.model.IBridgeContext r15, @com.bytedance.sdk.bridge.annotation.BridgeParam("need_common_params") boolean r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1151800fyB.pageReload(java.lang.String, com.bytedance.sdk.bridge.model.IBridgeContext, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @BridgeMethod("luckycatOpenApp")
    public void openApp(@BridgeContext IBridgeContext iBridgeContext, @BridgeParam("pkg_name") String str, @BridgeParam(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME) String str2, @BridgeParam("url") String str3) throws JSONException {
        int i;
        ?? LIZLLL;
        JSONObject jSONObject = new JSONObject();
        try {
            int i2 = 1;
            if (C0IJR.LIZIZ(str)) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("install_status", i);
            Activity activity = iBridgeContext.getActivity();
            String str4 = "failed";
            if (activity == null) {
                iBridgeContext.callback(C1151830fyE.LIZ(0, jSONObject, "failed"));
                return;
            }
            if (!TextUtils.isEmpty(str3)) {
                LIZLLL = LuckyCatConfigManager.getInstance().openHostSchema(activity, str3);
            } else {
                LIZLLL = C0IJR.LIZLLL(activity, str, str2);
            }
            if (LIZLLL == 0) {
                i2 = 0;
            }
            jSONObject.put("open_status", i2);
            if (LIZLLL != 0) {
                str4 = "success";
            }
            iBridgeContext.callback(C1151830fyE.LIZ(LIZLLL, jSONObject, str4));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatUIBridge", "openApp", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            iBridgeContext.callback(C1151830fyE.LIZ(0, null, e.toString()));
        }
    }
}
