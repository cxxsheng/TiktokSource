package X;

import Y.ACListenerS69S1100000_11;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544720qBv extends BulletWebChromeClient implements WeakHandler.IHandler {
    public static final String f = C1544720qBv.class.getSimpleName();
    public WeakReference<AlertDialog> a;
    public final WeakHandler b;
    public final ContextProviderFactory c;
    public final Activity d;
    public final boolean e;

    public static void LJII(GeolocationPermissions.Callback callback, String str) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, false, false);
            return;
        }
        Boolean bool = Boolean.FALSE;
        Object[] objArr = {str, bool, bool};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, false, false);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(746534174);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, false, false);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        AlertDialog alertDialog;
        WeakReference<AlertDialog> weakReference = this.a;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        Activity activity = this.d;
        if (!(activity instanceof AppCompatActivity) || activity == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        ProgressBar progressBar = new ProgressBar(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(progressBar, layoutParams);
        return frameLayout;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> valueCallback) {
        InterfaceC1544760qBz interfaceC1544760qBz = C1256270igg.LIZJ.LIZIZ().LJIIL;
        if (interfaceC1544760qBz != null) {
            interfaceC1544760qBz.LIZ((Context) this.c.provideInstance(Context.class), valueCallback, "", "");
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws NumberFormatException {
        long j;
        JSONObject jSONObject;
        IHostContextDepend iHostContextDepend;
        Context applicationContext;
        IAppLogDepend iAppLogDepend;
        String queryParameter;
        if (message != null) {
            int i = message.what;
            if (i == 1 || i == 2) {
                Object obj = message.obj;
                if (obj instanceof Uri) {
                    String str = "";
                    try {
                        if (i == 1) {
                            if (obj != null) {
                                Uri uri = (Uri) obj;
                                if (!Intrinsics.areEqual("log_event", uri.getHost())) {
                                    return;
                                }
                                String queryParameter2 = uri.getQueryParameter("category");
                                String queryParameter3 = uri.getQueryParameter("tag");
                                if (queryParameter3 == null) {
                                    queryParameter3 = "";
                                }
                                String queryParameter4 = uri.getQueryParameter("label");
                                long j2 = 0;
                                try {
                                    queryParameter = uri.getQueryParameter("value");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (queryParameter != null) {
                                    j = Long.parseLong(queryParameter);
                                } else {
                                    j = 0;
                                }
                                try {
                                    String queryParameter5 = uri.getQueryParameter("ext_value");
                                    if (queryParameter5 != null) {
                                        j2 = Long.parseLong(queryParameter5);
                                    }
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                String queryParameter6 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
                                if (!StringUtils.isEmpty(queryParameter6)) {
                                    try {
                                        jSONObject = new JSONObject(queryParameter6);
                                    } catch (Exception e3) {
                                        CatcherTrace.reportThrowable(e3, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    iHostContextDepend = C1544500qBZ.LIZLLL;
                                    if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                                        iAppLogDepend.onEventV1(applicationContext, queryParameter3, queryParameter2, queryParameter4, String.valueOf(j), j2, jSONObject);
                                    }
                                } else {
                                    jSONObject = null;
                                    iHostContextDepend = C1544500qBZ.LIZLLL;
                                    if (iHostContextDepend != null) {
                                        iAppLogDepend.onEventV1(applicationContext, queryParameter3, queryParameter2, queryParameter4, String.valueOf(j), j2, jSONObject);
                                    }
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                            }
                        }
                        if (message.what == 2) {
                            Object obj2 = message.obj;
                            if (obj2 != null) {
                                Uri uri2 = (Uri) obj2;
                                String queryParameter7 = uri2.getQueryParameter("event");
                                if (queryParameter7 != null) {
                                    str = queryParameter7;
                                }
                                JSONObject jSONObject2 = new JSONObject(uri2.getQueryParameter("params"));
                                IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
                                if (iAppLogDepend2 != null) {
                                    iAppLogDepend2.onEventV3Json(str, jSONObject2);
                                    return;
                                }
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type android.net.Uri");
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-1770037817);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/android/rifle/initializer/web/RifleCommonWebChromeDelegate", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LJIIIIZZ(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LJIIIIZZ(str, callback);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        InterfaceC1544760qBz interfaceC1544760qBz = C1256270igg.LIZJ.LIZIZ().LJIIL;
        if (interfaceC1544760qBz != null) {
            interfaceC1544760qBz.LIZ((Context) this.c.provideInstance(Context.class), valueCallback, str, "");
        }
    }

    public final void LJIIIIZZ(String str, GeolocationPermissions.Callback callback) {
        AlertDialog alertDialog;
        IHostContextDepend iHostContextDepend;
        IHostContextDepend iHostContextDepend2;
        Context applicationContext;
        if (!StringUtils.isEmpty(str) && callback != null) {
            if (this.d == null && (iHostContextDepend = C1544500qBZ.LIZLLL) != null && iHostContextDepend.isDebuggable() && (iHostContextDepend2 = C1544500qBZ.LIZLLL) != null && (applicationContext = iHostContextDepend2.getApplicationContext()) != null) {
                C1543300q9d.LJ(applicationContext, "activity is null", 0);
            }
            try {
                Context context = this.d;
                if (context == null && (context = (Context) this.c.provideInstance(Context.class)) == null) {
                    LJII(callback, str);
                    return;
                }
                WeakReference<AlertDialog> weakReference = this.a;
                if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle(R.string.__res_0x7f1176c5);
                builder.setMessage(context.getString(R.string.__res_0x7f1176c4, str));
                ACListenerS69S1100000_11 aCListenerS69S1100000_11 = new ACListenerS69S1100000_11(callback, str, 4);
                builder.setNegativeButton(R.string.__res_0x7f1176c3, aCListenerS69S1100000_11);
                builder.setPositiveButton(R.string.__res_0x7f1176c2, aCListenerS69S1100000_11);
                builder.setCancelable(false);
                this.a = new WeakReference<>(builder.show());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "com_bytedance_ies_android_rifle_initializer_web_RifleCommonWebChromeDelegate__onGeolocationPermissionsShowPrompt$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public C1544720qBv(ContextProviderFactory contextProviderFactory, Activity activity, boolean z) {
        this.c = contextProviderFactory;
        this.d = activity;
        this.e = z;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "RifleCommonWebChromeDelegate_<init>_mHandler");
        this.b = weakHandler;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        InterfaceC1544760qBz interfaceC1544760qBz = C1256270igg.LIZJ.LIZIZ().LJIIL;
        if (interfaceC1544760qBz != null) {
            interfaceC1544760qBz.LIZ((Context) this.c.provideInstance(Context.class), valueCallback, str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060 A[DONT_GENERATE, PHI: r7
      0x0060: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:18:0x004b, B:27:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onShowFileChooser(android.webkit.WebView r9, android.webkit.ValueCallback r10, android.webkit.WebChromeClient.FileChooserParams r11) {
        /*
            r8 = this;
            java.lang.String r6 = r9.getUrl()
            java.lang.Class<X.0qBv> r0 = X.C1544720qBv.class
            java.lang.String r2 = r0.getName()
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L1b
            java.lang.String r1 = "webview"
            java.lang.String r0 = "inputTypeFile"
            r5.collectJSBInfo(r6, r1, r0, r2)
        L1b:
            r7 = 0
            if (r11 == 0) goto L5a
            android.app.Activity r2 = r8.d     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            boolean r0 = r2 instanceof androidx.appcompat.app.AppCompatActivity     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            if (r0 != 0) goto L25
            r2 = 0
        L25:
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            if (r2 == 0) goto L5a
            X.0igg r0 = X.C1256270igg.LIZJ     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            com.bytedance.ies.android.rifle.initializer.RifleBuilder r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            X.0qBz r1 = r0.LJIIL     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            if (r1 == 0) goto L59
            java.lang.String[] r0 = r11.getAcceptTypes()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            r1.LIZIZ(r2, r10, r0)     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L4e
            goto L59
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate"
            java.lang.String r2 = "com_bytedance_ies_android_rifle_initializer_web_RifleCommonWebChromeDelegate_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4e
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L63
            goto L60
        L4e:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L58
            r5.removeJSBInfo()
        L58:
            throw r1
        L59:
            r7 = 1
        L5a:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L63
        L60:
            r5.removeJSBInfo()
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544720qBv.onShowFileChooser(android.webkit.WebView, android.webkit.ValueCallback, android.webkit.WebChromeClient$FileChooserParams):boolean");
    }

    @Override // android.webkit.WebChromeClient
    public final void onConsoleMessage(String str, int i, String str2) {
        Message messageObtainMessage;
        String TAG = f;
        Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" -- line ");
        sb.append(i);
        StringBuilderCache.release(sb);
        C0KZV.LIZ(TAG);
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "bytedance://", false, 2, null) && !TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
                String host = uri.getHost();
                if ((!(!Intrinsics.areEqual("log_event", host)) || !(!Intrinsics.areEqual("log_event_v3", host))) && host != null) {
                    int iHashCode = host.hashCode();
                    if (iHashCode != -2012875297) {
                        if (iHashCode == 765508829 && host.equals("log_event_v3")) {
                            messageObtainMessage = this.b.obtainMessage(2);
                        } else {
                            return;
                        }
                    } else if (host.equals("log_event")) {
                        messageObtainMessage = this.b.obtainMessage(1);
                    } else {
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(messageObtainMessage, "when (host) {\n          …          }\n            }");
                    messageObtainMessage.obj = uri;
                    this.b.sendMessage(messageObtainMessage);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.web.RifleCommonWebChromeDelegate", "rloce", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (str != null && this.e) {
            return false;
        }
        if (jsResult != null) {
            jsResult.cancel();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        if (str != null && this.e) {
            return false;
        }
        if (jsResult != null) {
            jsResult.confirm();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (str != null && this.e) {
            return false;
        }
        if (jsResult != null) {
            jsResult.cancel();
            return true;
        }
        return true;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str != null && this.e) {
            return false;
        }
        if (jsPromptResult != null) {
            jsPromptResult.cancel();
            return true;
        }
        return true;
    }
}
