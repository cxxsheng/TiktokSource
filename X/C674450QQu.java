package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIPreview;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674450QQu extends LogicComponent<InterfaceC674490QQy> implements InterfaceC674490QQy, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final C674450QQu b;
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
        IFlowControlUIPreview[] iFlowControlUIPreviewArrLJFF;
        super.onCreate();
        InterfaceC674290QQe interfaceC674290QQeLIZLLL = C763150Tpu.LIZIZ.LIZLLL();
        if (interfaceC674290QQeLIZLLL != null && (iFlowControlUIPreviewArrLJFF = interfaceC674290QQeLIZLLL.LJFF()) != null) {
            for (IFlowControlUIPreview iFlowControlUIPreview : iFlowControlUIPreviewArrLJFF) {
                C2268221DjV.LIZ().LJL().LJIIIIZZ(iFlowControlUIPreview);
                ((ArrayList) this.c).add(iFlowControlUIPreview.getUITag());
            }
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        Iterator<String> it = this.c.iterator();
        while (it.hasNext()) {
            C2268221DjV.LIZ().LJL().LJFF(it.next());
        }
    }

    public C674450QQu(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new ArrayList();
        this.d = "InfiniPreviewFlowControlComponent";
    }
}
