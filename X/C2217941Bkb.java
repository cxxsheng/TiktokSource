package X;

import X.C2217941Bkb;
import X.C2218291BlA;
import Y.ACallableS406S0100000_19;
import android.app.Activity;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderAB;
import com.ss.android.ugc.aweme.bullet.SearchNativeReaderCatalogAB;
import com.ss.android.ugc.aweme.bullet.SearchNovelReaderAB;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.transcode.GeckoFetcher;
import com.ss.android.ugc.aweme.bullet.transcode.NovelTranscodeResult;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeCommonLogicProcessor;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeLog;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.NovelTranscodeHideDomain;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.jsb.SearchTranscodeWebViewJSB;
import com.ss.android.ugc.aweme.search.model.TranscodeExtra;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS104S1300000_47;
import kotlin.jvm.internal.ALambdaS31S2200000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.1Bkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2217941Bkb {
    public static final C2218321BlD LIZIZ = C2218321BlD.LIZ;
    public Function1<? super WebView, Unit> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(final String url, final FragmentActivity fragmentActivity, final String webViewType, final C2217651Bk8 c2217651Bk8) {
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        C2218281Bl9 c2218281Bl9;
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = url;
        if (fragmentActivity instanceof SearchSynthesisBulletActivity) {
            searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivity;
        } else {
            searchSynthesisBulletActivity = null;
        }
        this.LIZ = new Function1<WebView, Unit>() { // from class: com.ss.android.ugc.aweme.bullet.novel.CatalogLoadHelper$loadHideCatalog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WebView webView) {
                C2217941Bkb.LIZ(this.this$0, objectRef.element, webView, fragmentActivity, webViewType);
                C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                String str = objectRef.element;
                c2218291BlA.getClass();
                C2218291BlA.LJJ(2, str, "original_website_load", false);
                return Unit.INSTANCE;
            }
        };
        C2218321BlD c2218321BlD = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CatalogLoadHelper.kt CatalogLoadHelper loadHideCatalog: url=");
        sb.append((String) objectRef.element);
        String strRelease = StringBuilderCache.release(sb);
        c2218321BlD.getClass();
        C2218321BlD.LIZ(strRelease, webViewType);
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        if (searchSynthesisBulletActivity != null) {
            c2218281Bl9 = searchSynthesisBulletActivity.d;
        } else {
            c2218281Bl9 = null;
        }
        String str = (String) objectRef.element;
        c2218291BlA.getClass();
        C2218291BlA.LJI(c2218281Bl9, str);
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && currentActivity != null) {
            BulletContainerView bulletContainerView = new BulletContainerView(currentActivity, null, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new ViewGroup.LayoutParams((int) C850710XIs.LIZIZ(1), (int) C850710XIs.LIZIZ(1)));
            Uri uri = Uri.parse((String) objectRef.element);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            if (NovelTranscodeHideDomain.LIZ()) {
                contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerProvider(BulletWebViewClient.class, new ALambdaS104S1300000_47(objectRef, (Ref.ObjectRef<String>) searchSynthesisBulletActivity, (SearchSynthesisBulletActivity) webViewType, (String) this, (C2217941Bkb) 9));
            } else {
                contextProviderFactory = null;
            }
            bulletContainerView.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.1BkW
                public IKitViewService a;

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    C2218321BlD c2218321BlD2 = C2217941Bkb.LIZIZ;
                    String str2 = webViewType;
                    c2218321BlD2.getClass();
                    C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper loadHideCatalog: onLoadFail", str2);
                    super.onLoadFail(uri2, e);
                    InterfaceC2217671BkA interfaceC2217671BkA = c2217651Bk8;
                    if (interfaceC2217671BkA != null) {
                        interfaceC2217671BkA.LIZIZ(fragmentActivity);
                    }
                    IKitViewService iKitViewService = this.a;
                    if (iKitViewService != null) {
                        IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
                    }
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String str3 = url;
                    c2218291BlA2.getClass();
                    C2218291BlA.LJIJJ(2, 1, str3, "原网页死链，转码失败");
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.String] */
                /* JADX WARN: Type inference failed for: r2v1, types: [X.1Bk7, java.lang.Runnable] */
                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri2, final IKitViewService iKitViewService) throws JSONException {
                    View viewRealView;
                    final WebView webView;
                    Map<String, TranscodeCommonLogicProcessor> map;
                    C2218281Bl9 c2218281Bl92;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    super.onKitViewCreate(uri2, iKitViewService);
                    this.a = iKitViewService;
                    final C2217941Bkb c2217941Bkb = this.b;
                    ?? r0 = url;
                    final SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                    final String str2 = webViewType;
                    final InterfaceC2217671BkA interfaceC2217671BkA = c2217651Bk8;
                    c2217941Bkb.getClass();
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = r0;
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CatalogLoadHelper_onKitViewCreate_handler");
                    final TransmitHandler transmitHandler2 = transmitHandler;
                    final ?? r2 = new Runnable() { // from class: X.1Bk7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2217941Bkb.LIZIZ.getClass();
                            C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: timeoutRunnable run", null);
                            Lazy lazy = TranscodeLog.LIZ;
                            SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("目录提取超时");
                            sb2.append(str2);
                            TranscodeLog.LIZIZ(searchSynthesisBulletActivity3, StringBuilderCache.release(sb2), new DuxToastTopLocation(0, 3, 0));
                            InterfaceC2217671BkA interfaceC2217671BkA2 = interfaceC2217671BkA;
                            if (interfaceC2217671BkA2 != null) {
                                interfaceC2217671BkA2.LIZ(searchSynthesisBulletActivity2);
                            }
                            C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                            String str3 = objectRef2.element;
                            c2218291BlA2.getClass();
                            C2218291BlA.LJIJJ(2, 2, str3, "原网页加载超时，转码失败");
                        }
                    };
                    C2218321BlD c2218321BlD2 = C2217941Bkb.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: time=");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(" limit=");
                    int i = C00F8.LIZ;
                    sb2.append(i);
                    sb2.append(" SearchNativeReaderCatalogAB=");
                    sb2.append(SearchNativeReaderCatalogAB.LIZ());
                    sb2.append(" isTTWebView=");
                    sb2.append(TTWebSdk.isTTWebView());
                    String strRelease2 = StringBuilderCache.release(sb2);
                    c2218321BlD2.getClass();
                    C2218321BlD.LIZ(strRelease2, str2);
                    transmitHandler2.postDelayed(r2, i);
                    String str3 = null;
                    if (iKitViewService != null) {
                        viewRealView = iKitViewService.realView();
                    } else {
                        viewRealView = null;
                    }
                    if ((viewRealView instanceof WebView) && (webView = (WebView) viewRealView) != null) {
                        C2218011Bki c2218011BkiLJ = C2218071Bko.LJ(webView, true);
                        if (c2218011BkiLJ != null) {
                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                            c2218011BkiLJ.LIZ = str2;
                            if (TranscodeSccOptimize.LIZ()) {
                                c2218011BkiLJ.LIZJ = true;
                                c2218011BkiLJ.LIZIZ = "get_catalog";
                            }
                        }
                        TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                        if (TranscodeSccOptimize.LIZ()) {
                            TranscodeScc transcodeScc = TranscodeScc.LIZ;
                            if (searchSynthesisBulletActivity2 != null && (c2218281Bl92 = searchSynthesisBulletActivity2.d) != null) {
                                str3 = c2218281Bl92.LIZJ;
                            }
                            transcodeScc.getClass();
                            TranscodeScc.LIZ(tTWebViewExtension, str3);
                        }
                        TranscodeScc.LIZ.getClass();
                        tTWebViewExtension.setTTSafeBrowsingListener((IWebViewExtension.TTSafeBrowsingListener) new C2218731Bls(iKitViewService, searchSynthesisBulletActivity2, str2));
                        SearchTranscodeWebViewJSB searchTranscodeWebViewJSB = new SearchTranscodeWebViewJSB(searchSynthesisBulletActivity2, PageType.NOVEL, str2, null, false, new InterfaceC2217671BkA() { // from class: X.1Bk9
                            @Override // X.InterfaceC2217671BkA
                            public final void LIZLLL(int i2) {
                                InterfaceC2217671BkA interfaceC2217671BkA2 = interfaceC2217671BkA;
                                if (interfaceC2217671BkA2 != null) {
                                    interfaceC2217671BkA2.LIZLLL(i2);
                                }
                            }

                            @Override // X.InterfaceC2217671BkA
                            public final void LIZJ(NovelTranscodeResult novelTranscodeResult) {
                                QmiHandler.removeCallbacks2(transmitHandler2, r2);
                                InterfaceC2217671BkA interfaceC2217671BkA2 = interfaceC2217671BkA;
                                if (interfaceC2217671BkA2 != null) {
                                    interfaceC2217671BkA2.LIZJ(novelTranscodeResult);
                                }
                                Task.call(new ACallableS406S0100000_19(iKitViewService, 22), Task.UI_THREAD_EXECUTOR);
                            }

                            @Override // X.InterfaceC2217671BkA
                            public final void LIZ(FragmentActivity fragmentActivity2) {
                                C2218321BlD c2218321BlD3 = C2217941Bkb.LIZIZ;
                                String str4 = str2;
                                c2218321BlD3.getClass();
                                C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: onTimeout", str4);
                                InterfaceC2217671BkA interfaceC2217671BkA2 = interfaceC2217671BkA;
                                if (interfaceC2217671BkA2 != null) {
                                    interfaceC2217671BkA2.LIZ(fragmentActivity2);
                                }
                                Task.call(new ACallableS406S0100000_19(iKitViewService, 23), Task.UI_THREAD_EXECUTOR);
                            }

                            @Override // X.InterfaceC2217671BkA
                            public final void LIZIZ(FragmentActivity fragmentActivity2) {
                                C2218321BlD c2218321BlD3 = C2217941Bkb.LIZIZ;
                                String str4 = str2;
                                c2218321BlD3.getClass();
                                C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper onKitViewCreate: onLoadFail", str4);
                                InterfaceC2217671BkA interfaceC2217671BkA2 = interfaceC2217671BkA;
                                if (interfaceC2217671BkA2 != null) {
                                    interfaceC2217671BkA2.LIZIZ(fragmentActivity2);
                                }
                                Task.call(new ACallableS406S0100000_19(iKitViewService, 21), Task.UI_THREAD_EXECUTOR);
                            }
                        });
                        searchTranscodeWebViewJSB.setCommonLogicProcessor(new TranscodeCommonLogicProcessor(searchTranscodeWebViewJSB));
                        if (searchSynthesisBulletActivity2 != null && (map = searchSynthesisBulletActivity2.z) != null) {
                            ((ConcurrentHashMap) map).put(objectRef2.element, searchTranscodeWebViewJSB.getCommonLogicProcessor());
                        }
                        webView.addJavascriptInterface(searchTranscodeWebViewJSB, "WebTranscodeJSBridge");
                        if (!NovelTranscodeHideDomain.LIZ()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(webView, new WebViewClient() { // from class: X.1Bkd
                                @Override // android.webkit.WebViewClient
                                public final boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                                    return WebViewClientUtils.insertActionInMethod(webView2, renderProcessGoneDetail);
                                }

                                @Override // android.webkit.WebViewClient
                                public final void onPageCommitVisible(WebView webView2, String str4) {
                                    super.onPageCommitVisible(webView2, str4);
                                    if (SearchNativeReaderCatalogAB.LIZ()) {
                                        C2217941Bkb.LIZ(c2217941Bkb, objectRef2.element, webView, searchSynthesisBulletActivity2, str2);
                                        C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                        String str5 = objectRef2.element;
                                        c2218291BlA2.getClass();
                                        C2218291BlA.LJJ(2, str5, "original_website_load", false);
                                    }
                                }

                                @Override // android.webkit.WebViewClient
                                public final void onPageFinished(WebView webView2, String str4) {
                                    super.onPageFinished(webView2, str4);
                                    if (!SearchNativeReaderCatalogAB.LIZ()) {
                                        C2217941Bkb.LIZ(c2217941Bkb, objectRef2.element, webView, searchSynthesisBulletActivity2, str2);
                                        C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                        String str5 = objectRef2.element;
                                        c2218291BlA2.getClass();
                                        C2218291BlA.LJJ(2, str5, "original_website_load", false);
                                    }
                                }

                                /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object, java.lang.String] */
                                @Override // android.webkit.WebViewClient
                                public final void onPageStarted(WebView webView2, String str4, Bitmap bitmap) {
                                    super.onPageStarted(webView2, str4, bitmap);
                                    String str5 = objectRef2.element;
                                    String originalUrl = null;
                                    if (webView2 != null) {
                                        originalUrl = webView2.getOriginalUrl();
                                    }
                                    if (Intrinsics.areEqual(str5, originalUrl) && !Intrinsics.areEqual(webView2.getOriginalUrl(), webView2.getUrl()) && webView2.getUrl() != null) {
                                        C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                                        String str6 = objectRef2.element;
                                        String url2 = webView2.getUrl();
                                        Intrinsics.checkNotNull(url2);
                                        c2218291BlA2.getClass();
                                        C2218291BlA.LJJIIJ(2, str6, url2);
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                                        if ((searchSynthesisBulletActivity3 instanceof SearchSynthesisBulletActivity) && searchSynthesisBulletActivity3 != null) {
                                            String str7 = objectRef2.element;
                                            String url3 = webView2.getUrl();
                                            Intrinsics.checkNotNull(url3);
                                            searchSynthesisBulletActivity3.z5(str7, url3);
                                        }
                                        Ref.ObjectRef<String> objectRef3 = objectRef2;
                                        ?? url4 = webView2.getUrl();
                                        Intrinsics.checkNotNull(url4);
                                        objectRef3.element = url4;
                                    }
                                    C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
                                    String str8 = objectRef2.element;
                                    c2218291BlA3.getClass();
                                    C2218291BlA.LJJ(2, str8, "original_website_load", true);
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    public static void LIZ(C2217941Bkb c2217941Bkb, String originUrl, WebView webView, FragmentActivity fragmentActivity, String webViewType) {
        SynthesisTranscodeViewModel synthesisTranscodeViewModel;
        TranscodeExtra transcodeExtra;
        c2217941Bkb.getClass();
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(webViewType, "webViewType");
        LIZIZ.getClass();
        C2218321BlD.LIZ("CatalogLoadHelper.kt CatalogLoadHelper handleCatalogTranscode", webViewType);
        if (fragmentActivity != null) {
            synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(fragmentActivity).get(SynthesisTranscodeViewModel.class);
        } else {
            synthesisTranscodeViewModel = null;
        }
        if (webView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window.webviewType=");
            sb.append(webViewType);
            webView.evaluateJavascript(StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("window.__aweme_novel_reader_enable__=");
            sb2.append(((Number) SearchNovelReaderAB.LIZIZ.getValue()).intValue());
            webView.evaluateJavascript(StringBuilderCache.release(sb2), null);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("__aweme_native_novel_reader_enable__=");
            sb3.append(((Number) SearchNativeReaderAB.LIZIZ.getValue()).intValue());
            webView.evaluateJavascript(StringBuilderCache.release(sb3), null);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("window.transcodingExtra=");
            if (synthesisTranscodeViewModel != null) {
                transcodeExtra = synthesisTranscodeViewModel.f;
            } else {
                transcodeExtra = null;
            }
            sb4.append(transcodeExtra);
            webView.evaluateJavascript(StringBuilderCache.release(sb4), null);
            Lazy lazy = TranscodeLog.LIZ;
            if (TranscodeLog.LIZ()) {
                webView.evaluateJavascript("console.log('transcodingExtra:');console.log(window.transcodingExtra)", null);
            }
        }
        if (synthesisTranscodeViewModel != null) {
            String strLIZIZ = GeckoFetcher.Novel.LIZIZ();
            RequestParams requestParams = new RequestParams(null, 1, null);
            requestParams.setChannel("search_web_optimization_novel");
            requestParams.setBundle("index.js");
            synthesisTranscodeViewModel.Zk1(strLIZIZ, requestParams, new ALambdaS31S2200000_47(webViewType, originUrl, webView, synthesisTranscodeViewModel, 1));
        }
    }
}
