package X;

import android.view.MotionEvent;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.core.root.TouchForbidFrameLayout;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sc6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C729110Sc6 extends LogicComponent<InterfaceC760660Tlt> implements InterfaceC680210QfQ, InterfaceC760660Tlt, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final String b;
    public TouchForbidFrameLayout c;
    public final C694510R5y<MotionEvent> d;
    public final C694510R5y<MotionEvent> e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC760660Tlt
    public final C694510R5y f21() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        TouchForbidFrameLayout touchForbidFrameLayout = this.c;
        if (touchForbidFrameLayout != null) {
            touchForbidFrameLayout.setOnTouchEventListener(new InterfaceC2141408Kj() { // from class: X.0Sc7
                @Override // X.InterfaceC2141408Kj
                public final void onDown(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    this.LIZ.d.LJI(ev);
                }

                @Override // X.InterfaceC2141408Kj
                public final void onUp(MotionEvent ev) {
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    this.LIZ.e.LJI(ev);
                }
            });
        }
    }

    public C729110Sc6(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniGlobalGestureComponent";
        this.d = new C694510R5y<>();
        this.e = new C694510R5y<>();
    }

    @Override // X.InterfaceC760660Tlt
    public final void rp(String from, boolean z) {
        Intrinsics.checkNotNullParameter(from, "from");
        TouchForbidFrameLayout touchForbidFrameLayout = this.c;
        if (touchForbidFrameLayout != null) {
            Intrinsics.checkNotNull(touchForbidFrameLayout, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.core.root.TouchForbidFrameLayout");
            touchForbidFrameLayout.setForbid(z);
            touchForbidFrameLayout.setSetForbidFrom(from);
        }
    }
}
