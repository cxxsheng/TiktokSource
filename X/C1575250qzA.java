package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.lifecycle.ComponentLifecycleWrapper;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.lynx.tasm.LynxConfigInfo;
import com.lynx.tasm.LynxPerfMetric;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qzA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575250qzA extends LynxViewClient {
    public final C1573920qx1 a;
    public final InterfaceC1574630qyA b;

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageUpdate() {
        Iterator<AbstractC1574070qxG> it = this.a.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstScreen() {
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        LIZ("onFirstScreen", null);
        C1553790qQY c1553790qQYLIZLLL = this.a.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LJ++;
        }
        Iterator<AbstractC1574070qxG> it = this.a.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        C1519400pX5 c1519400pX5 = this.a.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            this.a.LJIIJ.LJ.LJIIIIZZ().onRenderSuccess(interfaceC21510018zv);
        }
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.renderFirstScreenFinish();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onRuntimeReady() {
        InterfaceC21510018zv interfaceC21510018zv;
        LIZ("onRuntimeReady", null);
        Iterator it = ((ArrayList) this.a.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        C1519400pX5 c1519400pX5 = this.a.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            this.a.LJIIJ.LJ.LJIIIIZZ().LIZIZ(interfaceC21510018zv);
        }
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJIIZILJ = System.currentTimeMillis() - componentMonitorSession.LJII;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "runtime_ready", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIIZILJ), "runtime_ready_duration");
            c1519420pX7LIZ.LIZJ();
            componentMonitorSession.LJIIL.add("runtime_ready");
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onDestroy() {
        long j;
        long j2;
        LIZ("onDestroy", null);
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "lynx_destroy", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(CollectionsKt___CollectionsKt.joinToString$default(componentMonitorSession.LJIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "all_state");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIILIIL), "load_template_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIIZILJ), "runtime_ready_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJJLI), "render_to_load_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJ), "render_first_screen_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJI), "first_screen_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIL), "load_url_success_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJJ), "total_load_duration");
            long j3 = componentMonitorSession.LIZJ;
            long j4 = -1;
            if (j3 > 0) {
                j = jCurrentTimeMillis - j3;
            } else {
                j = -1;
            }
            c1519420pX7LIZ.LIZ(Long.valueOf(j), "load_to_destroy_duration");
            long j5 = componentMonitorSession.LJII;
            if (j5 > 0) {
                j2 = jCurrentTimeMillis - j5;
            } else {
                j2 = -1;
            }
            c1519420pX7LIZ.LIZ(Long.valueOf(j2), "render_to_destroy_duration");
            long j6 = componentMonitorSession.LJIIIZ;
            if (j6 > 0) {
                j4 = jCurrentTimeMillis - j6;
            }
            c1519420pX7LIZ.LIZ(Long.valueOf(j4), "success_to_destroy_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJJ), "init_lynx_view_duration");
            c1519420pX7LIZ.LIZJ();
        }
        Iterator it = ((ArrayList) this.a.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onLoadSuccess() throws JSONException {
        InterfaceC21510018zv interfaceC21510018zv;
        C1574870qyY c1574870qyY;
        LIZ("onLoadSuccess", null);
        C1553790qQY c1553790qQYLIZLLL = this.a.LJIIJ.LJ.LIZLLL();
        if (c1553790qQYLIZLLL != null && (c1574870qyY = c1553790qQYLIZLLL.LIZ) != null) {
            c1574870qyY.LJFF++;
        }
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            componentMonitorSession.LJIIIZ = jCurrentTimeMillis;
            componentMonitorSession.LJIJJ = jCurrentTimeMillis - componentMonitorSession.LIZJ;
            componentMonitorSession.LJIJJLI = jCurrentTimeMillis - componentMonitorSession.LJII;
            componentMonitorSession.LJIL = jCurrentTimeMillis - componentMonitorSession.LIZIZ;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_url_success", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJJLI), "render_to_load_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIJJ), "total_load_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(componentMonitorSession.LJIL), "load_url_success_duration");
            c1519420pX7LIZ.LIZJ();
            componentMonitorSession.LJIIL.add("load_url_success");
        }
        Iterator it = ((ArrayList) this.a.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        C1519400pX5 c1519400pX5 = this.a.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            ComponentLifecycleWrapper componentLifecycleWrapperLJIIIIZZ = this.a.LJIIJ.LJ.LJIIIIZZ();
            JSONObject jSONObjectPut = new JSONObject().put("source", this.a.LJIIJ.LIZJ);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "JSONObject().put(\n      …rceFrom\n                )");
            componentLifecycleWrapperLJIIIIZZ.LJII(interfaceC21510018zv, jSONObjectPut);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportComponentInfo(Set<String> set) {
        super.onReportComponentInfo(set);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onReportLynxConfigInfo(LynxConfigInfo lynxConfigInfo) {
        super.onReportLynxConfigInfo(lynxConfigInfo);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onUpdatePerfReady(LynxPerfMetric lynxPerfMetric) {
        super.onUpdatePerfReady(lynxPerfMetric);
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onPageStart(String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        LIZ("onPageStart", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("url", String.valueOf(str))));
        Iterator<AbstractC1574070qxG> it = this.a.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
        Uri.parse(str);
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.renderPageStart();
        }
        LokiComponentContextHolder lokiComponentContextHolder = this.a.LJIIJ;
        C1519400pX5 c1519400pX5 = lokiComponentContextHolder.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            lokiComponentContextHolder.LJ.LJIIIIZZ().onPageStart(interfaceC21510018zv);
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onTimingSetup(Map<String, ? extends Object> timingInfo) {
        Intrinsics.checkNotNullParameter(timingInfo, "timingInfo");
        super.onTimingSetup(timingInfo);
        LIZ("onTimingSetup", null);
        JSONObject jSONObjectOptJSONObject = new JSONObject(timingInfo).optJSONObject("setup_timing");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        long jOptLong = jSONObjectOptJSONObject.optLong("load_template_end", 0L) - jSONObjectOptJSONObject.optLong("load_template_start", 0L);
        long jOptLong2 = jSONObjectOptJSONObject.optLong("create_lynx_end", 0L) - jSONObjectOptJSONObject.optLong("create_lynx_start", 0L);
        LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "setup_timing", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Long.valueOf(jOptLong), "timing_load_template_duration");
            c1519420pX7LIZ.LIZ(Long.valueOf(jOptLong2), "timing_create_lynx_duration");
            c1519420pX7LIZ.LIZJ();
            componentMonitorSession.LJIIL.add("setup_timing");
        }
    }

    @Override // com.lynx.tasm.LynxViewClient
    public final void onFirstLoadPerfReady(LynxPerfMetric lynxPerfMetric) throws JSONException {
        super.onFirstLoadPerfReady(lynxPerfMetric);
        if (lynxPerfMetric != null) {
            JSONObject jSONObject = new JSONObject();
            C1587370rIi c1587370rIi = new C1587370rIi();
            c1587370rIi.LIZ = lynxPerfMetric.getFirsPageLayout();
            c1587370rIi.LIZIZ = lynxPerfMetric.getActualFMPDuration();
            c1587370rIi.LIZJ = lynxPerfMetric.getTti();
            c1587370rIi.LIZLLL = lynxPerfMetric.getLayout();
            c1587370rIi.LJ = lynxPerfMetric.getDiffRootCreate();
            c1587370rIi.LJFF = lynxPerfMetric.getDiffSameRoot();
            c1587370rIi.LJI = lynxPerfMetric.getTasmEndDecodeFinishLoadTemplate();
            c1587370rIi.LJII = lynxPerfMetric.getTasmBinaryDecode();
            c1587370rIi.LJIIIIZZ = lynxPerfMetric.getTasmFinishLoadTemplate();
            c1587370rIi.LJIIIZ = lynxPerfMetric.getRenderPage();
            jSONObject.put("fp", c1587370rIi.LIZ);
            jSONObject.put("fmp", c1587370rIi.LIZIZ);
            jSONObject.put("tti", c1587370rIi.LIZJ);
            jSONObject.put("layout", c1587370rIi.LIZLLL);
            jSONObject.put("diffRootcreate", c1587370rIi.LJ);
            jSONObject.put("diffSameRoot", c1587370rIi.LJFF);
            jSONObject.put("tasmEndDecodeFinishLoadTemplate", c1587370rIi.LJI);
            jSONObject.put("tasmFinishLoadTemplate", c1587370rIi.LJIIIIZZ);
            jSONObject.put("tasmBinaryDecode", c1587370rIi.LJII);
            jSONObject.put("renderPage", c1587370rIi.LJIIIZ);
            LokiComponentMonitorSession componentMonitorSession = this.a.LJIIJ.getComponentMonitorSession();
            if (componentMonitorSession != null) {
                C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(null, componentMonitorSession.LJJIFFI, "first_load_perf_ready", null);
                c1519420pX7LIZ.LIZ(jSONObject, "extra_data");
                c1519420pX7LIZ.LIZJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0110  */
    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedError(com.lynx.tasm.LynxError r6) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1575250qzA.onReceivedError(com.lynx.tasm.LynxError):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String shouldRedirectImageUrl(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1575250qzA.shouldRedirectImageUrl(java.lang.String):java.lang.String");
    }

    public C1575250qzA(InterfaceC1574630qyA interfaceC1574630qyA, C1573920qx1 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = interfaceC1574630qyA;
    }

    public final void LIZ(String str, Map<String, Object> map) {
        C1519230pWo.LIZ(16, "lynx_client_process", str, this.a.LJIIJ.LJ.LJI(), null, map);
    }

    public final void LIZIZ(int i, String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        C1519400pX5 c1519400pX5 = this.a.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null) {
            this.a.LJIIJ.LJ.LJIIIIZZ().LJI(interfaceC21510018zv, new C1673790tY6(i, 1, str));
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.LynxBackgroundRuntimeClient
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        Iterator<AbstractC1574070qxG> it = this.a.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().getClass();
        }
    }

    @Override // com.lynx.tasm.LynxViewClient, com.lynx.tasm.behavior.ImageInterceptor
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        LIZ("loadImage", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("src", String.valueOf(str2))));
    }
}
