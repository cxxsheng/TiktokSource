package X;

import android.app.Application;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.lynx.BdpBulletService;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.view.BaseAnniePageView;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;

/* renamed from: X.0IsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484380IsL extends C0IZX {
    public final String LIZ = "AnnieRenderer";
    public final RenderType LIZIZ = RenderType.ANNIE;
    public C490060J3p LIZJ;
    public Pair<String, AnnieXLynxModel> LIZLLL;

    public final String toString() {
        return "AnnieRenderer";
    }

    @Override // X.C0IZX
    public final BaseRenderView LIZ(BdpAppContext bdpAppContext, PageRouteParams params, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(params, "params");
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit(bdpAppContext.getApplicationContext());
        BaseAnniePageView baseAnniePageViewLJ = (BaseAnniePageView) LIZIZ(bdpAppContext, params, loadingViewDelegate);
        if (baseAnniePageViewLJ != null) {
            z = true;
        } else {
            z = false;
        }
        String str = this.LIZ;
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateRenderView usePreloadView: ");
        sb.append(z);
        sb.append(" id: ");
        if (baseAnniePageViewLJ != null) {
            numValueOf = Integer.valueOf(baseAnniePageViewLJ.getRenderViewId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i(str, objArr);
        if (baseAnniePageViewLJ == null) {
            baseAnniePageViewLJ = LJ(bdpAppContext, params, loadingViewDelegate, false);
        }
        baseAnniePageViewLJ.tryToLoad();
        return baseAnniePageViewLJ;
    }

    @Override // X.C0IZX
    public final void LIZJ(SchemaInfo schemaInfo, MiniAppMetaInfo metaInfo, MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String startPage = schemaInfo.getStartPage();
        if (startPage == null) {
            return;
        }
        Application application = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        String strLJFF = metaInfo.LJFF(startPage);
        if (strLJFF == null) {
            return;
        }
        BdpBulletService bdpBulletService = (BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class);
        Intrinsics.checkNotNullExpressionValue(application, "application");
        bdpBulletService.ensureEnvInit(application);
        this.LIZLLL = TuplesKt.to(strLJFF, ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).createAnnieXLynxModel(strLJFF));
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload Lynx model: ");
        sb.append(StringsKt___StringsKt.take(strLJFF, 300));
        BdpLogger.i(str, StringBuilderCache.release(sb));
    }

    @Override // X.C0IZX
    public final BaseRenderView LIZIZ(BdpAppContext bdpAppContext, PageRouteParams params, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        String str;
        C490060J3p c490060J3p;
        String strRelease;
        String str2;
        PageRouteParams params2;
        PageRouteParams params3;
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(params, "params");
        C490060J3p c490060J3p2 = this.LIZJ;
        if (c490060J3p2 != null && (params3 = c490060J3p2.getParams()) != null) {
            str = params3.transformedUrl;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, params.transformedUrl)) {
            c490060J3p = this.LIZJ;
        } else {
            c490060J3p = null;
        }
        if (this.LIZJ == null) {
            strRelease = "mCache is null";
        } else if (c490060J3p == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mCache url: ");
            C490060J3p c490060J3p3 = this.LIZJ;
            if (c490060J3p3 != null && (params2 = c490060J3p3.getParams()) != null) {
                str2 = params2.transformedUrl;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(", param url: ");
            sb.append(params.transformedUrl);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("param url: ");
            sb2.append(StringsKt___StringsKt.take(params.transformedUrl, 300));
            strRelease = StringBuilderCache.release(sb2);
        }
        String str3 = this.LIZ;
        boolean z = true;
        Object[] objArr = new Object[1];
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getPreloadRenderView ");
        if (c490060J3p == null) {
            z = false;
        }
        sb3.append(z);
        sb3.append(' ');
        sb3.append(strRelease);
        objArr[0] = StringBuilderCache.release(sb3);
        BdpLogger.i(str3, objArr);
        if (c490060J3p != null) {
            c490060J3p.bindPageLoadingDelegate(loadingViewDelegate);
        }
        this.LIZJ = null;
        return c490060J3p;
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [X.0IsN, X.0JCN] */
    public final C490060J3p LJ(final BdpAppContext bdpAppContext, PageRouteParams pageRouteParams, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate, boolean z) {
        String first;
        AnnieXLynxModel annieXLynxModelCreateAnnieXLynxModel;
        boolean z2;
        ?? r12 = new C0JCN(bdpAppContext) { // from class: X.0IsN
            @Override // X.C0JCN
            public final String LJ() {
                return "";
            }

            @Override // X.C0JCN
            public final void LJI() {
            }

            @Override // X.C0JCN, X.InterfaceC472760IZb
            public final void LIZ() throws JSONException {
                ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).sendInspectReadyByAnnie(this.LIZLLL);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(bdpAppContext);
                Intrinsics.checkNotNullParameter(bdpAppContext, "appContext");
            }
        };
        Pair<String, AnnieXLynxModel> pair = this.LIZLLL;
        String first2 = null;
        if (pair != null) {
            first = pair.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, pageRouteParams.transformedUrl)) {
            this.LIZLLL = null;
            annieXLynxModelCreateAnnieXLynxModel = pair.getSecond();
            z2 = true;
        } else {
            String str = this.LIZ;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheLynxModel: ");
            if (pair != null) {
                first2 = pair.getFirst();
            }
            sb.append(first2);
            sb.append(" params url: ");
            sb.append(StringsKt___StringsKt.take(pageRouteParams.transformedUrl, 300));
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i(str, objArr);
            annieXLynxModelCreateAnnieXLynxModel = ((AnnieContainerContextService) bdpAppContext.getService(AnnieContainerContextService.class)).createAnnieXLynxModel(pageRouteParams.transformedUrl);
            z2 = false;
        }
        C490060J3p c490060J3p = new C490060J3p(bdpAppContext, pageRouteParams, annieXLynxModelCreateAnnieXLynxModel, r12, loadingViewDelegate, z2);
        if (z) {
            c490060J3p.tryToLoad();
        }
        r12.LIZLLL = c490060J3p.getRenderViewId();
        r12.LIZ();
        String str2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Renderer created ");
        sb2.append(c490060J3p.getRenderViewId());
        sb2.append(": usePreloadModel:");
        sb2.append(z2);
        sb2.append(" path: ");
        sb2.append(pageRouteParams.getPath());
        sb2.append(", load: ");
        sb2.append(z);
        sb2.append("  ");
        sb2.append(StringsKt___StringsKt.take(pageRouteParams.transformedUrl, 300));
        BdpLogger.i(str2, StringBuilderCache.release(sb2));
        return c490060J3p;
    }

    @Override // X.C0IZX
    public final void LIZLLL(final PageRouteParams params, MiniAppFileDao fileDao, String preloadId, final MiniAppContext miniAppContext, PreloadEntryType.PreloadApp enterType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        if (miniAppContext == null) {
            return;
        }
        ((BdpBulletService) BdpManager.getInst().getService(BdpBulletService.class)).ensureEnvInit(miniAppContext.getApplicationContext());
        Lazy lazy = BdpAnnieConfig.LIZ;
        if (BdpAnnieConfig.LIZ(fileDao.metaInfo.appId)) {
            ((JsRuntimeService) miniAppContext.getService(JsRuntimeService.class)).loadJsRuntime().getOrNull();
        }
        if (((Boolean) BdpAnnieConfig.LJ.getValue()).booleanValue()) {
            BdpPool.urgentRunOnMain(new Runnable(this) { // from class: X.0IsM
                public CallbackRunnable _d_p;
                public final /* synthetic */ C484380IsL b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    if (((MiniAppViewService) miniAppContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentRenderType() == RenderType.ANNIE) {
                        BdpLogger.i(this.b.LIZ, "curRenderView has setup, skip preload");
                        return;
                    }
                    C484380IsL c484380IsL = this.b;
                    Integer numValueOf = null;
                    c484380IsL.LIZJ = c484380IsL.LJ(miniAppContext, params, null, true);
                    String str = this.b.LIZ;
                    Object[] objArr = new Object[1];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("urgent create mCacheRenderView: ");
                    C490060J3p c490060J3p = this.b.LIZJ;
                    if (c490060J3p != null) {
                        numValueOf = Integer.valueOf(c490060J3p.getRenderViewId());
                    }
                    sb.append(numValueOf);
                    objArr[0] = StringBuilderCache.release(sb);
                    BdpLogger.i(str, objArr);
                }
            }, "preloadLynxView");
        } else {
            BdpPool.runOnMainQuickly(new ALambdaS285S0300000_11(this, miniAppContext, params, 2));
        }
    }
}
