package X;

import X.CallableC2218851Bm4;
import Y.ACallableS1S2100100_26;
import Y.ARunnableS147S0200000_6;
import android.net.Uri;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService;
import com.ss.android.ugc.aweme.bullet.transcode.PageType;
import com.ss.android.ugc.aweme.bullet.transcode.SccType;
import com.ss.android.ugc.aweme.bullet.transcode.SynthesisTranscodeViewModel;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.SearchWebPornClassifyHelperInitCheck;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.1Bm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2218841Bm3 extends IBulletLoadLifeCycle.Base {
    public WeakReference<IKitViewService> a;
    public final /* synthetic */ SearchWebGlobalConfigService b;
    public final /* synthetic */ ContextProviderFactory c;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadCastEvent(C1225040hsJ broadCastEvent) {
        IKitViewService iKitViewService;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        WeakReference<IKitViewService> weakReference = this.a;
        if (weakReference != null && (iKitViewService = weakReference.get()) != null) {
            iKitViewService.sendEvent(broadCastEvent.LIZ, broadCastEvent.LIZIZ);
        }
    }

    public C2218841Bm3(SearchWebGlobalConfigService searchWebGlobalConfigService, ContextProviderFactory contextProviderFactory) {
        this.b = searchWebGlobalConfigService;
        this.c = contextProviderFactory;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(final Uri uri, IKitViewService iKitViewService) throws JSONException {
        SearchSynthesisBulletActivity searchSynthesisBulletActivity;
        final SearchSynthesisBulletActivity searchSynthesisBulletActivity2;
        SearchWebGlobalConfigService searchWebGlobalConfigService;
        final String str;
        boolean z;
        String str2;
        C2218011Bki c2218011BkiLJ;
        C2218281Bl9 c2218281Bl9;
        C2218351BlG c2218351BlG;
        PageType pageType;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (iKitViewService != null) {
            final SearchWebGlobalConfigService searchWebGlobalConfigService2 = this.b;
            final ContextProviderFactory contextProviderFactory = this.c;
            View viewRealView = iKitViewService.realView();
            searchWebGlobalConfigService2.getClass();
            FragmentActivity fragmentActivityLJJLIIIJLLLLLLLZ = SearchWebGlobalConfigService.LJJLIIIJLLLLLLLZ(viewRealView);
            if (fragmentActivityLJJLIIIJLLLLLLLZ instanceof SearchSynthesisBulletActivity) {
                searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) fragmentActivityLJJLIIIJLLLLLLLZ;
            } else {
                searchSynthesisBulletActivity = null;
            }
            this.a = new WeakReference<>(iKitViewService);
            if (Intrinsics.areEqual(C470890IRw.LIZ.LIZ(), Boolean.TRUE) && (iKitViewService.realView() instanceof WebView) && TTWebSdk.isTTWebView()) {
                View viewRealView2 = iKitViewService.realView();
                Intrinsics.checkNotNull(viewRealView2, "null cannot be cast to non-null type android.webkit.WebView");
                final WebView webView = (WebView) viewRealView2;
                final TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                if (searchSynthesisBulletActivity != null && (c2218351BlG = searchSynthesisBulletActivity.c) != null && (pageType = c2218351BlG.LIZ) != null && pageType.getNotVideo()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "11";
                }
                if (((Boolean) SearchWebPornClassifyHelperInitCheck.LIZ.getValue()).booleanValue()) {
                    C2218291BlA c2218291BlA = C2218291BlA.LIZ;
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    c2218291BlA.getClass();
                    final Map<String, String> mapBuilder = C2218291BlA.LIZIZ(webView, string, contextProviderFactory).builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final Ref.LongRef longRef = new Ref.LongRef();
                    longRef.element = -1L;
                    if (HostSetupWatcher.INSTANCE.isHostSetup()) {
                        final IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppLog.getAppId()));
                        z = false;
                        core.queryPackage("search_ad_image_filter_android", new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService$initPornClassifyHelper$1
                            @Override // com.bytedance.pitaya.api.PTYPackageCallback
                            public void onResult(boolean z2, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                                Integer numValueOf;
                                int code;
                                longRef.element = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (z2) {
                                    SearchWebGlobalConfigService searchWebGlobalConfigService3 = searchWebGlobalConfigService2;
                                    WebView webView2 = webView;
                                    TTWebViewExtension tTWebViewExtension2 = tTWebViewExtension;
                                    Map<String, String> map = mapBuilder;
                                    searchWebGlobalConfigService3.getClass();
                                    Task.call(new CallableC2218851Bm4(searchWebGlobalConfigService3, webView2, tTWebViewExtension2, map), Task.UI_THREAD_EXECUTOR);
                                    return;
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("porn classify helper init fail error=");
                                if (pTYError != null) {
                                    numValueOf = Integer.valueOf(pTYError.getCode());
                                } else {
                                    numValueOf = null;
                                }
                                sb.append(numValueOf);
                                sb.append(" time=");
                                sb.append(longRef.element);
                                StringBuilderCache.release(sb);
                                SearchWebGlobalConfigService searchWebGlobalConfigService4 = searchWebGlobalConfigService2;
                                if (pTYError != null) {
                                    code = pTYError.getCode();
                                } else {
                                    code = -1;
                                }
                                long j = longRef.element;
                                searchWebGlobalConfigService4.getClass();
                                SearchWebGlobalConfigService.LJJLIL(code, j);
                                if (pTYError == null || pTYError.getCode() != 3) {
                                    return;
                                }
                                IPitayaCore iPitayaCore = core;
                                final SearchWebGlobalConfigService searchWebGlobalConfigService5 = searchWebGlobalConfigService2;
                                final WebView webView3 = webView;
                                final TTWebViewExtension tTWebViewExtension3 = tTWebViewExtension;
                                final Map<String, String> map2 = mapBuilder;
                                iPitayaCore.downloadPackage("search_ad_image_filter_android", new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.bullet.SearchWebGlobalConfigService$initPornClassifyHelper$1$onResult$1
                                    @Override // com.bytedance.pitaya.api.PTYPackageCallback
                                    public void onResult(boolean z3, PTYError pTYError2, PTYPackageInfo pTYPackageInfo2) {
                                        Integer numValueOf2;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("porn classify helper download package success=");
                                        sb2.append(z3);
                                        sb2.append(" error=");
                                        if (pTYError2 != null) {
                                            numValueOf2 = Integer.valueOf(pTYError2.getCode());
                                        } else {
                                            numValueOf2 = null;
                                        }
                                        sb2.append(numValueOf2);
                                        StringBuilderCache.release(sb2);
                                        if (((Boolean) SearchWebPornClassifyHelperInitCheck.LIZIZ.getValue()).booleanValue() && z3) {
                                            SearchWebGlobalConfigService searchWebGlobalConfigService6 = searchWebGlobalConfigService5;
                                            WebView webView4 = webView3;
                                            TTWebViewExtension tTWebViewExtension4 = tTWebViewExtension3;
                                            Map<String, String> map3 = map2;
                                            searchWebGlobalConfigService6.getClass();
                                            Task.call(new CallableC2218851Bm4(searchWebGlobalConfigService6, webView4, tTWebViewExtension4, map3), Task.UI_THREAD_EXECUTOR);
                                        }
                                    }
                                });
                            }
                        });
                    } else {
                        z = false;
                        SearchWebGlobalConfigService.LJJLIL(9999, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                } else {
                    z = false;
                    searchWebGlobalConfigService2.d = new C2219021BmL(webView, tTWebViewExtension);
                    C2218291BlA c2218291BlA2 = C2218291BlA.LIZ;
                    String string2 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    c2218291BlA2.getClass();
                    C2218981BmH c2218981BmH = new C2218981BmH(C2218291BlA.LIZIZ(webView, string2, contextProviderFactory).builder());
                    searchWebGlobalConfigService2.e = c2218981BmH;
                    C2219021BmL c2219021BmL = searchWebGlobalConfigService2.d;
                    if (c2219021BmL != null) {
                        C1181120gjT.LIZ("PClassify", "registerResultListener");
                        ((ArrayList) c2219021BmL.p).add(c2218981BmH);
                    }
                }
                if (TranscodeSccOptimize.LIZ()) {
                    TranscodeScc transcodeScc = TranscodeScc.LIZ;
                    View viewRealView3 = iKitViewService.realView();
                    if (viewRealView3 != null && (c2218011BkiLJ = C2218071Bko.LJ(viewRealView3, z)) != null && c2218011BkiLJ.LIZJ && searchSynthesisBulletActivity != null && (c2218281Bl9 = searchSynthesisBulletActivity.d) != null) {
                        str2 = c2218281Bl9.LIZJ;
                    } else {
                        str2 = null;
                    }
                    transcodeScc.getClass();
                    TranscodeScc.LIZ(tTWebViewExtension, str2);
                }
                searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                searchWebGlobalConfigService = searchWebGlobalConfigService2;
                tTWebViewExtension.setTTSafeBrowsingListener(new IWebViewExtension.TTSafeBrowsingListener() { // from class: X.1Blr
                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
                    public final /* synthetic */ void onSDKSafeBrowsingHit(WebView webView2, String str3, C21711719rM c21711719rM, ValueCallback valueCallback) {
                        IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$onSDKSafeBrowsingHit(this, webView2, str3, c21711719rM, valueCallback);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
                    public final void onTTSafeBrowsingHit(String str3, boolean z2, int i, int i2, String str4) {
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
                    public final /* synthetic */ boolean shouldSkipCheck(WebView webView2, String str3) {
                        return IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$shouldSkipCheck(this, webView2, str3);
                    }

                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
                    public final void onSafeBrowsingCallback(String str3, String str4) {
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3;
                        IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113.CC.$default$onSafeBrowsingCallback(this, str3, str4);
                        if (str4 != null) {
                            IKitViewService iKitViewService2 = null;
                            switch (str4.hashCode()) {
                                case -1268535767:
                                    if (str4.equals("safebrowsing_open_help_center")) {
                                        C2218291BlA c2218291BlA3 = C2218291BlA.LIZ;
                                        WebView webView2 = webView;
                                        String string3 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                                        ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                                        c2218291BlA3.getClass();
                                        C2218291BlA.LJIIJJI(webView2, string3, "click_show_detail", contextProviderFactory2);
                                        break;
                                    }
                                    break;
                                case -338404669:
                                    if (str4.equals("safebrowsing_proceed")) {
                                        C2218291BlA c2218291BlA4 = C2218291BlA.LIZ;
                                        WebView webView3 = webView;
                                        String string4 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                                        ContextProviderFactory contextProviderFactory3 = contextProviderFactory;
                                        c2218291BlA4.getClass();
                                        C2218291BlA.LJIIJJI(webView3, string4, "click_continue", contextProviderFactory3);
                                        break;
                                    }
                                    break;
                                case -277441513:
                                    if (str4.equals("safebrowsing_not_show_interstitial") && TranscodeSccOptimize.LIZ() && (searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2) != null) {
                                        SccType sccType = SccType.SILENT;
                                        String str5 = str;
                                        WeakReference<IKitViewService> weakReference = this.a;
                                        if (weakReference != null) {
                                            iKitViewService2 = weakReference.get();
                                        }
                                        searchSynthesisBulletActivity3.U4(str3, sccType, str5, iKitViewService2);
                                        break;
                                    }
                                    break;
                                case -145082709:
                                    if (str4.equals("safebrowsing_show_forbid") && TranscodeSccOptimize.LIZ()) {
                                        C2218271Bl8 c2218271Bl8 = searchWebGlobalConfigService2.g;
                                        if (c2218271Bl8 != null) {
                                            c2218271Bl8.c = true;
                                        }
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity4 = searchSynthesisBulletActivity2;
                                        if (searchSynthesisBulletActivity4 != null) {
                                            SccType sccType2 = SccType.PAGE_FORBID;
                                            String str6 = str;
                                            WeakReference<IKitViewService> weakReference2 = this.a;
                                            if (weakReference2 != null) {
                                                iKitViewService2 = weakReference2.get();
                                            }
                                            searchSynthesisBulletActivity4.U4(str3, sccType2, str6, iKitViewService2);
                                            break;
                                        }
                                    }
                                    break;
                                case -140440309:
                                    if (str4.equals("safebrowsing_dont_proceed")) {
                                        C2218291BlA c2218291BlA5 = C2218291BlA.LIZ;
                                        WebView webView4 = webView;
                                        String string5 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                                        ContextProviderFactory contextProviderFactory4 = contextProviderFactory;
                                        c2218291BlA5.getClass();
                                        C2218291BlA.LJIIJJI(webView4, string5, "click_back_url", contextProviderFactory4);
                                        break;
                                    }
                                    break;
                                case 491543816:
                                    if (str4.equals("safebrowsing_show")) {
                                        C2218271Bl8 c2218271Bl82 = searchWebGlobalConfigService2.g;
                                        if (c2218271Bl82 != null) {
                                            c2218271Bl82.c = true;
                                        }
                                        C2218291BlA c2218291BlA6 = C2218291BlA.LIZ;
                                        WebView webView5 = webView;
                                        String string6 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                                        ContextProviderFactory providerFactory = contextProviderFactory;
                                        c2218291BlA6.getClass();
                                        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                                        Map<String, String> mapBuilder2 = C2218291BlA.LIZIZ(webView5, string6, providerFactory).builder();
                                        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
                                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("scc_jump_reject", FormatExtensionKtKt.toJSONObject(mapBuilder2), "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "com.ss.android.ugc.aweme.bullet.utils.SearchSynthesisMobHelper", "mobSCCJumpReject", "(Landroid/webkit/WebView;Ljava/lang/String;Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;)V", "0");
                                        SearchSynthesisBulletActivity searchSynthesisBulletActivity5 = searchSynthesisBulletActivity2;
                                        if (searchSynthesisBulletActivity5 != null) {
                                            SccType sccType3 = SccType.PAGE;
                                            String str7 = str;
                                            WeakReference<IKitViewService> weakReference3 = this.a;
                                            if (weakReference3 != null) {
                                                iKitViewService2 = weakReference3.get();
                                            }
                                            searchSynthesisBulletActivity5.U4(str3, sccType3, str7, iKitViewService2);
                                            break;
                                        }
                                    }
                                    break;
                                case 562083282:
                                    if (str4.equals("safebrowsing_show_more_section")) {
                                        C2218291BlA c2218291BlA7 = C2218291BlA.LIZ;
                                        WebView webView6 = webView;
                                        String string7 = uri.toString();
                                        Intrinsics.checkNotNullExpressionValue(string7, "toString(...)");
                                        ContextProviderFactory contextProviderFactory5 = contextProviderFactory;
                                        c2218291BlA7.getClass();
                                        C2218291BlA.LJIIJJI(webView6, string7, "click_detail", contextProviderFactory5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.ITTSafeBrowsingListenerSdk113
                    public final void onTTSafeBrowsingHitV2(String str3, boolean z2, int i, int i2, String str4, ValueCallback<String> valueCallback) {
                        boolean z3;
                        IKitViewService iKitViewService2;
                        SearchWebGlobalConfigService searchWebGlobalConfigService3 = searchWebGlobalConfigService2;
                        if (i > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        searchWebGlobalConfigService3.f = z3;
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        if (searchSynthesisBulletActivity3 != null) {
                            String str5 = str;
                            C2218841Bm3 c2218841Bm3 = this;
                            SynthesisTranscodeViewModel synthesisTranscodeViewModel = (SynthesisTranscodeViewModel) ViewModelProviders.of(searchSynthesisBulletActivity3).get(SynthesisTranscodeViewModel.class);
                            if (searchWebGlobalConfigService3.f) {
                                SccType sccType = SccType.PAGE_V2;
                                WeakReference<IKitViewService> weakReference = c2218841Bm3.a;
                                if (weakReference != null) {
                                    iKitViewService2 = weakReference.get();
                                } else {
                                    iKitViewService2 = null;
                                }
                                searchSynthesisBulletActivity3.U4(str3, sccType, str5, iKitViewService2);
                                synthesisTranscodeViewModel.d.postValue(Boolean.FALSE);
                            }
                            synthesisTranscodeViewModel.e.postValue(Boolean.valueOf(searchWebGlobalConfigService3.f));
                        }
                    }
                });
                tTWebViewExtension.setPerformanceTimingListener((IWebViewExtension.PerformanceTimingListener) new C2338261GYb() { // from class: X.1Bkx
                    @Override // X.C2338261GYb, com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                    public final void onFirstMeaningfulPaint() {
                        ISchemaData schemaData;
                        SearchSynthesisBulletActivity searchSynthesisBulletActivity3 = searchSynthesisBulletActivity2;
                        if (searchSynthesisBulletActivity3 != null) {
                            WeakReference<IKitViewService> weakReference = this.a;
                            if (weakReference != null) {
                                weakReference.get();
                            }
                            C2218291BlA c2218291BlA3 = searchSynthesisBulletActivity3.e;
                            C2218281Bl9 params = searchSynthesisBulletActivity3.d;
                            c2218291BlA3.getClass();
                            Intrinsics.checkNotNullParameter(params, "params");
                            if (!params.LJFF) {
                                params.LJFF = true;
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - params.LJJIII;
                                BulletContext bulletContext = params.LIZ;
                                if (bulletContext != null) {
                                    schemaData = bulletContext.getSchemaData();
                                } else {
                                    schemaData = null;
                                }
                                Task.call(new ACallableS1S2100100_26(jCurrentTimeMillis2, schemaData, params.LIZIZ.LIZ().getStr(), null, 1), ThreadPoolHelper.getBackgroundExecutor());
                            }
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
                    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
                    /* JADX WARN: Removed duplicated region for block: B:45:0x00fc  */
                    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
                    /* JADX WARN: Removed duplicated region for block: B:65:0x0147  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x01a9  */
                    @Override // X.C2338261GYb, com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onFirstContentfulPaint() {
                        /*
                            Method dump skipped, instructions count: 445
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C2218161Bkx.onFirstContentfulPaint():void");
                    }
                });
            } else {
                searchSynthesisBulletActivity2 = searchSynthesisBulletActivity;
                searchWebGlobalConfigService = searchWebGlobalConfigService2;
            }
            if (searchSynthesisBulletActivity2 != null) {
                searchWebGlobalConfigService.g = (C2218271Bl8) ViewModelProviders.of(searchSynthesisBulletActivity2).get(C2218271Bl8.class);
                searchWebGlobalConfigService.h = (SynthesisTranscodeViewModel) ViewModelProviders.of(searchSynthesisBulletActivity2).get(SynthesisTranscodeViewModel.class);
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        WeakReference<IKitViewService> weakReference = this.a;
        if (weakReference != null) {
            weakReference.clear();
        }
        EventBusWrapper.unregister(this);
        C2219021BmL c2219021BmL = this.b.d;
        if (c2219021BmL != null) {
            TTWebViewExtension tTWebViewExtension = c2219021BmL.i;
            if (tTWebViewExtension != null) {
                tTWebViewExtension.setResourceLoadListener((IWebViewExtension.ResourceLoadListener) null);
                c2219021BmL.i = null;
            }
            c2219021BmL.f = true;
            if (c2219021BmL.g) {
                QmiHandler.removeMessages2(c2219021BmL.j, CameraPositionSearchWaitTime.DEFAULT);
                QmiHandler.removeMessages2(c2219021BmL.j, 201);
                QmiHandler.removeMessages2(c2219021BmL.j, 202);
                WebView webView = c2219021BmL.h.get();
                if (webView != null) {
                    webView.getUrl();
                    webView.getOriginalUrl();
                    if (!((HashMap) c2219021BmL.k).isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("PornClassifyReporter.reportPageResult of size: ");
                        sb.append(((HashMap) c2219021BmL.k).size());
                        C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb));
                        TTExecutors.getIOThreadPool().submit(new ARunnableS147S0200000_6(c2219021BmL.l, c2219021BmL.k, 0));
                    }
                }
                C1181120gjT.LIZ("PClassify", "helper destroy");
            }
        }
        C2218981BmH c2218981BmH = this.b.e;
        if (c2218981BmH != null) {
            c2218981BmH.LIZJ();
            ((HashMap) C2218981BmH.LJ).clear();
        }
    }
}
