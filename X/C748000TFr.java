package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.guide.InfiniLooadingDialog;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748000TFr extends LogicComponent<InterfaceC748010TFs> implements InterfaceC680210QfQ, InterfaceC748010TFs, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final InfiniLooadingDialog b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (this.b.isShowing()) {
            this.b.showOrHideLoading(false);
        }
    }

    public C748000TFr(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new InfiniLooadingDialog(C2274291DtI.LJFF(this));
        this.c = "InfiniLoadingComponent";
    }
}
