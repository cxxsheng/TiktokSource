package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694810R7c extends LogicComponent<InterfaceC694820R7d> implements InterfaceC694820R7d, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C694810R7c b;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "StickerLoggerComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C737430SpW.LIZIZ = C019R.LIZ();
        C737430SpW.LIZ = new InterfaceC699930RQu() { // from class: X.0R7b
            @Override // X.InterfaceC699930RQu
            public final void LIZ(Throwable th) {
                C1G59.LJIIIZ(C418520GMl.LIZIZ, th);
            }

            @Override // X.InterfaceC699930RQu
            public final void d(String str) {
                C1G59.LIZJ(C418520GMl.LIZIZ, str);
            }

            @Override // X.InterfaceC699930RQu
            public final void e(String str) {
                C1G59.LJI(C418520GMl.LIZIZ, str);
            }

            @Override // X.InterfaceC699930RQu
            public final void i(String str) {
                C1G59.LJIILIIL(C418520GMl.LIZIZ, str);
            }

            @Override // X.InterfaceC699930RQu
            public final void w(String str) {
                C1G59.LJIJ(C418520GMl.LIZIZ, str);
            }
        };
    }

    public C694810R7c(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
    }
}
