package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0E, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0E extends UIGroupLogicComponent<InfiniBusinessRootApi> implements InfiniBusinessRootApi, InterfaceC1882870yzK {
    public AbstractC2274651Dts j;
    public boolean k;
    public final InterfaceC756950Tfu l;

    /* renamed from: m, reason: collision with root package name */
    public final int f2127m;
    public final String n;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.f2127m;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.n;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final Pair<Integer, Integer> getRootSize() {
        AbstractC2274651Dts abstractC2274651Dts = this.j;
        Intrinsics.checkNotNull(abstractC2274651Dts);
        View view = abstractC2274651Dts.getView();
        return TuplesKt.to(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void enableSaveInstanceState(boolean z) {
        this.k = z;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        this.j = childComponentsContainer;
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void saveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.k) {
            this.l.LIZ(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0S0E(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene, diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.k = true;
        this.l = (InterfaceC756950Tfu) getDiContainer().LJII(null, InterfaceC756950Tfu.class);
        this.f2127m = R.layout.__res_0x7f0d2dea;
        this.n = "EmptyInfiniBusinessRootComponent";
    }
}
