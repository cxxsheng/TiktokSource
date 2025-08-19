package X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.search.dynamic.ab.DynamicCardCheckSwitch;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.lifecycle.RenderEngineLifecycle;
import com.ss.android.ugc.aweme.search.dynamic.core.monitor.DefaultPerformanceMonitor;
import com.ss.android.ugc.aweme.search.dynamic.core.render.RenderType;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.ReuseRenderLoader;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.utils.DynamicOptAB;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894160Yvj extends RenderEngineLifecycle {
    public final DynamicCardContext b;
    public final Map<RenderType, InterfaceC894070Yva> c;
    public boolean d;
    public boolean e;
    public C893950YvO f;
    public boolean g;
    public boolean h;
    public InterfaceC894070Yva i;
    public final DefaultPerformanceMonitor j;
    public volatile boolean k;

    public final ThreadStrategyForRendering LJIILLIIL() {
        AnnieXLynxView annieXLynxView;
        C893950YvO c893950YvO = this.f;
        if (c893950YvO != null && (annieXLynxView = c893950YvO.LIZ) != null) {
            return annieXLynxView.getThreadStrategyForRendering();
        }
        return null;
    }

    public final InterfaceC894070Yva LJIILL() {
        C893950YvO c893950YvO = this.f;
        if (c893950YvO != null) {
            if (this.e) {
                return LJIIZILJ(RenderType.CONTEXT_FREE);
            }
            if (this.d) {
                Intrinsics.checkNotNull(c893950YvO);
                if (c893950YvO.LIZLLL.LJIIJJI) {
                    return LJIIZILJ(RenderType.SSR);
                }
                return LJIIZILJ(RenderType.NORMAL);
            }
            return LJIIZILJ(RenderType.REUSE);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void LJIJ() {
        AnnieXLynxModel annieXLynxModel;
        AnnieXLynxModel annieXLynxModel2;
        AnnieXLynxView annieXLynxView;
        String url;
        AnnieXLynxModel annieXLynxModel3;
        if (!DynamicOptAB.LIZIZ && LJIILLIIL() == ThreadStrategyForRendering.MULTI_THREADS && DynamicTool.LIZ()) {
            Uri originalUri = null;
            if (DynamicTool.LIZIZ() && !TraceEvent.enableTrace()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("syncFlush: ");
                C893950YvO c893950YvO = this.f;
                if (c893950YvO != null && (annieXLynxModel3 = c893950YvO.LIZIZ) != null) {
                    url = annieXLynxModel3.getUrl();
                } else {
                    url = null;
                }
                sb.append(url);
                StringBuilderCache.release(sb);
            }
            if (DynamicTool.LIZIZ()) {
                TraceEvent.beginSection(0L, "RenderChoreographer.syncFlush");
            }
            try {
                AbstractC894190Yvm abstractC894190YvmLIZIZ = this.b.g.LIZIZ();
                if (abstractC894190YvmLIZIZ != null) {
                    abstractC894190YvmLIZIZ.LJIJI();
                }
                C893950YvO c893950YvO2 = this.f;
                if (c893950YvO2 != null && (annieXLynxView = c893950YvO2.LIZ) != null) {
                    annieXLynxView.syncFlush();
                }
                AbstractC894190Yvm abstractC894190YvmLIZIZ2 = this.b.g.LIZIZ();
                if (abstractC894190YvmLIZIZ2 != null) {
                    abstractC894190YvmLIZIZ2.LJIJ();
                }
                if (DynamicTool.LIZIZ()) {
                    Pair[] pairArr = new Pair[2];
                    C893950YvO c893950YvO3 = this.f;
                    if (c893950YvO3 != null && (annieXLynxModel2 = c893950YvO3.LIZIZ) != null) {
                        originalUri = annieXLynxModel2.getOriginalUri();
                    }
                    pairArr[0] = TuplesKt.to("schema", String.valueOf(originalUri));
                    pairArr[1] = TuplesKt.to("sessionid", String.valueOf(this.b.LIZLLL()));
                    TraceEvent.endSection(0L, "RenderChoreographer.syncFlush", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr));
                }
            } catch (Throwable th) {
                if (DynamicTool.LIZIZ()) {
                    Pair[] pairArr2 = new Pair[2];
                    C893950YvO c893950YvO4 = this.f;
                    if (c893950YvO4 != null && (annieXLynxModel = c893950YvO4.LIZIZ) != null) {
                        originalUri = annieXLynxModel.getOriginalUri();
                    }
                    pairArr2[0] = TuplesKt.to("schema", String.valueOf(originalUri));
                    pairArr2[1] = TuplesKt.to("sessionid", String.valueOf(this.b.LIZLLL()));
                    TraceEvent.endSection(0L, "RenderChoreographer.syncFlush", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr2));
                }
                throw th;
            }
        }
    }

    public C894160Yvj(DynamicCardContext cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.b = cardContext;
        this.c = new LinkedHashMap();
        this.d = true;
        this.j = cardContext.g;
        this.k = true;
    }

    public final InterfaceC894070Yva LJIIZILJ(RenderType renderType) {
        InterfaceC894070Yva c894170Yvk = (InterfaceC894070Yva) ((LinkedHashMap) this.c).get(renderType);
        if (c894170Yvk == null) {
            int i = C894200Yvn.LIZ[renderType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            c894170Yvk = new InterfaceC894070Yva(this) { // from class: X.0Yvh
                                public final C894160Yvj a;

                                @Override // X.InterfaceC894070Yva
                                public final void AR() {
                                }

                                @Override // X.InterfaceC894070Yva
                                public final String Pt() {
                                    return "contextFree";
                                }

                                @Override // X.InterfaceC894070Yva
                                public final void onViewDetached() {
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                                    IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                                    IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                                    IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                                    IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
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
                                public final void onTimingSetup(Map<String, Object> map) {
                                    IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final String shouldRedirectImageUrl(String str) {
                                    return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(this, "renderOwner");
                                    this.a = this;
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                    Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
                                    IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                }

                                @Override // X.InterfaceC894070Yva
                                public final void Uk(C893950YvO data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    if (DynamicTool.LIZIZ()) {
                                        TraceEvent.beginSection(0L, "ContextFreeRenderLoader:renderTemplate");
                                    }
                                    try {
                                        if (data.LIZLLL.LJIJJLI) {
                                            C894280Yvv.LIZ(data.LIZ, null);
                                        }
                                        try {
                                            AnnieXLynxView annieXLynxView = data.LIZ;
                                            IAnnieXLifeCycle iAnnieXLifeCycle = data.LIZJ;
                                            annieXLynxView.LJIIJ(data.LIZIZ, this.a.b.LIZJ(), iAnnieXLifeCycle);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.co.ren.loa.con68", "rentem", "java/lang/Exception", ProfileManager.VERSION);
                                            EnsureManager.ensureNotReachHere(e, "flushAllStickyEvents error");
                                        }
                                    } finally {
                                        if (DynamicTool.LIZIZ()) {
                                            TraceEvent.endSection(0L, "ContextFreeRenderLoader:renderTemplate");
                                        }
                                    }
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                    IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadFail(Uri uri, Throwable th) {
                                    C894120Yvf.LIZIZ(this, uri, th);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                                    IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                                    IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTemplateReady(String resFrom, boolean z) {
                                    Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                                    IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onModuleMethodInvoked(String str, String str2, int i2) {
                                    IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i2);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                                    IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                                }

                                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                    C894120Yvf.LIZ(this, context, str, str2, f, f2, transformer, completionHandler);
                                }
                            };
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        c894170Yvk = new ReuseRenderLoader(this);
                    }
                } else {
                    c894170Yvk = new C894170Yvk(this);
                }
            } else {
                c894170Yvk = new InterfaceC894070Yva(this) { // from class: X.0Yve
                    public final C894160Yvj a;
                    public String b;

                    @Override // X.InterfaceC894070Yva
                    public final void AR() {
                    }

                    @Override // X.InterfaceC894070Yva
                    public final void onViewDetached() {
                    }

                    @Override // X.InterfaceC894070Yva
                    public final String Pt() {
                        return this.b;
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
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
                    public final void onTimingSetup(Map<String, Object> map) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final String shouldRedirectImageUrl(String str) {
                        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "renderOwner");
                        this.a = this;
                        this.b = "";
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
                        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                    }

                    @Override // X.InterfaceC894070Yva
                    public final void Uk(C893950YvO data) {
                        FragmentActivity activity;
                        C893950YvO c893950YvO;
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (DynamicTool.LIZIZ()) {
                            TraceEvent.beginSection(0L, "NormalRenderLoader:renderTemplate");
                        }
                        try {
                            ContextProviderFactory contextProviderFactoryLIZJ = this.a.b.LIZJ();
                            Fragment fragment = this.a.b.c.c.LJIIIZ;
                            String string = null;
                            if (fragment != null) {
                                activity = fragment.getActivity();
                            } else {
                                activity = null;
                            }
                            C893940YvN c893940YvNLIZ = C894060YvZ.LIZ(activity);
                            if (c893940YvNLIZ != null) {
                                Uri originalUri = data.LIZIZ.getOriginalUri();
                                if (originalUri != null) {
                                    string = originalUri.toString();
                                }
                                TemplateBundle templateBundleYk1 = c893940YvNLIZ.Yk1(string, this.a.b.d);
                                if (templateBundleYk1 != null) {
                                    if (!templateBundleYk1.isElementBundleValid()) {
                                        this.b = "createWithNormalBundle";
                                    } else {
                                        this.b = "createWithTreeBundle";
                                    }
                                    contextProviderFactoryLIZJ.registerHolder(TemplateBundle.class, templateBundleYk1);
                                }
                            }
                            TemplateData templateData = data.LIZIZ.getTemplateData();
                            if (templateData != null) {
                                templateData.put("is_from_reload", Boolean.FALSE);
                            }
                            data.LIZ.LJIJ(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ, data.LIZLLL.LJIJI);
                            C894160Yvj c894160Yvj = this.a;
                            c894160Yvj.getClass();
                            if (DynamicTool.LIZ() && (c893950YvO = c894160Yvj.f) != null && c893950YvO.LIZLLL.LIZ && c894160Yvj.k) {
                                C1186340grt.LIZIZ("RenderChoreographer.startLynxRuntime");
                                c894160Yvj.k = false;
                                c893950YvO.LIZ.startLynxRuntime();
                            }
                            this.a.LJIJ();
                        } finally {
                            if (DynamicTool.LIZIZ()) {
                                TraceEvent.endSection(0L, "NormalRenderLoader:renderTemplate");
                            }
                        }
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFail(Uri uri, Throwable th) {
                        C894120Yvf.LIZIZ(this, uri, th);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTemplateReady(String resFrom, boolean z) {
                        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onModuleMethodInvoked(String str, String str2, int i2) {
                        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i2);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
                    }

                    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                        C894120Yvf.LIZ(this, context, str, str2, f, f2, transformer, completionHandler);
                    }
                };
            }
        }
        this.c.put(renderType, c894170Yvk);
        return c894170Yvk;
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.lifecycle.RenderEngineLifecycle, X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        super.onReceivedError(annieXLynxView, lynxError);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.lifecycle.RenderEngineLifecycle, X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        this.h = true;
        super.onLoadUriSuccess(uri, annieXLynxView);
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.lifecycle.RenderEngineLifecycle, X.C894320Yvz, com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        if (DynamicCardCheckSwitch.LIZ()) {
            this.h = false;
        }
        super.onLoadFail(uri, e);
    }
}
