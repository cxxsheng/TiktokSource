package X;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.sif.sec.SifUrlMatchHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.service.base.YieldError;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544710qBu extends BulletWebChromeClient implements WeakHandler.IHandler {
    public final ContextProviderFactory a;
    public final Activity b;
    public final boolean c;
    public final Context d;
    public WeakReference<AlertDialog> e;
    public final WeakHandler f;
    public final BulletWebChromeClient g;

    public static void LJII(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(-1683646597);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    public static void LJIIIIZZ(GeolocationPermissions.Callback callback, String str) {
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
        extraInfo.setHashTokenValue(375530574);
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
        WeakReference<AlertDialog> weakReference = this.e;
        if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
            alertDialog.dismiss();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        BulletWebChromeClient bulletWebChromeClient = this.g;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onHideCustomView();
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "ohicusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onHideCustomView();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        Context context = this.d;
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            ProgressBar progressBar = new ProgressBar(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            frameLayout.addView(progressBar, layoutParams);
            return frameLayout;
        }
        return null;
    }

    public final boolean isEnablePopup(String str) {
        if (str != null && this.c) {
            Lazy lazy = SifUrlMatchHandler.LIZ;
            if (SifUrlMatchHandler.LIZIZ(str, SifUrlMatchHandler.MatchType.JS_API)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        InterfaceC1544750qBy interfaceC1544750qBy = C1542390q8A.LIZ.LIZ().LJIIIIZZ;
        if (interfaceC1544750qBy != null) {
            interfaceC1544750qBy.LIZ((Context) this.a.provideInstance(Context.class), uploadMsg, "", "");
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(1414756835);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/bytedance/android/sif/initializer/web/SifCommonWebChromeDelegate", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        BulletWebChromeClient bulletWebChromeClient = this.g;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onPermissionRequest(permissionRequest);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "opere", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onPermissionRequest(permissionRequest);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws NumberFormatException {
        long j;
        JSONObject jSONObject;
        String queryParameter;
        if (message == null) {
            return;
        }
        int i = message.what;
        if (i == 1 || i == 2) {
            Object obj = message.obj;
            if (obj instanceof Uri) {
                if (i == 1) {
                    try {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.net.Uri");
                        Uri uri = (Uri) obj;
                        if (!Intrinsics.areEqual("log_event", uri.getHost())) {
                            return;
                        }
                        String queryParameter2 = uri.getQueryParameter("category");
                        String queryParameter3 = uri.getQueryParameter("tag");
                        String queryParameter4 = uri.getQueryParameter("label");
                        long j2 = 0;
                        try {
                            queryParameter = uri.getQueryParameter("value");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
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
                            CatcherTrace.reportThrowable(e2, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        String queryParameter6 = uri.getQueryParameter(MiPushMessage.KEY_EXTRA);
                        if (!StringUtils.isEmpty(queryParameter6)) {
                            try {
                                jSONObject = new JSONObject(queryParameter6);
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            Lazy lazy = SifLog.LIZ;
                            C1541980q7V c1541980q7V = new C1541980q7V();
                            c1541980q7V.LIZ = queryParameter3;
                            c1541980q7V.LIZIZ = queryParameter4;
                            c1541980q7V.LIZJ = j;
                            c1541980q7V.LIZLLL = j2;
                            c1541980q7V.LIZJ(jSONObject);
                            c1541980q7V.LJI = queryParameter2;
                            c1541980q7V.LJ();
                        } else {
                            jSONObject = null;
                            Lazy lazy2 = SifLog.LIZ;
                            C1541980q7V c1541980q7V2 = new C1541980q7V();
                            c1541980q7V2.LIZ = queryParameter3;
                            c1541980q7V2.LIZIZ = queryParameter4;
                            c1541980q7V2.LIZJ = j;
                            c1541980q7V2.LIZLLL = j2;
                            c1541980q7V2.LIZJ(jSONObject);
                            c1541980q7V2.LJI = queryParameter2;
                            c1541980q7V2.LJ();
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "hms", "java/lang/Exception", ProfileManager.VERSION);
                        return;
                    }
                }
                if (message.what == 2) {
                    Object obj2 = message.obj;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.net.Uri");
                    Uri uri2 = (Uri) obj2;
                    String queryParameter7 = uri2.getQueryParameter("event");
                    if (queryParameter7 == null) {
                        queryParameter7 = "";
                    }
                    JSONObject jSONObject2 = new JSONObject(uri2.getQueryParameter("params"));
                    Lazy lazy3 = SifLog.LIZ;
                    C1541980q7V c1541980q7V3 = new C1541980q7V();
                    c1541980q7V3.LJFF = queryParameter7;
                    c1541980q7V3.LIZJ(jSONObject2);
                    c1541980q7V3.LJFF(false);
                }
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        BulletWebChromeClient bulletWebChromeClient = this.g;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onProgressChanged(webView, i);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "opro2cha1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onProgressChanged(webView, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        BulletWebChromeClient bulletWebChromeClient = this.g;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onReceivedTitle(webView, str);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "orec3tit", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onReceivedTitle(webView, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        BulletWebChromeClient bulletWebChromeClient = this.g;
        if (bulletWebChromeClient != null) {
            try {
                bulletWebChromeClient.onShowCustomView(view, customViewCallback);
                return;
            } catch (YieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "oscusv", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            }
        }
        super.onShowCustomView(view, customViewCallback);
    }

    public C1544710qBu(ContextProviderFactory contextProviderFactory, Activity activity) {
        BulletWebChromeClient bulletWebChromeClientLJI;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = contextProviderFactory;
        this.b = activity;
        this.c = true;
        this.d = (Context) contextProviderFactory.provideInstance(Context.class);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "SifCommonWebChromeDelegate_<init>_mHandler");
        this.f = weakHandler;
        InterfaceC1543700qAH interfaceC1543700qAH = (InterfaceC1543700qAH) contextProviderFactory.provideInstance(InterfaceC1543700qAH.class);
        if (interfaceC1543700qAH != null) {
            bulletWebChromeClientLJI = interfaceC1543700qAH.LJI();
        } else {
            bulletWebChromeClientLJI = null;
        }
        this.g = bulletWebChromeClientLJI;
    }

    public final void LJIIIZ(final String str, final GeolocationPermissions.Callback callback) {
        AlertDialog alertDialog;
        if (!StringUtils.isEmpty(str) && callback != null) {
            try {
                if (this.d == null) {
                    LJIIIIZZ(callback, str);
                    return;
                }
                WeakReference<AlertDialog> weakReference = this.e;
                if (weakReference != null && (alertDialog = weakReference.get()) != null && alertDialog.isShowing()) {
                    alertDialog.dismiss();
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this.d);
                builder.setTitle(R.string.__res_0x7f1183ba);
                builder.setMessage(this.d.getString(R.string.__res_0x7f1183b9, str));
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: X.0qC0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        GeolocationPermissions.Callback callback2 = callback;
                        String str2 = str;
                        if (i != -2) {
                            if (i == -1) {
                                C1544710qBu.LJII(callback2, str2, true, true);
                                dialogInterface.dismiss();
                                return;
                            }
                            return;
                        }
                        C1544710qBu.LJII(callback2, str2, false, false);
                        dialogInterface.dismiss();
                    }
                };
                builder.setNegativeButton(R.string.__res_0x7f1183b8, onClickListener);
                builder.setPositiveButton(R.string.__res_0x7f1183b7, onClickListener);
                builder.setCancelable(false);
                this.e = new WeakReference<>(builder.show());
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "com_bytedance_android_sif_initializer_web_SifCommonWebChromeDelegate__onGeolocationPermissionsShowPrompt$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
        Object[] objArr = {str, callback};
        if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
            extraInfo.setHashTokenValue(-1882192065);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100003, "com/bytedance/android/sif/initializer/web/SifCommonWebChromeDelegate", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            LJIIIZ(str, callback);
        } else {
            WebLancet.reportMonitor(str);
            LJIIIZ(str, callback);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        InterfaceC1544750qBy interfaceC1544750qBy = C1542390q8A.LIZ.LIZ().LJIIIIZZ;
        if (interfaceC1544750qBy != null) {
            interfaceC1544750qBy.LIZ((Context) this.a.provideInstance(Context.class), uploadMsg, acceptType, "");
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate
    public final void openFileChooser(ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        InterfaceC1544750qBy interfaceC1544750qBy = C1542390q8A.LIZ.LIZ().LJIIIIZZ;
        if (interfaceC1544750qBy != null) {
            interfaceC1544750qBy.LIZ((Context) this.a.provideInstance(Context.class), uploadMsg, acceptType, capture);
        }
    }

    @Override // android.webkit.WebChromeClient
    @Deprecated(message = "Deprecated in Java")
    public final void onConsoleMessage(String str, int i, String str2) {
        Message messageObtainMessage;
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "bytedance://", false, 2, null) && !TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                String host = uri.getHost();
                if (!Intrinsics.areEqual("log_event", host) && !Intrinsics.areEqual("log_event_v3", host)) {
                    return;
                }
                if (Intrinsics.areEqual(host, "log_event")) {
                    messageObtainMessage = this.f.obtainMessage(1);
                } else if (Intrinsics.areEqual(host, "log_event_v3")) {
                    messageObtainMessage = this.f.obtainMessage(2);
                } else {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "when (host) {\n          …          }\n            }");
                messageObtainMessage.obj = uri;
                this.f.sendMessage(messageObtainMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate", "rloce", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[DONT_GENERATE, PHI: r7
      0x005f: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:17:0x004a, B:26:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onShowFileChooser(android.webkit.WebView r9, android.webkit.ValueCallback r10, android.webkit.WebChromeClient.FileChooserParams r11) {
        /*
            r8 = this;
            java.lang.String r6 = r9.getUrl()
            java.lang.Class<X.0qBu> r0 = X.C1544710qBu.class
            java.lang.String r2 = r0.getName()
            com.bytedance.timon.douyin.IUITrackerService r5 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L1b
            java.lang.String r1 = "webview"
            java.lang.String r0 = "inputTypeFile"
            r5.collectJSBInfo(r6, r1, r0, r2)
        L1b:
            r7 = 0
            if (r11 == 0) goto L59
            android.app.Activity r2 = r8.b     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            boolean r0 = r2 instanceof androidx.appcompat.app.AppCompatActivity     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            if (r0 == 0) goto L59
            androidx.appcompat.app.AppCompatActivity r2 = (androidx.appcompat.app.AppCompatActivity) r2     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            if (r2 == 0) goto L59
            X.0q8A r0 = X.C1542390q8A.LIZ     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            com.bytedance.android.sif.initializer.SifBuilder r0 = r0.LIZ()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            X.0qBy r1 = r0.LJIIIIZZ     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            if (r1 == 0) goto L58
            java.lang.String[] r0 = r11.getAcceptTypes()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            r1.LIZIZ(r2, r10, r0)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L4d
            goto L58
        L3a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.sif.ini2.web.SifCommonWebChromeDelegate"
            java.lang.String r2 = "com_bytedance_android_sif_initializer_web_SifCommonWebChromeDelegate_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4d
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L62
            goto L5f
        L4d:
            r1 = move-exception
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L57
            r5.removeJSBInfo()
        L57:
            throw r1
        L58:
            r7 = 1
        L59:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L62
        L5f:
            r5.removeJSBInfo()
        L62:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544710qBu.onShowFileChooser(android.webkit.WebView, android.webkit.ValueCallback, android.webkit.WebChromeClient$FileChooserParams):boolean");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (isEnablePopup(str)) {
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
        if (isEnablePopup(str)) {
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
        if (isEnablePopup(str)) {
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
        if (isEnablePopup(str)) {
            return false;
        }
        if (jsPromptResult != null) {
            jsPromptResult.cancel();
            return true;
        }
        return true;
    }
}
