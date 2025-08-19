package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.clientai.ClientAiPredictResult;
import com.ss.android.ugc.tools.clientai.ToolsClientAiData;
import com.ss.android.ugc.tools.clientai.ToolsClientAiMobHelper;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C731090SfI extends LogicComponent<InterfaceC731000Sf9> implements InterfaceC731000Sf9, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final String b;
    public final ToolsClientAiData c;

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
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC731000Sf9
    public final void T6() {
        ClientAiPredictResult clientAiPredictResult = this.c.b;
        if (clientAiPredictResult != null) {
            clientAiPredictResult.c = true;
        }
    }

    @Override // X.InterfaceC731000Sf9
    public final void le() {
        ClientAiPredictResult clientAiPredictResult = this.c.a;
        if (clientAiPredictResult != null) {
            clientAiPredictResult.c = true;
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        ClientAiPredictResult clientAiPredictResult;
        super.onDestroy();
        ClientAiPredictResult clientAiPredictResult2 = this.c.a;
        if (clientAiPredictResult2 != null) {
            ToolsClientAiMobHelper.LIZ(clientAiPredictResult2);
        }
        if (C703630Rc6.LIZ() && (clientAiPredictResult = this.c.b) != null) {
            ToolsClientAiMobHelper.LIZ(clientAiPredictResult);
        }
    }

    @Override // X.InterfaceC731000Sf9
    public final void Ha(ClientAiPredictResult toolsClientAiPredictResult) {
        Intrinsics.checkNotNullParameter(toolsClientAiPredictResult, "toolsClientAiPredictResult");
        ToolsClientAiData toolsClientAiData = this.c;
        if (toolsClientAiData.b == null) {
            toolsClientAiData.b = toolsClientAiPredictResult;
        }
    }

    public C731090SfI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "ToolsClientAiComponent";
        this.c = new ToolsClientAiData(null, null);
    }

    @Override // X.InterfaceC731000Sf9
    public final void Ad(ClientAiPredictResult toolsClientAiPredictResult) {
        Intrinsics.checkNotNullParameter(toolsClientAiPredictResult, "toolsClientAiPredictResult");
        ToolsClientAiData toolsClientAiData = this.c;
        ClientAiPredictResult clientAiPredictResult = toolsClientAiData.a;
        if (clientAiPredictResult == null || !clientAiPredictResult.b) {
            toolsClientAiData.a = toolsClientAiPredictResult;
        }
    }
}
