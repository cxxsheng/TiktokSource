package com.bytedance.android.annie.card.web;

import X.C1429930nCm;
import X.C1439530nSG;
import X.C1482200oZ5;
import X.C1482800oa3;
import X.C1483000oaN;
import X.C1483390ob0;
import X.C1486200ofX;
import X.C1517410pTs;
import X.C1526070phq;
import X.C1537880q0t;
import X.C1537960q11;
import X.C1538010q16;
import X.C1538060q1B;
import X.C1538070q1C;
import X.C1538120q1H;
import X.C1538190q1O;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1781430wLi;
import X.C18N3;
import X.C18N5;
import X.C18N8;
import X.C1GBA;
import X.C2332401GBn;
import X.C2399231IpK;
import X.C817950Vw6;
import X.C822850W9o;
import X.InterfaceC1423030n1e;
import X.InterfaceC1483590obK;
import X.InterfaceC1537800q0l;
import X.InterfaceC1538090q1E;
import X.InterfaceC712802jb;
import X.InterfaceC839020Woz;
import X.InterfaceC839070Wp4;
import Y.AOSubscribeS24S2100000_12;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.card.AnnieCard$getBaseLifecycle$1;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.card.web.resource.WebResourceProvider;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridge2IESSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.services.IPiaLifeCycleService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WebComponent extends BaseHybridComponent implements HybridFragment.ILifeCycleListener {
    public static final Lazy<Boolean> y;
    public final Context a;
    public CardParamVoNew b;
    public final InterfaceC1538090q1E c;
    public final InterfaceC1483590obK d;
    public final C1538380q1h e;
    public final C1538070q1C f;
    public final JSBridgeManager g;
    public final C1537880q0t h;
    public final AnnieWebChromeClient i;
    public boolean j;
    public boolean k;
    public final CopyOnWriteArrayList<C1538060q1B> l;

    /* renamed from: m, reason: collision with root package name */
    public IHybridComponent.IOnScrollChangeListener f5262m;
    public boolean n;
    public String o;
    public volatile Map<String, Object> p;
    public final Object q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5263t;
    public final Lazy u;
    public Map<String, ? extends Object> v;
    public InjectDataHolder w;
    public final C822850W9o x;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void close() {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final boolean isAnnieXComponent() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
    public final void onActivityResult(int i, int i2, Intent intent) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void reloadTemplate(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void updateScreenMetrics(int i, int i2) {
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final JSBridgeManager getJSBridgeManger() {
        return this.g;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final View getView() {
        return this.f;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final IHybridComponent.HybridType hybridType() {
        return IHybridComponent.HybridType.H5;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean canGoBack() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(this.f);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final String getBizKey() {
        return this.e.getBizKey();
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void goBack() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(this.f);
    }

    public final WebResourceProvider LJ() {
        return (WebResourceProvider) this.u.getValue();
    }

    public final String getUrl() {
        CardParamVoNew cardParamVoNew = this.b;
        if (cardParamVoNew != null) {
            return cardParamVoNew.getUrl();
        }
        return null;
    }

    public final class AnnieWebChromeClient extends WebChromeClient {
        public final C1781430wLi LIZ;

        @Override // android.webkit.WebChromeClient
        public final Bitmap getDefaultVideoPoster() {
            CardParamVoNew cardParamVoNew = WebComponent.this.b;
            if (cardParamVoNew != null && cardParamVoNew.LJJJJ()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.RGB_565);
            }
            return super.getDefaultVideoPoster();
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsHidePrompt() {
            super.onGeolocationPermissionsHidePrompt();
            Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
            while (it.hasNext()) {
                it.next().LJIILIIL();
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onHideCustomView() {
            super.onHideCustomView();
            Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
            while (it.hasNext()) {
                it.next().LJIILLIIL();
            }
        }

        public AnnieWebChromeClient() {
            FragmentActivity fragmentActivity;
            Context context = WebComponent.this.a;
            if ((context instanceof AppCompatActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                C1781430wLi c1781430wLi = new C1781430wLi();
                Context context2 = WebComponent.this.a;
                Intrinsics.checkNotNullParameter(context2, "context");
                c1781430wLi.c = context2;
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(c1781430wLi, "web_view_upload_file");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.LIZ = c1781430wLi;
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
            Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
            while (it.hasNext()) {
                it.next().LJIJ(webView, i);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
            while (it.hasNext()) {
                it.next().LJIL(str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            super.onShowCustomView(view, customViewCallback);
            Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
            while (it.hasNext()) {
                it.next().LJJI(view, customViewCallback);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
            Object[] objArr = {str, callback};
            if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
                extraInfo.setHashTokenValue(-1813913841);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100003, "com/bytedance/android/annie/card/web/WebComponent$AnnieWebChromeClient", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
            if (!NetWorkMonitorGlobalConfig.isReady()) {
                super.onGeolocationPermissionsShowPrompt(str, callback);
                Iterator<C1538060q1B> it = WebComponent.this.l.iterator();
                while (it.hasNext()) {
                    it.next().LJIILJJIL(str, callback);
                }
                return;
            }
            WebLancet.reportMonitor(str);
            super.onGeolocationPermissionsShowPrompt(str, callback);
            Iterator<C1538060q1B> it2 = WebComponent.this.l.iterator();
            while (it2.hasNext()) {
                it2.next().LJIILJJIL(str, callback);
            }
        }

        public final void LIZ(ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            C1781430wLi c1781430wLi;
            boolean z;
            Uri uriFromFile;
            if (fileChooserParams != null && (c1781430wLi = this.LIZ) != null) {
                ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(valueCallback, (ValueCallback<Uri[]>) 25);
                String[] acceptTypes = fileChooserParams.getAcceptTypes();
                boolean zIsCaptureEnabled = fileChooserParams.isCaptureEnabled();
                if (fileChooserParams.getMode() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c1781430wLi.e = aLambdaS915S0100000_31;
                if (acceptTypes != null) {
                    Context context = null;
                    if (zIsCaptureEnabled) {
                        for (String str : acceptTypes) {
                            if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
                                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                                Context context2 = c1781430wLi.c;
                                if (context2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                                    context2 = null;
                                }
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, Environment.DIRECTORY_DCIM);
                                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null) {
                                    Context context3 = c1781430wLi.c;
                                    if (context3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mContext");
                                        context3 = null;
                                    }
                                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context3), Environment.DIRECTORY_DCIM);
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath());
                                String str2 = File.separator;
                                sb.append(str2);
                                sb.append("browser-photos");
                                File file = new File(StringBuilderCache.release(sb));
                                file.mkdirs();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(file.getAbsolutePath());
                                sb2.append(str2);
                                sb2.append(System.currentTimeMillis());
                                sb2.append(".jpg");
                                String strRelease = StringBuilderCache.release(sb2);
                                c1781430wLi.f = strRelease;
                                Context context4 = c1781430wLi.c;
                                if (context4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mContext");
                                } else {
                                    context = context4;
                                }
                                File file2 = new File(strRelease);
                                if (context != null && Build.VERSION.SDK_INT >= 24 && context.getApplicationInfo().targetSdkVersion >= 24) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(context.getPackageName());
                                    sb3.append(".fileprovider");
                                    uriFromFile = FileProvider.getUriForFile(context, StringBuilderCache.release(sb3), file2);
                                    Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                FilePr…der\", file)\n            }");
                                } else {
                                    uriFromFile = Uri.fromFile(file2);
                                    Intrinsics.checkNotNullExpressionValue(uriFromFile, "{\n                Uri.fromFile(file)\n            }");
                                }
                                intent.putExtra("output", uriFromFile);
                                c1781430wLi.wV("android.permission.CAMERA", R.string.__res_0x7f113a57, intent, R.string.__res_0x7f113a53, c1781430wLi.uV(true, false, false, z));
                                return;
                            }
                            if (StringsKt__StringsJVMKt.startsWith$default(str, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                                c1781430wLi.wV("android.permission.CAMERA", R.string.__res_0x7f113a58, new Intent("android.media.action.VIDEO_CAPTURE"), R.string.__res_0x7f113a54, c1781430wLi.uV(false, true, false, z));
                                return;
                            } else {
                                if (StringsKt__StringsJVMKt.startsWith$default(str, "audio", false, 2, null)) {
                                    c1781430wLi.wV("android.permission.RECORD_AUDIO", R.string.__res_0x7f113a56, new Intent("android.provider.MediaStore.RECORD_SOUND"), R.string.__res_0x7f113a52, c1781430wLi.uV(false, false, true, z));
                                    return;
                                }
                            }
                        }
                    } else {
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = false;
                        for (String str3 : acceptTypes) {
                            if (StringsKt__StringsJVMKt.startsWith$default(str3, "image", false, 2, null)) {
                                z2 = true;
                            } else if (StringsKt__StringsJVMKt.startsWith$default(str3, UGCMonitor.TYPE_VIDEO, false, 2, null)) {
                                z3 = true;
                            } else if (StringsKt__StringsJVMKt.startsWith$default(str3, "audio", false, 2, null)) {
                                z4 = true;
                            }
                        }
                        if (z2 || z3 || z4) {
                            c1781430wLi.xV(c1781430wLi.uV(z2, z3, z4, z));
                            return;
                        }
                    }
                }
                c1781430wLi.xV(c1781430wLi.uV(true, true, true, z));
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            String url = webView.getUrl();
            String name = AnnieWebChromeClient.class.getName();
            IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
            if (!TextUtils.isEmpty(url)) {
                iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
            }
            try {
                try {
                    LIZ(valueCallback, fileChooserParams);
                    if (!TextUtils.isEmpty(url)) {
                        iUITrackerServiceLIZ.removeJSBInfo();
                        return true;
                    }
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.WebComponent$AnnieWebChromeClient", "com_bytedance_android_annie_card_web_WebComponent$AnnieWebChromeClient_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                    if (!TextUtils.isEmpty(url)) {
                        iUITrackerServiceLIZ.removeJSBInfo();
                        return false;
                    }
                    return false;
                }
            } catch (Throwable th) {
                if (!TextUtils.isEmpty(url)) {
                    iUITrackerServiceLIZ.removeJSBInfo();
                }
                throw th;
            }
        }
    }

    static {
        new C1482200oZ5();
        y = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(21));
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final boolean isPopup() {
        PageType pageTypeLJJJJJ;
        CardParamVoNew cardParamVoNew = this.b;
        if (cardParamVoNew != null) {
            pageTypeLJJJJJ = cardParamVoNew.LJJJJJ();
        } else {
            pageTypeLJJJJJ = null;
        }
        if (pageTypeLJJJJJ == PageType.POPUP) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        if (StringsKt__StringsKt.isBlank(this.o)) {
            return;
        }
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===injectGlobalProps: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        this.f.evaluateJavascript(this.o, null);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void hide() throws JSONException {
        super.hide();
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===hide: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        sendJsEvent("viewDisappeared", new JSONObject());
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void show() throws JSONException {
        super.show();
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===show: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        sendJsEvent("viewAppeared", new JSONObject());
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void onPause() {
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onPause: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        Boolean value = y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-allowWebUseNetworkPaused>(...)");
        if (!value.booleanValue()) {
            this.f.getSettings().setBlockNetworkLoads(true);
        }
        HoneyCombV11Compat.pauseWebView(this.f);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void onResume() {
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===onResume: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        Boolean value = y.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-allowWebUseNetworkPaused>(...)");
        if (!value.booleanValue()) {
            this.f.getSettings().setBlockNetworkLoads(false);
        }
        HoneyCombV11Compat.resumeWebView(this.f);
    }

    public final InjectDataHolder LIZIZ() {
        String strLJIIJ;
        String strLIZIZ;
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===createInjectDataHolder: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        Iterator<C1538060q1B> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onBeforeCreateRenderData(this.f);
        }
        Iterator<C1538060q1B> it2 = this.l.iterator();
        while (it2.hasNext()) {
            it2.next().onBeforeInitialPropsInitialize();
        }
        String url2 = getUrl();
        CardParamVoNew cardParamVoNew = this.b;
        if (cardParamVoNew != null) {
            strLJIIJ = cardParamVoNew.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        Map<String, Object> mapObserveWith = observeWith(url2, strLJIIJ);
        GsonUtil.LIZ.getClass();
        String strLIZIZ2 = GsonUtil.LIZIZ(mapObserveWith);
        Iterator<C1538060q1B> it3 = this.l.iterator();
        while (it3.hasNext()) {
            it3.next().onInitialPropsInitialized();
        }
        Pair pair = new Pair(strLIZIZ2, mapObserveWith);
        String str = (String) pair.getFirst();
        Map map = (Map) pair.getSecond();
        Map<String, ? extends Object> map2 = this.v;
        if (map2 == null) {
            strLIZIZ = "{}";
        } else {
            GsonUtil gsonUtil = GsonUtil.LIZ;
            Intrinsics.checkNotNull(map2);
            gsonUtil.getClass();
            strLIZIZ = GsonUtil.LIZIZ(map2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("javascript:window.initialProps=");
        sb2.append(str);
        sb2.append(";window.injectInitData=");
        sb2.append(strLIZIZ);
        sb2.append(';');
        this.o = StringBuilderCache.release(sb2);
        Iterator<C1538060q1B> it4 = this.l.iterator();
        while (it4.hasNext()) {
            it4.next().onCreateRenderData(this.f, map.keySet());
        }
        return new InjectDataHolder(str, strLIZIZ);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void release() {
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===release: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        super.release();
        this.g.release();
        C1538070q1C c1538070q1C = this.f;
        if (c1538070q1C != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ttwebview:/*");
            sb2.append("live/business-end");
            sb2.append("*/;");
            c1538070q1C.evaluateJavascript(StringBuilderCache.release(sb2), null);
        }
        Iterator<C1538060q1B> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().LJJ(this.f);
        }
        this.f.destroy();
        WebResourceProvider webResourceProviderLJ = LJ();
        webResourceProviderLJ.b = true;
        C1538010q16 c1538010q16 = webResourceProviderLJ.a;
        if (c1538010q16.LIZJ) {
            String containerId = c1538010q16.LIZLLL;
            ResourceLoaderHelper resourceLoaderHelper = ResourceLoaderHelper.LIZ;
            Intrinsics.checkNotNullParameter(containerId, "containerId");
            ((InterfaceC1537800q0l) Annie.LJIIIZ(InterfaceC1537800q0l.class, "host")).closeSession(containerId);
        }
        C1537960q11.LIZ(webResourceProviderLJ);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, com.bytedance.android.annie.api.card.IHybridComponent
    public final void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.f5262m = l;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, X.InterfaceC1486820ogX
    public final void setRadius(float f) {
        C1538070q1C c1538070q1C = this.f;
        if ((c1538070q1C instanceof InterfaceC839070Wp4) && c1538070q1C != null) {
            c1538070q1C.setRadius(f);
        }
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void updateHybridParamsNew(CardParamVoNew params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.updateHybridParamsNew(params);
        this.b = params;
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent
    public final void registerLifecycleCallback(InterfaceC1538090q1E callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (callback instanceof C1538060q1B) {
            this.l.add(callback);
        } else {
            this.l.add(new C1538060q1B(callback));
        }
    }

    public static JsonObject LIZLLL(String str) {
        JsonObject jsonObject = new JsonObject();
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "queryParameterNames");
                for (String str2 : queryParameterNames) {
                    jsonObject.addProperty(str2, uri.getQueryParameter(str2));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.web35", "gqite", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return jsonObject;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        C1538420q1l c1538420q1l = this.e.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===updateGlobalProps: ");
        String url = getUrl();
        if (url == null) {
            url = "empty";
        }
        sb.append(url);
        sb.append("===");
        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb));
        this.f.evaluateJavascript(LJI(map, false, null), null);
    }

    public final Map<String, Object> LIZ(CardParamVoNew cardParamVoNew) {
        String strLJIIJ;
        C2399231IpK c2399231IpKLIZ;
        String strContainerId;
        int i;
        if (cardParamVoNew != null) {
            c2399231IpKLIZ = C1482200oZ5.LIZ(this.a, cardParamVoNew.LJIIJ(), cardParamVoNew.getUrl(), LIZLLL(cardParamVoNew.LJIIJ()), containerId(), this.e, this.n);
        } else {
            Context context = this.a;
            CardParamVoNew cardParamVoNew2 = this.b;
            String strLJIIJ2 = null;
            if (cardParamVoNew2 != null) {
                strLJIIJ = cardParamVoNew2.LJIIJ();
            } else {
                strLJIIJ = null;
            }
            String url = getUrl();
            CardParamVoNew cardParamVoNew3 = this.b;
            if (cardParamVoNew3 != null) {
                strLJIIJ2 = cardParamVoNew3.LJIIJ();
            }
            c2399231IpKLIZ = C1482200oZ5.LIZ(context, strLJIIJ, url, LIZLLL(strLJIIJ2), containerId(), this.e, this.n);
        }
        CardParamVoNew cardParamVoNew4 = this.b;
        if (cardParamVoNew4 == null || (strContainerId = cardParamVoNew4.LJJJI()) == null || (StringsKt__StringsKt.isBlank(strContainerId) && (strContainerId = containerId()) == null)) {
            strContainerId = containerId();
        }
        c2399231IpKLIZ.LLILZ(strContainerId);
        Bundle bundle = this.e.getBundle();
        if (bundle != null) {
            i = bundle.getInt("isPrerender");
        } else {
            i = 0;
        }
        c2399231IpKLIZ.LLJL(i);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(C1439530nSG.LIZIZ(c2399231IpKLIZ));
        AnnieEnv annieEnv = AnnieEnv.LIZ;
        String bizKey = getBizKey();
        annieEnv.getClass();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        ((InterfaceC1423030n1e) Annie.LJIIIZ(InterfaceC1423030n1e.class, bizKey)).LLFFF(linkedHashMap);
        return linkedHashMap;
    }

    public final Map<String, Object> LIZJ(boolean z, CardParamVoNew cardParamVoNew) {
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ(cardParamVoNew));
            this.p = linkedHashMap;
            return this.p;
        }
        if (this.p == null) {
            synchronized (this.q) {
                if (this.p == null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(LIZ(cardParamVoNew));
                    this.p = linkedHashMap2;
                }
            }
        }
        return this.p;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x01b1 A[LOOP:2: B:80:0x01ab->B:82:0x01b1, LOOP_END] */
    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void load(java.lang.String r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.WebComponent.load(java.lang.String, java.util.Map):void");
    }

    public final String LJI(Map<String, ? extends Object> map, boolean z, CardParamVoNew cardParamVoNew) {
        String strLIZIZ;
        Map<String, Object> mapLIZJ = LIZJ(z, cardParamVoNew);
        if (mapLIZJ != null) {
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.putAll(map);
            }
            map2.put(BuiltinFetcher.BUILTIN_DIR, Boolean.valueOf(this.n));
            mapLIZJ.putAll(map2);
        }
        Map<String, Object> mapLIZJ2 = LIZJ(false, null);
        String str = "{}";
        if (mapLIZJ2 != null) {
            try {
                GsonUtil.LIZ.getClass();
                strLIZIZ = GsonUtil.LIZIZ(mapLIZJ2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.web35", "refglpro7jsp", "java/lang/Exception", ProfileManager.VERSION);
                List<C18N8> list = C18N3.LIZ;
                C18N3.LIZ(new C18N5("GlobalProps", LogLevel.ERROR, e, null, 8), true);
                strLIZIZ = "{}";
            }
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
        }
        InjectDataHolder injectDataHolder = this.w;
        if (injectDataHolder != null) {
            injectDataHolder.LIZ = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.__globalProps=");
        sb.append(str);
        sb.append(';');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.annie.card.base.BaseHybridComponent, X.InterfaceC1486820ogX
    public final void setRadius(float f, float f2, float f3, float f4) {
        C1538070q1C c1538070q1C = this.f;
        if ((c1538070q1C instanceof InterfaceC839070Wp4) && c1538070q1C != null) {
            c1538070q1C.setRadius(f, f2, f3, f4);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0q0t] */
    public WebComponent(Context mContext, CardParamVoNew cardParamVoNew, AnnieCard$getBaseLifecycle$1 mInitializeLifecycle, C1483390ob0 monitorProvider, C1538380q1h mAnnieContext) throws JSONException {
        String strLJIIJ;
        C822850W9o c822850W9o;
        int i;
        boolean z;
        HybridFragment hybridFragment;
        C1483000oaN c1483000oaN;
        C1483000oaN c1483000oaN2;
        IPiaLifeCycleService iPiaLifeCycleServiceLIZ;
        C2332401GBn c2332401GBnLIZIZ;
        super(mAnnieContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mInitializeLifecycle, "mInitializeLifecycle");
        Intrinsics.checkNotNullParameter(monitorProvider, "monitorProvider");
        Intrinsics.checkNotNullParameter(mAnnieContext, "mAnnieContext");
        this.a = mContext;
        this.b = cardParamVoNew;
        this.c = mInitializeLifecycle;
        this.d = monitorProvider;
        this.e = mAnnieContext;
        this.g = new JSBridgeManager(mAnnieContext);
        this.h = new C817950Vw6() { // from class: X.0q0t
            @Override // X.C817950Vw6, android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView webView, String str) {
                super.onPageCommitVisible(webView, str);
                C1538070q1C c1538070q1C = this.LIZIZ.f;
                if ((c1538070q1C instanceof C0W76) && c1538070q1C != null) {
                    c1538070q1C.setPageCommitVisibleUrl(str);
                }
            }

            @Override // X.C817950Vw6, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LJFF(this, webView, str);
                }
                if (LJFF(this, webView, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.car.web.web49", "com_bytedance_android_annie_card_web_WebComponent$AnnieWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            public final boolean LIZLLL(WebView webView, String str) {
                Uri uri;
                String scheme;
                C1538070q1C c1538070q1C = this.LIZIZ.f;
                if ((c1538070q1C instanceof InterfaceC1538250q1U) && c1538070q1C != null) {
                    c1538070q1C.LIZIZ(str);
                }
                if (super.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                if (str == null || StringsKt__StringsKt.isBlank(str)) {
                    return false;
                }
                try {
                    uri = Uri.parse(str);
                    scheme = uri.getScheme();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.web49", "com_bytedance_android_annie_card_web_WebComponent$AnnieWebViewClient__shouldOverrideUrlLoading$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (scheme != null && !StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null)) {
                    return C839040Wp1.LIZ.LJLJL(this.LIZIZ.a, uri, null, null);
                }
                String scheme2 = uri.getScheme();
                if (scheme2 != null && StringsKt__StringsJVMKt.startsWith$default(scheme2, "http", false, 2, null)) {
                    this.LIZIZ.LJ().e = str;
                    return false;
                }
                return false;
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return null;
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                interceptContextOnShouldInterceptRequestUrl.getWebView();
                interceptContextOnShouldInterceptRequestUrl.getRequest();
                return null;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                Bundle bundle;
                Long lValueOf;
                if (this.LIZIZ.j) {
                    if (webView != null) {
                        webView.clearHistory();
                    }
                    this.LIZIZ.j = false;
                }
                if (Build.VERSION.SDK_INT <= 28) {
                    this.LIZIZ.LJFF();
                }
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                    super.onPageFinished(webView, str);
                }
                if (C1482800oa3.LIZIZ().LIZ.LIZ && (bundle = this.LIZIZ.e.getBundle()) != null && (lValueOf = Long.valueOf(bundle.getLong("open_time"))) != null) {
                    C1538420q1l c1538420q1l = this.LIZIZ.e.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("===onPageFinished====full_time: ");
                    sb.append(System.currentTimeMillis() - lValueOf.longValue());
                    c1538420q1l.LJ("livesdk_live_container_timing", StringBuilderCache.release(sb));
                }
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().onPageFinished(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return LIZJ(webView, webResourceRequest);
                }
                InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequest.getResponse();
                }
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                    throw interceptContextOnShouldInterceptRequest.getException();
                }
                return LIZJ(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
            }

            /* JADX WARN: Removed duplicated region for block: B:109:0x0236  */
            /* JADX WARN: Removed duplicated region for block: B:114:0x025d  */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0276  */
            /* JADX WARN: Removed duplicated region for block: B:138:0x02f3  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x031a  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00f7  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x01f7  */
            /* JADX WARN: Removed duplicated region for block: B:97:0x0208  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.webkit.WebResourceResponse LIZJ(android.webkit.WebView r26, final android.webkit.WebResourceRequest r27) {
                /*
                    Method dump skipped, instructions count: 1063
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1537880q0t.LIZJ(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
            }

            @Override // android.webkit.WebViewClient
            public final void doUpdateVisitedHistory(WebView webView, String str, boolean z2) {
                super.doUpdateVisitedHistory(webView, str, z2);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            public static boolean LJ(C1537880q0t c1537880q0t, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                    return c1537880q0t.LIZLLL(webView, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                return c1537880q0t.LIZLLL(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                C1538420q1l c1538420q1l = this.LIZIZ.e.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedSslError: ");
                sb.append(sslError);
                C1538420q1l.LIZIZ(c1538420q1l, "WebComponent", "on_received_error", StringBuilderCache.release(sb));
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().LJIJJLI();
                }
            }

            public static boolean LJFF(C1537880q0t c1537880q0t, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return LJ(c1537880q0t, webView, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1537880q0t.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c1537880q0t.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                return LJ(c1537880q0t, webView, str);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageStarted(webView, str, bitmap);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                    super.onPageStarted(webView, str, bitmap);
                }
                C1538070q1C c1538070q1C = this.LIZIZ.f;
                if ((c1538070q1C instanceof C0W76) && c1538070q1C != null) {
                    c1538070q1C.setPageStartUrl(str);
                }
                this.LIZIZ.LJFF();
                if ((webView instanceof InterfaceC822820W9l) && str != null) {
                    ((InterfaceC822820W9l) webView).setSafeUrl(str);
                }
                WebComponent webComponent = this.LIZIZ;
                Iterator<C1538060q1B> it = webComponent.l.iterator();
                while (it.hasNext()) {
                    it.next().LJ(webView, str, bitmap, webComponent.n);
                }
                this.LIZIZ.n = false;
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                Uri url;
                Integer numValueOf;
                C1538420q1l c1538420q1l = this.LIZIZ.e.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError: request:");
                CharSequence description = null;
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
                sb.append(url);
                sb.append(", error:");
                if (webResourceError != null) {
                    numValueOf = Integer.valueOf(webResourceError.getErrorCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(':');
                if (webResourceError != null) {
                    description = webResourceError.getDescription();
                }
                sb.append((Object) description);
                C1538420q1l.LIZIZ(c1538420q1l, "WebComponent", "on_received_error", StringBuilderCache.release(sb));
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().LJIJI(webView, webResourceRequest, webResourceError);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                Uri url;
                Integer numValueOf;
                C1538420q1l c1538420q1l = this.LIZIZ.e.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedHttpError: request:");
                InputStream data = null;
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
                sb.append(url);
                sb.append(", error:");
                if (webResourceResponse != null) {
                    numValueOf = Integer.valueOf(webResourceResponse.getStatusCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(':');
                if (webResourceResponse != null) {
                    data = webResourceResponse.getData();
                }
                sb.append(data);
                C1538420q1l.LIZIZ(c1538420q1l, "WebComponent", "on_received_error", StringBuilderCache.release(sb));
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().LJIJJ(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i2, String str, String str2) {
                C1538420q1l c1538420q1l = this.LIZIZ.e.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError: failingUrl:");
                sb.append(str2);
                sb.append(", error:");
                sb.append(i2);
                sb.append(':');
                sb.append(str);
                C1538420q1l.LIZIZ(c1538420q1l, "WebComponent", "on_received_error", StringBuilderCache.release(sb));
                super.onReceivedError(webView, i2, str, str2);
                Iterator<C1538060q1B> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(webView, str2, str);
                }
            }
        };
        this.i = new AnnieWebChromeClient();
        this.j = true;
        this.k = true;
        this.l = new CopyOnWriteArrayList<>();
        this.o = "";
        this.q = new Object();
        new AtomicBoolean(false);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 17));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(22));
        this.f5263t = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 15));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 16));
        C1538420q1l c1538420q1l = mAnnieContext.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===init start: ");
        String url = getUrl();
        sb.append(url == null ? "empty" : url);
        sb.append("===");
        c1538420q1l.LJFF("WebComponent", "init_component", StringBuilderCache.release(sb));
        registerLifecycleCallback(mInitializeLifecycle);
        Iterator<InterfaceC1538090q1E> it = monitorProvider.LIZJ().iterator();
        while (it.hasNext()) {
            registerLifecycleCallback(it.next());
        }
        C1GBA c1gba = C1538120q1H.LIZ;
        CardParamVoNew cardParamVoNew2 = this.b;
        if (cardParamVoNew2 != null) {
            strLJIIJ = cardParamVoNew2.LJIIJ();
        } else {
            strLJIIJ = null;
        }
        String url2 = getUrl();
        C1538380q1h annieContext = this.e;
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        if (url2 != null && C1538120q1H.LIZ(url2, annieContext) && (iPiaLifeCycleServiceLIZ = C1526070phq.LIZ()) != null && (c2332401GBnLIZIZ = iPiaLifeCycleServiceLIZ.LIZIZ(new C1538190q1O(strLJIIJ, url2), "annie")) != null) {
            c822850W9o = new C822850W9o(c2332401GBnLIZIZ);
            registerLifecycleCallback(c822850W9o);
        } else {
            c822850W9o = null;
        }
        this.x = c822850W9o;
        Context context = this.a;
        CardParamVoNew cardParamVoNew3 = this.b;
        Intrinsics.checkNotNull(cardParamVoNew3);
        final C1538070q1C c1538070q1C = new C1538070q1C(context, cardParamVoNew3, this.l);
        c1538070q1C.setEnableSafeAuth(AnnieConfigSettingKeys.ENABLE_SAFE_WEB_JSB_AUTH.LIZ());
        c1538070q1C.setOnScrollChangeListener(new InterfaceC839020Woz() { // from class: X.0q1L
            @Override // X.InterfaceC839020Woz
            public final void LIZ(int i2, int i3, int i4, int i5) {
                WebComponent webComponent = this.LIZ;
                IHybridComponent.IOnScrollChangeListener iOnScrollChangeListener = webComponent.f5262m;
                if (iOnScrollChangeListener != null) {
                    iOnScrollChangeListener.onScrollChange(webComponent, i2, i3, i4, i5);
                }
            }
        });
        c1538070q1C.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060382));
        CardParamVoNew cardParamVoNew4 = this.b;
        final Context context2 = this.a;
        String bizKey = getBizKey();
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        c1538070q1C.setScrollBarStyle(0);
        c1538070q1C.setVerticalScrollBarEnabled(false);
        c1538070q1C.setHorizontalScrollBarEnabled(false);
        c1538070q1C.getSettings().setMixedContentMode(2);
        if (cardParamVoNew4 != null && cardParamVoNew4.LJJJJI()) {
            c1538070q1C.getSettings().setCacheMode(2);
        } else {
            WebSettings settings = c1538070q1C.getSettings();
            if (cardParamVoNew4 != null && cardParamVoNew4.LJJIJIL()) {
                i = 1;
            } else {
                i = -1;
            }
            settings.setCacheMode(i);
        }
        c1538070q1C.setDownloadListener(new DownloadListener() { // from class: X.0Wp5
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                Activity activity;
                Context context3 = context2;
                if ((context3 instanceof Activity) && (activity = (Activity) context3) != null) {
                    ((InterfaceC839010Woy) Annie.LJIIIZ(InterfaceC839010Woy.class, "host")).LJJIJLIJ(activity, c1538070q1C, str, str2, str3, str4, j);
                }
            }
        });
        c1538070q1C.getSettings().setMixedContentMode(2);
        try {
            c1538070q1C.getSettings().setJavaScriptEnabled(true);
            c1538070q1C.getSettings().setSupportZoom(true);
            c1538070q1C.getSettings().setTextZoom(100);
            c1538070q1C.getSettings().setBuiltInZoomControls(true);
            HoneyCombV11Compat.setDisplayZoomControl(c1538070q1C.getSettings(), false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.car.web.ba.web12", "seupwev", "java/lang/Exception", ProfileManager.VERSION);
        }
        c1538070q1C.getSettings().setLoadWithOverviewMode(true);
        c1538070q1C.getSettings().setUseWideViewPort(true);
        c1538070q1C.getSettings().setDomStorageEnabled(true);
        WebSettings settings2 = c1538070q1C.getSettings();
        ConcurrentHashMap<String, AnnieBizConfig> concurrentHashMap = C1482800oa3.LIZJ;
        AnnieBizConfig annieBizConfig = concurrentHashMap.get(bizKey);
        if (annieBizConfig != null && (c1483000oaN2 = annieBizConfig.LIZ) != null) {
            z = c1483000oaN2.LIZ;
        } else {
            z = false;
        }
        settings2.setAllowFileAccess(z);
        JellyBeanMR1V17Compat.setMediaPlaybackRequiresUserGesture(c1538070q1C.getSettings(), false);
        LollipopV21Compat.setAcceptThirdPartyCookies(c1538070q1C, true);
        LollipopV21Compat.setMixedContentMode(c1538070q1C.getSettings(), 2);
        AnnieBizConfig annieBizConfig2 = concurrentHashMap.get(bizKey);
        if (annieBizConfig2 != null && (c1483000oaN = annieBizConfig2.LIZ) != null && !c1483000oaN.LIZIZ) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1538070q1C, null);
            c1538070q1C.setLongClickable(false);
        } else {
            c1538070q1C.setLongClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(c1538070q1C, new View.OnLongClickListener() { // from class: X.0WD0
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view);
                    }
                    OperateMonitor.onLongClick(view, C0WD0.class.getName());
                    return LIZ(this, view);
                }

                public static boolean LIZ(C0WD0 c0wd0, final View view) {
                    final String extra;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",3,");
                            sb2.append(c0wd0.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ann.car.web.ba.WebSettingManager$processLongClick$1", "com_bytedance_android_annie_card_web_base_WebSettingManager$processLongClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    c0wd0.getClass();
                    boolean z2 = false;
                    if (view instanceof WebView) {
                        try {
                            WebView.HitTestResult hitTestResult = ((WebView) view).getHitTestResult();
                            Intrinsics.checkNotNullExpressionValue(hitTestResult, "it.hitTestResult");
                            if (((WebView) view).getSettings() != null && ((hitTestResult.getType() == 5 || hitTestResult.getType() == 8) && (extra = hitTestResult.getExtra()) != null && ((WebView) view).getContext() != null && C1486200ofX.LJFF(extra))) {
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(((WebView) view).getContext()).setTitle(extra).setItems(new String[]{((WebView) view).getContext().getString(R.string.__res_0x7f110605)}, new DialogInterface.OnClickListener() { // from class: X.0KtT
                                    @Override // android.content.DialogInterface.OnClickListener
                                    public final void onClick(DialogInterface dialogInterface, int i2) {
                                        final Context context3 = view.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context3, "it.context");
                                        final String str = extra;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context3).getAbsolutePath());
                                        sb3.append("/webview/");
                                        final String strRelease = StringBuilderCache.release(sb3);
                                        DownloadTask downloadTaskWith = BaseDownloader.with(context3);
                                        downloadTaskWith.url(str);
                                        downloadTaskWith.name("long_click_img.tmp");
                                        downloadTaskWith.savePath(strRelease);
                                        downloadTaskWith.monitorScene("annie_web_img");
                                        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0KtS
                                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                            public final void onSuccessed(DownloadInfo downloadInfo) {
                                                if (downloadInfo != null && downloadInfo.getTargetFilePath() != null) {
                                                    if (TextUtils.isEmpty(downloadInfo.getTargetFilePath())) {
                                                        C1423610n2a.LIZIZ(context3);
                                                        return;
                                                    }
                                                    Context context4 = context3;
                                                    String str2 = str;
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append(strRelease);
                                                    sb4.append("long_click_img.tmp");
                                                    String strRelease2 = StringBuilderCache.release(sb4);
                                                    if (context4 == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(strRelease2)) {
                                                        return;
                                                    }
                                                    Observable.create(new AOSubscribeS24S2100000_12(context4, str2, strRelease2, 3)).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe();
                                                }
                                            }

                                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                                C1423610n2a.LIZIZ(context3);
                                            }
                                        });
                                        downloadTaskWith.download();
                                    }
                                }));
                                z2 = true;
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.ann.car.web.ba.WebSettingManager$processLongClick$1", "com_bytedance_android_annie_card_web_base_WebSettingManager$processLongClick$1__onLongClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
        }
        CookieManager.getInstance().setAcceptCookie(true);
        Context context3 = c1538070q1C.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "webView.context");
        String strLJ = C1486200ofX.LJ(context3, c1538070q1C);
        strLJ = TextUtils.isEmpty(strLJ) ? strLJ : C1486200ofX.LIZIZ(new StringBuilder(strLJ));
        if (strLJ != null) {
            GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(c1538070q1C.getSettings(), strLJ);
        }
        C1538420q1l c1538420q1l2 = this.e.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("===createWebView: ");
        String url3 = getUrl();
        sb2.append(url3 == null ? "empty" : url3);
        sb2.append("===");
        c1538420q1l2.LJFF("WebComponent", "create_component_view", StringBuilderCache.release(sb2));
        this.f = c1538070q1C;
        GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(c1538070q1C, this.h);
        c1538070q1C.setWebChromeClient(this.i);
        Iterator<C1538060q1B> it2 = this.l.iterator();
        while (it2.hasNext()) {
            it2.next().onBeforeJsbRegister();
        }
        String url4 = getUrl();
        JSBridgeManager jSBridgeManager = this.g;
        C1538070q1C webView = this.f;
        Context context4 = this.a;
        C1537880q0t c1537880q0t = this.h;
        AnnieWebChromeClient annieWebChromeClient = this.i;
        List<IMethodInvocationListener> jsbListeners = this.d.LIZIZ(webView);
        CardParamVoNew cardParamVoNew5 = this.b;
        boolean z2 = cardParamVoNew5 != null && cardParamVoNew5.LJJIJIIJI();
        CardParamVoNew cardParamVoNew6 = this.b;
        String strLJIILL = (cardParamVoNew6 == null || (strLJIILL = cardParamVoNew6.LJIILL()) == null) ? "all" : strLJIILL;
        jSBridgeManager.getClass();
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(context4, "context");
        Intrinsics.checkNotNullParameter(jsbListeners, "jsbListeners");
        jSBridgeManager.LJIIJJI = z2;
        jSBridgeManager.LJFF = this;
        jSBridgeManager.LJII = context4;
        jSBridgeManager.LJIIL = url4;
        com.bytedance.ies.web.jsbridge2.Environment environmentCreateWith = JsBridge2.createWith(webView);
        environmentCreateWith.LJJI = null;
        JsBridge2 jsBridge2LIZJ = jSBridgeManager.LIZJ(context4, environmentCreateWith, null, jsbListeners, url4);
        jSBridgeManager.LIZJ = jsBridge2LIZJ;
        JsBridge2IESSupport jsBridge2IESSupportFrom = JsBridge2IESSupport.from(webView, jsBridge2LIZJ);
        jsBridge2IESSupportFrom.LIZIZ.setBridgeScheme("bytedance");
        if (c1537880q0t != null) {
            jsBridge2IESSupportFrom.LIZIZ.setWebViewClient(c1537880q0t);
        }
        if (annieWebChromeClient != null) {
            jsBridge2IESSupportFrom.LIZIZ.setWebChromeClient(annieWebChromeClient);
        }
        jSBridgeManager.LIZLLL = jsBridge2IESSupportFrom;
        if (jSBridgeManager.LIZJ != null) {
            Set<JsBridge2> set = C1429930nCm.LIZ;
        }
        jSBridgeManager.LJI(strLJIILL, getBizKey());
        JSBridgeService.INSTANCE.getClass();
        JSBridgeService.LLIIZ(jSBridgeManager);
        Iterator<C1538060q1B> it3 = this.l.iterator();
        while (it3.hasNext()) {
            it3.next().onJsbRegistered();
        }
        C822850W9o c822850W9o2 = this.x;
        if (c822850W9o2 != null) {
            JsBridge2 bridge = this.g.getJSBridge2();
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            C1517410pTs c1517410pTs = c822850W9o2.LIZJ;
            c1517410pTs.LIZJ = bridge;
            c822850W9o2.LIZIZ.LIZJ(c1517410pTs);
        }
        ((InterfaceC712802jb) getService(InterfaceC712802jb.class)).LJLLI(this);
        WeakReference<HybridFragment> weakReferenceLIZIZ = AnnieFragmentManager.LIZIZ(this.e.getUuid());
        if (weakReferenceLIZIZ != null && (hybridFragment = weakReferenceLIZIZ.get()) != null) {
            hybridFragment.registerLifecycleListener(this);
        }
        C1538420q1l c1538420q1l3 = this.e.LIZLLL;
        StringBuilder sb3 = new StringBuilder("===init end: ");
        String url5 = getUrl();
        sb3.append(url5 != null ? url5 : "empty");
        sb3.append("===");
        c1538420q1l3.LJFF("WebComponent", "init_component_end", sb3.toString());
    }
}
