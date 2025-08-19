package X;

import Y.AObjectS286S0100000_16;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Toa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762330Toa extends UIStateComponent<InterfaceC533860Kpx, C415400GAl, C1256804p9> implements InterfaceC680210QfQ, InterfaceC533860Kpx, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final Lazy h;
    public final String i;
    public final Function0<C415400GAl> j;
    public final Function0<C1256804p9> k;
    public final C679470QeE l;

    /* renamed from: m, reason: collision with root package name */
    public final C694510R5y<Unit> f2288m;
    public final C694510R5y n;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.l;
    }

    @Override // X.InterfaceC533860Kpx
    public final C694510R5y f2() {
        return this.n;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C415400GAl> getDefaultStates() {
        return this.j;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1256804p9> getSceneActions() {
        return this.k;
    }

    @Override // X.InterfaceC533860Kpx
    public final View getBackView() {
        return s0().a;
    }

    public final C761960Tnz s0() {
        return (C761960Tnz) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C762330Toa.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C762330Toa.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C762330Toa.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C762330Toa.class, "infiniExitStateDialogApi", "getInfiniExitStateDialogApi()Lcom/ss/android/ugc/aweme/tools/infini/exit/v2/InfiniExitStateDialogApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.a.hide(s0());
        return true;
    }

    public C762330Toa(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e2j;
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0GOD.class);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 796));
        this.i = "InfiniTitleBarComponent";
        this.j = new ALambdaS849S0100000_18(this, 793);
        this.k = new ALambdaS849S0100000_18(this, 795);
        this.l = new C679470QeE(AreaType.EDITOR_TOP, PermanentType.ENABLE, AreaPriority.DEFAULT);
        C694510R5y<Unit> c694510R5y = new C694510R5y<>();
        this.f2288m = c694510R5y;
        this.n = c694510R5y;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != UIAreaManagerReason.FirstActive && reason != UIAreaManagerReason.UnifyAIGCLoadingPermanent) {
            if (!this.a.isAdded(s0())) {
                this.a.add(this.c, s0(), "InfiniTitleBarScene");
            }
            this.a.show(s0());
            return true;
        }
        if (!this.a.isAdded(s0())) {
            this.a.add(this.c, s0(), "InfiniTitleBarScene");
        }
        this.a.show(s0());
        ((InfiniWindowsPreviewApi) this.e.getValue(this, o[1])).f9().observe(this, new AObjectS286S0100000_16(this, 574));
        return true;
    }
}
