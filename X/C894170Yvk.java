package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.search.dynamic.business.ISearchDynamicHost;
import com.ss.android.ugc.aweme.search.dynamic.core.render.loader.HydrateType;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Yvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894170Yvk implements InterfaceC894070Yva {
    public final C894160Yvj a;
    public boolean b;
    public boolean c;
    public RunnableC894220Yvp d;
    public C893950YvO e;

    @Override // X.InterfaceC894070Yva
    public final void onViewDetached() {
    }

    @Override // X.InterfaceC894070Yva
    public final String Pt() {
        if (this.c) {
            return "hydrate";
        }
        return "ssr";
    }

    @Override // X.InterfaceC894070Yva
    public final void AR() {
        if (this.b) {
            this.b = false;
            AbstractC894190Yvm abstractC894190YvmLIZIZ = this.a.j.LIZIZ();
            if (abstractC894190YvmLIZIZ != null) {
                abstractC894190YvmLIZIZ.LJJIIJZLJL();
            }
        }
        RunnableC894220Yvp runnableC894220Yvp = this.d;
        if (runnableC894220Yvp != null) {
            runnableC894220Yvp.run();
        }
    }

    public final void LIZ() {
        final C893950YvO c893950YvO;
        if (this.c || (c893950YvO = this.e) == null || !c893950YvO.LIZLLL.LJIIJJI) {
            return;
        }
        new Runnable() { // from class: X.0Yvl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C894170Yvk c894170Yvk = this.a;
                C893950YvO c893950YvO2 = c893950YvO;
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "SSRRenderLoader:hydrate");
                }
                try {
                    AbstractC894190Yvm abstractC894190YvmLIZIZ = c894170Yvk.a.j.LIZIZ();
                    if (abstractC894190YvmLIZIZ != null) {
                        abstractC894190YvmLIZIZ.LJIJJLI();
                    }
                    try {
                        TemplateData templateData = c893950YvO2.LIZIZ.getTemplateData();
                        if (templateData != null) {
                            templateData.put("is_hydrate", 1);
                        }
                        c893950YvO2.LIZ.renderSSRHydrate(c893950YvO2.LIZIZ);
                        c894170Yvk.c = true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.dy.co.ren.loa.SSRRenderLoader$renderLynxSSRHydrate$hydrateTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        c894170Yvk.a.b.f12103m.onLoadFailed(c893950YvO2.LIZ, O.C("hydrate fail: ", th.getMessage()));
                        ISearchDynamicHost iSearchDynamicHostLIZIZ = C893980YvR.LIZIZ();
                        if (iSearchDynamicHostLIZIZ != null) {
                            iSearchDynamicHostLIZIZ.LJII();
                            C881030YaY.LIZ.report("SsrRenderPipeline", null, th);
                        }
                    }
                    AbstractC894190Yvm abstractC894190YvmLIZIZ2 = c894170Yvk.a.j.LIZIZ();
                    if (abstractC894190YvmLIZIZ2 != null) {
                        abstractC894190YvmLIZIZ2.LJIJJ();
                    }
                } finally {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "SSRRenderLoader:hydrate");
                    }
                }
            }
        }.run();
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

    public C894170Yvk(C894160Yvj renderOwner) {
        Intrinsics.checkNotNullParameter(renderOwner, "renderOwner");
        this.a = renderOwner;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        Intrinsics.checkNotNullParameter(templateBundle, "templateBundle");
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    public final void LIZIZ(Integer num) {
        AnnieXLynxView annieXLynxView;
        int value = HydrateType.AfterBind.getValue();
        if (num != null && num.intValue() == value) {
            LIZ();
            return;
        }
        int value2 = HydrateType.AfterFirstScreen.getValue();
        if (num != null && num.intValue() == value2) {
            C893950YvO c893950YvO = this.e;
            if (c893950YvO == null || (annieXLynxView = c893950YvO.LIZ) == null) {
                return;
            }
            this.d = new RunnableC894220Yvp(annieXLynxView, this);
            return;
        }
        LIZ();
    }

    @Override // X.InterfaceC894070Yva
    public final void Uk(C893950YvO data) {
        C893950YvO c893950YvO;
        Intrinsics.checkNotNullParameter(data, "data");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "SSRRenderLoader:renderTemplate");
        }
        try {
            AbstractC894190Yvm abstractC894190YvmLIZIZ = this.a.j.LIZIZ();
            if (abstractC894190YvmLIZIZ != null) {
                abstractC894190YvmLIZIZ.LJJIIJ();
            }
            this.c = false;
            this.b = false;
            this.d = null;
            this.e = data;
            data.LIZ.load(data.LIZIZ, this.a.b.LIZJ(), data.LIZJ);
            AbstractC894190Yvm abstractC894190YvmLIZIZ2 = this.a.j.LIZIZ();
            if (abstractC894190YvmLIZIZ2 != null) {
                abstractC894190YvmLIZIZ2.LJJIII();
            }
            LIZIZ(Integer.valueOf(data.LIZLLL.LJIIL));
            this.b = true;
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
                TraceEvent.endSection(0L, "SSRRenderLoader:renderTemplate");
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
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
        C894120Yvf.LIZ(this, context, str, str2, f, f2, transformer, completionHandler);
    }
}
