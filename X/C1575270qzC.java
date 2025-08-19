package X;

import Y.ACallableS128S0200000_35;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_sheo.LokiSheoView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575270qzC implements InterfaceC1561190qcU {
    public final /* synthetic */ LokiSheoView LIZ;

    @Override // X.InterfaceC1561190qcU
    public final void LIZJ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJ();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZLLL() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJFF();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZJ();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void onStartGetResultFromGecko() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZLLL();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void onSuccessGetResultFromGecko() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJI();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZIZ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_template_from_gecko_to_forest", componentMonitorSession.LJJII).LIZJ();
            componentMonitorSession.LJIIL.add("load_template_from_gecko_to_forest");
        }
    }

    public C1575270qzC(LokiSheoView lokiSheoView) {
        this.LIZ = lokiSheoView;
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZ(String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        IComponentView iComponentViewLJIIJ;
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_template_fail_from_forest", componentMonitorSession.LJJII).LIZJ();
            componentMonitorSession.LJIIL.add("fail_load_template_from_forest");
        }
        C1519400pX5 c1519400pX5 = this.LIZ.LJIIIIZZ.getContextHolder().LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get_resource_fail: ");
            sb.append(str);
            iComponentViewLJIIJ.setFailReason(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJFF(C1561200qcV result) {
        String message;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ()) {
            LokiSheoView lokiSheoView = this.LIZ;
            if (lokiSheoView.LJIIIIZZ.LIZIZ) {
                lokiSheoView.LIZIZ(result);
                return;
            } else {
                C1561230qcY.LIZ(new ACallableS128S0200000_35(this, result, 4));
                return;
            }
        }
        LokiSheoView lokiSheoView2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sheo template resource get fail: ");
        Throwable th = result.LJ;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        lokiSheoView2.logError(StringBuilderCache.release(sb));
        this.LIZ.triggerDSLRenderDowngrade("failed to get sheo template resource");
    }

    @Override // X.InterfaceC1561190qcU
    public final void onFailGetResultFromGecko(String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        IComponentView iComponentViewLJIIJ;
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIIIIZZ.getContextHolder().getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZIZ();
        }
        C1519400pX5 c1519400pX5 = this.LIZ.LJIIIIZZ.getContextHolder().LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get_resource_fail: detail: ");
            sb.append(str);
            iComponentViewLJIIJ.setFailReason(StringBuilderCache.release(sb));
        }
    }
}
