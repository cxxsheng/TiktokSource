package X;

import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.lynxcontainer.LynxContainerScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764150TrW extends UISlotComponent<InterfaceC764140TrV, LynxContainerScene, C764160TrX, C764170TrY> implements InterfaceC764140TrV, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Function0<C764160TrX> b;
    public final Function0<C764170TrY> c;
    public final String d;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C764160TrX> getDefaultStates() {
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

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C764170TrY> getSceneActions() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C764150TrW(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = AFLambdaS316S0000000_18.get$arr$(465);
        this.c = AFLambdaS316S0000000_18.get$arr$(466);
        this.d = "LynxContainerComponent";
    }
}
