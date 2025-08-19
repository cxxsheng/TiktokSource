package X;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.event.MpTimeLineReporterService;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.LaunchRoutePreloadSetting;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebPageCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS120S1300000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IZW, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZW extends C0IZX {
    public final RenderType LIZ = RenderType.WEB;

    @Override // X.C0IZX
    public final void LIZJ(SchemaInfo schemaInfo, MiniAppMetaInfo metaInfo, MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final String toString() {
        return "WebViewRenderer";
    }

    @Override // X.C0IZX
    public final BaseRenderView LIZ(BdpAppContext bdpAppContext, PageRouteParams params, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        boolean z;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(params, "params");
        bdpAppContext.getLog().i("WebViewRenderer", "#generateRenderView");
        TTWebViewService tTWebViewService = (TTWebViewService) bdpAppContext.getService(TTWebViewService.class);
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache(params.url);
        Intrinsics.checkNotNull(appConfigCache);
        if (tTWebViewService.getDependence(appConfigCache, params.url) != 0 && (C483300Iqb.b.isTTWebView() || tTWebViewService.hasHotReloadSucceed())) {
            z = true;
        } else {
            z = false;
        }
        BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
        Intrinsics.checkNotNull(baseBundle);
        return LJ(bdpAppContext, WebPageCache.takeWebPage(bdpAppContext, params, ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).loadMiniAppFileDao().getOrThrow(), baseBundle, z, ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).isWebViewEnableTrace(1)), params, loadingViewDelegate);
    }

    @Override // X.C0IZX
    public final BaseRenderView LIZIZ(BdpAppContext bdpAppContext, PageRouteParams params, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        boolean z;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(params, "params");
        synchronized (this) {
            TTWebViewService tTWebViewService = (TTWebViewService) bdpAppContext.getService(TTWebViewService.class);
            AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache(params.url);
            Intrinsics.checkNotNull(appConfigCache);
            if (tTWebViewService.getDependence(appConfigCache, params.url) != 0 && (C483300Iqb.b.isTTWebView() || tTWebViewService.hasHotReloadSucceed())) {
                z = true;
            } else {
                z = false;
            }
            BaseBundleModel baseBundle = ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).getBaseBundle();
            Intrinsics.checkNotNull(baseBundle);
            NestWebView nestWebViewTakeWebPageFromCache = WebPageCache.takeWebPageFromCache(bdpAppContext, params, ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).loadMiniAppFileDao().getOrThrow(), baseBundle, z, ((MpTimeLineReporterService) bdpAppContext.getService(MpTimeLineReporterService.class)).isWebViewEnableTrace(1));
            if (nestWebViewTakeWebPageFromCache == null) {
                return null;
            }
            return LJ(bdpAppContext, nestWebViewTakeWebPageFromCache, params, loadingViewDelegate);
        }
    }

    public static NativeNestWebView LJ(BdpAppContext bdpAppContext, NestWebView nestWebView, PageRouteParams pageRouteParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        C0JCP c0jcp = new C0JCP(bdpAppContext);
        Intrinsics.checkNotNull(bdpAppContext, "null cannot be cast to non-null type com.tt.miniapp.base.MiniAppContext");
        NativeNestWebView nativeNestWebView = new NativeNestWebView((MiniAppContext) bdpAppContext, c0jcp, nestWebView, pageRouteParams, loadingViewDelegate);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#createWebViewRenderView (success) isTTWebView=");
        sb.append(nativeNestWebView.isTTWebView());
        nativeNestWebView.logInfo(StringBuilderCache.release(sb));
        return nativeNestWebView;
    }

    @Override // X.C0IZX
    public final void LIZLLL(PageRouteParams params, final MiniAppFileDao fileDao, String preloadId, MiniAppContext miniAppContext, PreloadEntryType.PreloadApp entryType) {
        BaseBundleModel baseBundleModelLIZJ;
        JsRuntimeService jsRuntimeService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(entryType, "entryType");
        final String pagePath = AppConfigParser.getPagePath(params.url);
        if (miniAppContext == null || (jsRuntimeService = (JsRuntimeService) miniAppContext.getService(JsRuntimeService.class)) == null || (baseBundleModelLIZJ = jsRuntimeService.getBaseBundle()) == null) {
            MiniAppBaseBundleManager miniAppBaseBundleManager = MiniAppBaseBundleManager.INSTANCE;
            Context context = fileDao.LIZ;
            miniAppBaseBundleManager.getClass();
            baseBundleModelLIZJ = MiniAppBaseBundleManager.LIZJ(context, false);
        }
        Chain chainFoldJoin = WebPageCache.preloadAppWeb(params.url, fileDao, preloadId, entryType, false, baseBundleModelLIZJ).map(new Function2<Flow, Unit, List<? extends Pair<? extends String, ? extends Integer>>>() { // from class: com.bytedance.bdp.app.miniapp.render.renderer.webview.WebViewRenderer$preloadRenderView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ List<? extends Pair<? extends String, ? extends Integer>> invoke(Flow flow, Unit unit) throws Event {
                Flow map = flow;
                Unit it = unit;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                Intrinsics.checkNotNullParameter(it, "it");
                MiniAppMetaInfo miniAppMetaInfo = fileDao.metaInfo;
                String launchPath = pagePath;
                miniAppMetaInfo.getClass();
                Intrinsics.checkNotNullParameter(launchPath, "launchPath");
                List list = (List) ((Map) miniAppMetaInfo.LJJIZ.getValue()).get(launchPath);
                if (list != null && (!list.isEmpty())) {
                    ArrayList arrayList = new ArrayList();
                    long jMin = Math.min(100L, Math.max(0L, Math.round(LaunchRoutePreloadSetting.getThresholdRatio() * 100)));
                    for (Object obj : list) {
                        if (((Number) ((Pair) obj).getSecond()).intValue() >= jMin) {
                            arrayList.add(obj);
                        }
                    }
                    if (LaunchRoutePreloadSetting.getPreloadFirst()) {
                        return CollectionsKt__CollectionsJVMKt.listOf(arrayList.get(0));
                    }
                    return arrayList;
                }
                throw new Event("no launch route path");
            }
        }).foldJoin(0, new ALambdaS120S1300000_11(fileDao, preloadId, entryType, baseBundleModelLIZJ, 0));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(62);
        chainFoldJoin.catchJava(Event.class, new ICnCall() { // from class: X.0HoJ
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }
}
