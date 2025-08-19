package X;

import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386490m4i extends UISlotComponent<C0TC3, C0S0O, C2066007wN, C1386450m4e> implements C0TC3, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public final ObjectContainer a;
    public final Function0<C2066007wN> b;
    public final Function0<C1386450m4e> c;
    public final String d;

    @Override // X.C0TC3
    public final void CY0() {
    }

    @Override // X.C0TC3
    public final void G0() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2066007wN> getDefaultStates() {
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
    public final Function0<C1386450m4e> getSceneActions() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1386490m4i(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = AFLambdaS300S0000000_4.get$arr$(922);
        this.c = new ALambdaS860S0100000_29(this, 716);
        this.d = "DefaultBottomBarComponent";
    }
}
