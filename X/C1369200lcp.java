package X;

import Y.AObjectS289S0100000_29;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0lcp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369200lcp extends LogicComponent<InfiniFilterApi> implements InfiniFilterApi, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Ik(InterfaceC741680SwN pack, FilterBean filterBean, float f) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(filterBean, "filterBean");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Uy(InterfaceC741680SwN pack, FilterBean filterBean, long j, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniFilterFeatureComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final C705340Rer<Integer> Dg0() {
        return new C705340Rer<>();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final InfiniFilterApi.ShowPanelFrom LJJLIIIJLJLI() {
        InfiniFilterApi.ShowPanelFrom showPanelFromLJJLIIIJLJLI;
        InterfaceC1369120lch interfaceC1369120lchS0 = s0();
        if (interfaceC1369120lchS0 == null || (showPanelFromLJJLIIIJLJLI = interfaceC1369120lchS0.LJJLIIIJLJLI()) == null) {
            return InfiniFilterApi.ShowPanelFrom.EDIT_PAGE;
        }
        return showPanelFromLJJLIIIJLJLI;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final boolean k9() {
        InterfaceC1369120lch interfaceC1369120lchS0 = s0();
        if (interfaceC1369120lchS0 == null || !interfaceC1369120lchS0.k9()) {
            return false;
        }
        return true;
    }

    public final InterfaceC1369120lch s0() {
        return (InterfaceC1369120lch) this.c.getValue(this, g[1]);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<Boolean> LIZLLL() {
        LiveData<Boolean> liveDataLIZLLL;
        InterfaceC1369120lch interfaceC1369120lchS0 = s0();
        if (interfaceC1369120lchS0 == null || (liveDataLIZLLL = interfaceC1369120lchS0.LIZLLL()) == null) {
            return new MutableLiveData(Boolean.FALSE);
        }
        return liveDataLIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void LJJJIL() {
        InterfaceC1369240lct interfaceC1369240lct = (InterfaceC1369240lct) this.d.getValue(this, g[2]);
        if (interfaceC1369240lct != null) {
            interfaceC1369240lct.g61();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void LLLIIIL() {
        InterfaceC1369210lcq interfaceC1369210lcq = (InterfaceC1369210lcq) this.e.getValue(this, g[3]);
        if (interfaceC1369210lcq != null) {
            interfaceC1369210lcq.LLLIIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final int Rh() {
        InterfaceC1369210lcq interfaceC1369210lcq = (InterfaceC1369210lcq) this.e.getValue(this, g[3]);
        if (interfaceC1369210lcq != null) {
            return interfaceC1369210lcq.Rh();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<Unit> V8() {
        LiveData<Unit> liveDataV8;
        InterfaceC1369240lct interfaceC1369240lct = (InterfaceC1369240lct) this.d.getValue(this, g[2]);
        if (interfaceC1369240lct == null || (liveDataV8 = interfaceC1369240lct.V8()) == null) {
            return new MutableLiveData(Unit.INSTANCE);
        }
        return liveDataV8;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final LiveData<FilterPanelTab> getCurrentTab() {
        LiveData<FilterPanelTab> currentTab;
        InterfaceC1369120lch interfaceC1369120lchS0 = s0();
        if (interfaceC1369120lchS0 == null || (currentTab = interfaceC1369120lchS0.getCurrentTab()) == null) {
            return new MutableLiveData(FilterPanelTab.FILTER);
        }
        return currentTab;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void onCancel() {
        InterfaceC1369210lcq interfaceC1369210lcq = (InterfaceC1369210lcq) this.e.getValue(this, g[3]);
        if (interfaceC1369210lcq != null) {
            interfaceC1369210lcq.onCancel();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.b.getValue(this, g[0])).Yh().observe(this, new AObjectS289S0100000_29(this, 101));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1369200lcp.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1369200lcp.class, "filterUIApi", "getFilterUIApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/ui/FilterUIApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1369200lcp.class, "filterAbilityApi", "getFilterAbilityApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterAbilityApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1369200lcp.class, "filterAdvanceApi", "getFilterAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterAdvanceApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1369200lcp.class, "filterRepoApi", "getFilterRepoApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/logic/FilterRepoApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C1369200lcp(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC1369120lch.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC1369240lct.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC1369210lcq.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC1369230lcs.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi
    public final void Sy(boolean z, InfiniFilterApi.ShowPanelFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (z) {
            InterfaceC1369120lch interfaceC1369120lchS0 = s0();
            if (interfaceC1369120lchS0 != null) {
                interfaceC1369120lchS0.gB0(from);
                return;
            }
            return;
        }
        InterfaceC1369120lch interfaceC1369120lchS02 = s0();
        if (interfaceC1369120lchS02 == null) {
            return;
        }
        interfaceC1369120lchS02.hidePanel();
    }
}
