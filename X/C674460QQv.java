package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPublish;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674460QQv extends LogicComponent<InterfaceC674480QQx> implements InterfaceC674480QQx, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C674460QQv b;
    public final List<String> c;
    public final String d;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        IFlowControlUIPublish[] iFlowControlUIPublishArrLIZIZ;
        super.onCreate();
        InterfaceC674290QQe interfaceC674290QQeLIZLLL = C763150Tpu.LIZIZ.LIZLLL();
        if (interfaceC674290QQeLIZLLL != null && (iFlowControlUIPublishArrLIZIZ = interfaceC674290QQeLIZLLL.LIZIZ()) != null) {
            for (IFlowControlUIPublish iFlowControlUIPublish : iFlowControlUIPublishArrLIZIZ) {
                C2268221DjV.LIZ().LJL().LJIILIIL(iFlowControlUIPublish);
                ((ArrayList) this.c).add(iFlowControlUIPublish.getUITag());
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Iterator<String> it = this.c.iterator();
        while (it.hasNext()) {
            C2268221DjV.LIZ().LJL().LJIIL(it.next());
        }
    }

    public C674460QQv(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new ArrayList();
        this.d = "InfiniPublishFlowControlComponent";
    }
}
