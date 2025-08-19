package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0U2M, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2M extends LogicComponent<InterfaceC740660Suj> implements InterfaceC740660Suj, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680160QfL b;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditStickerActionInterceptComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC740660Suj
    public final void LJJZ() {
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null) {
            c0u2nS0.LJJZ();
        }
    }

    @Override // X.InterfaceC740660Suj
    public final void Pp() {
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null) {
            c0u2nS0.Mm();
        }
    }

    public final C0U2N s0() {
        return (C0U2N) this.b.getValue(this, c[0]);
    }

    @Override // X.InterfaceC740660Suj
    public final boolean ur0() {
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null && c0u2nS0.e6()) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0U2M.class, "socialTextApi", "getSocialTextApi()Lcom/ss/android/ugc/aweme/social/camera/text/apicomponent/InfiniSocialTextAdapterRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.InterfaceC740660Suj
    public final void LLF(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null) {
            c0u2nS0.LLF(childDiContainer);
        }
    }

    public C0U2M(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, C0U2N.class);
    }

    @Override // X.InterfaceC740660Suj
    public final boolean RD0(ObjectContainer childDiContainer) {
        Intrinsics.checkNotNullParameter(childDiContainer, "childDiContainer");
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null && c0u2nS0.N9(childDiContainer)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC740660Suj
    public final boolean ld1(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C0U2N c0u2nS0 = s0();
        if (c0u2nS0 != null && c0u2nS0.S70(from)) {
            return true;
        }
        return false;
    }
}
