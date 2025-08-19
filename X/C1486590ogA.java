package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ogA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486590ogA implements InterfaceC1614920s19 {
    public HybridCard LIZ;
    public AnnieXLynxView LIZIZ;
    public ContextProviderFactory LIZJ;
    public AnnieXLynxModel LIZLLL;
    public AbsJsb2MethodFinder LJ;

    @Override // X.InterfaceC1614920s19
    public final View LIZ() {
        if (LJIIJ()) {
            return this.LIZIZ;
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC1614920s19
    public final boolean LIZIZ() {
        if (LJIIJ() || this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1614920s19
    public final View LIZLLL() {
        if (LJIIJ()) {
            return this.LIZIZ;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard != null) {
            return hybridCard.getHybridView();
        }
        return null;
    }

    public final IHybridComponent.HybridType LJIIIZ() {
        IHybridComponent.HybridType hybridType;
        if (LJIIJ()) {
            return IHybridComponent.HybridType.LYNX;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard != null && (hybridType = hybridCard.hybridType()) != null) {
            return hybridType;
        }
        return IHybridComponent.HybridType.H5;
    }

    public final boolean LJIIJ() {
        if (C1408270mdq.LIZ.getValue().booleanValue() && this.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1614920s19
    public final void release() {
        if (LJIIJ()) {
            AnnieXLynxView annieXLynxView = this.LIZIZ;
            if (annieXLynxView != null) {
                annieXLynxView.destroy();
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.release();
    }

    @Override // X.InterfaceC1614920s19
    public final void loadUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HybridCard hybridCard = this.LIZ;
        if (hybridCard != null) {
            hybridCard.load(url, null);
        }
    }

    public static Uri LJIIJJI(Uri uri, String str) {
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("enable_canvas");
            if (queryParameter != null && Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                Uri uriBuild = uri.buildUpon().appendQueryParameter("enable_canvas", ProfileManager.VERSION).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return uri;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.hyb31.act56", "pic2innqifnee2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uri;
        }
    }

    @Override // X.InterfaceC1614920s19
    public final void registerMethod(String name, BaseStatefulMethod.Provider provider) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (LJIIJ()) {
            AbsJsb2MethodFinder absJsb2MethodFinder = this.LJ;
            if (absJsb2MethodFinder != null) {
                AbsJsb2MethodFinder.registerMethod$default(absJsb2MethodFinder, name, provider, (ContextProviderFactory) null, 4, (Object) null);
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.registerMethod(name, provider);
    }

    @Override // X.InterfaceC1614920s19
    public final <T> void sendJsEvent(String event, T params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (LJIIJ()) {
            AnnieXLynxView annieXLynxView = this.LIZIZ;
            if (annieXLynxView != null) {
                annieXLynxView.sendEvent(event, params, true);
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.sendJsEvent(event, params);
    }

    @Override // X.InterfaceC1614920s19
    public final void LJFF(final C1626990sKc c1626990sKc, final String url) {
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LJIIJ()) {
            if (this.LIZJ == null) {
                this.LIZJ = new ContextProviderFactory();
            }
            Uri uriLJIIJJI = LJIIJJI(AnnieHelper.createLynxSchemeByUrl(url), url);
            uriLJIIJJI.buildUpon().appendQueryParameter("lynx_thread", "0");
            AnnieXLynxModel annieXLynxModelLJIIIIZZ = LJIIIIZZ(uriLJIIJJI, url, null);
            if (annieXLynxModelLJIIIIZZ != null && (annieXLynxView = this.LIZIZ) != null) {
                annieXLynxView.load(annieXLynxModelLJIIIIZZ, this.LIZJ, new IAnnieXLifeCycle(c1626990sKc, url) { // from class: X.0cXu
                    public final /* synthetic */ C1486500og1 a;

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingSetup(Map<String, Object> map) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final String shouldRedirectImageUrl(String str) {
                        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView2, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String str, boolean z) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView2, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView2, LynxError lynxError) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, lynxError);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView2) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView2);
                        if (annieXLynxView2 != null) {
                            C1486500og1 c1486500og1 = this.a;
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView2) {
                        C1486500og1 c1486500og1;
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView2);
                        if (annieXLynxView2 != null && (c1486500og1 = this.a) != null) {
                            c1486500og1.LJFF(annieXLynxView2);
                            c1486500og1.LIZLLL(annieXLynxView2);
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                        C1486500og1 c1486500og1 = this.a;
                        if (c1486500og1 != null) {
                            c1486500og1.LIZ();
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str, String str2, int i) {
                        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                    }
                });
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.load(url, null);
    }

    @Override // X.InterfaceC1614920s19
    public final void LJI(String url, Map<String, ? extends Object> map) {
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LJIIJ()) {
            if (this.LIZJ == null) {
                this.LIZJ = new ContextProviderFactory();
            }
            Uri uriLJIIJJI = LJIIJJI(AnnieHelper.createLynxSchemeByUrl(url), url);
            uriLJIIJJI.buildUpon().appendQueryParameter("lynx_thread", "0");
            AnnieXLynxModel annieXLynxModelLJIIIIZZ = LJIIIIZZ(uriLJIIJJI, url, map);
            if (annieXLynxModelLJIIIIZZ != null && (annieXLynxView = this.LIZIZ) != null) {
                annieXLynxView.load(annieXLynxModelLJIIIIZZ, this.LIZJ, null);
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.load(url, map);
    }

    @Override // X.InterfaceC1614920s19
    public final void LJ(final String url, Map map, final C1626990sKc c1626990sKc) {
        AnnieXLynxView annieXLynxView;
        Intrinsics.checkNotNullParameter(url, "url");
        if (LJIIJ()) {
            if (this.LIZJ == null) {
                this.LIZJ = new ContextProviderFactory();
            }
            Uri uriLJIIJJI = LJIIJJI(AnnieHelper.createLynxSchemeByUrl(url), url);
            uriLJIIJJI.buildUpon().appendQueryParameter("lynx_thread", "0");
            AnnieXLynxModel annieXLynxModelLJIIIIZZ = LJIIIIZZ(uriLJIIJJI, url, map);
            if (annieXLynxModelLJIIIIZZ != null && (annieXLynxView = this.LIZIZ) != null) {
                annieXLynxView.load(annieXLynxModelLJIIIIZZ, this.LIZJ, new IAnnieXLifeCycle(c1626990sKc, url) { // from class: X.0cXv
                    public final /* synthetic */ C1486500og1 a;

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView2) {
                        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingSetup(Map<String, Object> map2) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final String shouldRedirectImageUrl(String str) {
                        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView2, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String str, boolean z) {
                        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView2, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView2, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView2, LynxError lynxError) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView2, lynxError);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView2) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView2);
                        if (annieXLynxView2 != null) {
                            C1486500og1 c1486500og1 = this.a;
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView2) {
                        C1486500og1 c1486500og1;
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView2);
                        if (annieXLynxView2 != null && (c1486500og1 = this.a) != null) {
                            c1486500og1.LJFF(annieXLynxView2);
                            c1486500og1.LIZLLL(annieXLynxView2);
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                        C1486500og1 c1486500og1 = this.a;
                        if (c1486500og1 != null) {
                            c1486500og1.LIZ();
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str, String str2, int i) {
                        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
                    }
                });
                return;
            }
            return;
        }
        HybridCard hybridCard = this.LIZ;
        if (hybridCard == null) {
            return;
        }
        hybridCard.load(url, map);
    }

    public final AnnieXLynxModel LJIIIIZZ(Uri uri, String str, Map map) {
        AnnieXLynxModel annieXLynxModel = this.LIZLLL;
        if (annieXLynxModel != null) {
            return annieXLynxModel;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("location", str);
        AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("webcast", linkedHashMap, new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false).build(uri, true, TemplateData.fromMap(map), null, "annieXCard");
        this.LIZLLL = annieXLynxModelBuild;
        return annieXLynxModelBuild;
    }

    @Override // X.InterfaceC1614920s19
    public final void LIZJ(Activity activity, final String url, LynxThreadStrategy threadStrategy, final C1486500og1 c1486500og1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        Uri uriLJIIJJI = LJIIJJI(AnnieHelper.createLynxSchemeByUrl(url), url);
        uriLJIIJJI.buildUpon().appendQueryParameter("lynx_thread", "0");
        this.LIZ = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(activity, uriLJIIJJI, new CommonLifecycle(url) { // from class: X.0og0
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                C1486500og1 c1486500og12;
                super.onLoadSuccess(view);
                if (view != null && (c1486500og12 = this.LIZ) != null) {
                    c1486500og12.LJFF(view);
                    c1486500og12.LIZLLL(view);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                super.onLoadStart(view, z);
                if (view != null) {
                    C1486500og1 c1486500og12 = this.LIZ;
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                C1486500og1 c1486500og12 = this.LIZ;
                if (c1486500og12 != null) {
                    c1486500og12.LIZ();
                }
                return super.onFallback(i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                C1486500og1 c1486500og12;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                super.onContainerError(view, i, errorMessage);
                if (view != null && (c1486500og12 = this.LIZ) != null) {
                    c1486500og12.LJ(view, errorMessage);
                }
            }
        });
    }

    @Override // X.InterfaceC1614920s19
    public final void LJII(Activity activity, final String url, final IBaseBrowserService.PageFinishedListener pageFinishedListener, final IBaseBrowserService.PageErrorListener pageErrorListener, String sourceSpm) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sourceSpm, "sourceSpm");
        this.LIZ = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(activity, AnnieHelper.createH5SchemeByUrl(url), new CommonLifecycle() { // from class: X.0ofu
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                IBaseBrowserService.PageFinishedListener pageFinishedListener2 = pageFinishedListener;
                String str = url;
                try {
                    if (view != null) {
                        if (pageFinishedListener2 != null) {
                            pageFinishedListener2.onPageFinished((WebView) view, str);
                        }
                    } else {
                        SafetyGuard.ensureNotReachHere(O.C("webview is null ", str));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.hyb31.ActivityAnnieHybrid$createH5Hybrid$1", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                super.onContainerError(view, i, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                IBaseBrowserService.PageErrorListener pageErrorListener2;
                String str3;
                String str4;
                super.onLoadFail(view, str, str2);
                if (view != null && (pageErrorListener2 = pageErrorListener) != null) {
                    WebView webView = (WebView) view;
                    if (str == null) {
                        str3 = "";
                    } else {
                        str3 = str;
                    }
                    if (str2 == null) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    pageErrorListener2.onReceiveError(webView, str3, str4);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                if (str == null) {
                    str = "";
                }
                sb.append(str);
                sb.append("\nreason: ");
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                String errorMsg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            }
        });
    }
}
