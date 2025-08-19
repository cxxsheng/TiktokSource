package X;

import Y.ACallableS128S0200000_35;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_lynx.LokiLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0qzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1575260qzB implements InterfaceC1561190qcU {
    public final /* synthetic */ LokiLynxView LIZ;

    @Override // X.InterfaceC1561190qcU
    public final void LIZJ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJ();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZLLL() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJFF();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZJ();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void onStartGetResultFromGecko() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZLLL();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void onSuccessGetResultFromGecko() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJI();
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZIZ() {
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_template_from_gecko_to_forest", componentMonitorSession.LJJII).LIZJ();
            componentMonitorSession.LJIIL.add("load_template_from_gecko_to_forest");
        }
    }

    public C1575260qzB(LokiLynxView lokiLynxView) {
        this.LIZ = lokiLynxView;
    }

    @Override // X.InterfaceC1561190qcU
    public final void onFailGetResultFromGecko(String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        IComponentView iComponentViewLJIIJ;
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LIZIZ();
        }
        C1519400pX5 c1519400pX5 = this.LIZ.LJIILJJIL.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gecko get_resource_fail: ");
            sb.append(str);
            iComponentViewLJIIJ.setFailReason(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LIZ(String str) {
        InterfaceC21510018zv interfaceC21510018zv;
        IComponentView iComponentViewLJIIJ;
        LokiComponentMonitorSession componentMonitorSession = this.LIZ.LJIILJJIL.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "load_template_fail_from_forest", componentMonitorSession.LJJII).LIZJ();
            componentMonitorSession.LJIIL.add("fail_load_template_from_forest");
        }
        C1519400pX5 c1519400pX5 = this.LIZ.LJIILJJIL.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cdn get_resource_fail: ");
            sb.append(str);
            iComponentViewLJIIJ.setFailReason(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1561190qcU
    public final void LJFF(C1561200qcV result) {
        InterfaceC21510018zv interfaceC21510018zv;
        final IComponentView iComponentViewLJIIJ;
        InterfaceC21510018zv interfaceC21510018zv2;
        C1574080qxH componentConfig;
        String message;
        String message2;
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ()) {
            LokiLynxView lokiLynxView = this.LIZ;
            if (lokiLynxView.LJIILJJIL.LIZJ) {
                lokiLynxView.LJ(result);
                return;
            } else {
                C1561230qcY.LIZ(new ACallableS128S0200000_35(this, result, 2));
                return;
            }
        }
        C1575250qzA c1575250qzA = this.LIZ.LJI;
        if (c1575250qzA != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResourceLoader template load error, ");
            Throwable th = result.LJ;
            if (th != null) {
                message2 = th.getMessage();
            } else {
                message2 = null;
            }
            sb.append(message2);
            c1575250qzA.onReceivedError(new LynxError(StringBuilderCache.release(sb), -100));
        }
        C1519400pX5 c1519400pX5 = this.LIZ.LJIILJJIL.LJIIJ.LIZ;
        if (c1519400pX5 != null && (interfaceC21510018zv2 = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (componentConfig = interfaceC21510018zv2.getComponentConfig()) != null && !componentConfig.LIZIZ) {
            LokiLynxView lokiLynxView2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("开始加载lynx模板 loadResource失败，不主动释放LynxView。");
            Throwable th2 = result.LJ;
            if (th2 != null) {
                message = th2.getMessage();
            } else {
                message = null;
            }
            sb2.append(message);
            lokiLynxView2.LIZLLL(StringBuilderCache.release(sb2), null);
            return;
        }
        C1519400pX5 c1519400pX52 = this.LIZ.LJIILJJIL.LJIIJ.LIZ;
        if (c1519400pX52 == null || (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX52.LIZ(InterfaceC21510018zv.class)) == null || (iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ()) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(iComponentViewLJIIJ.realView(), new Runnable() { // from class: X.18Ta
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iComponentViewLJIIJ.destroy();
            }
        });
    }
}
