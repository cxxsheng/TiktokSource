package X;

import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C8B, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C8B {
    public static final InterfaceC292650BSi LIZ() {
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        return (InterfaceC292650BSi) C312660C7h.LIZ().LIZ(InterfaceC292650BSi.class);
    }

    @Deprecated(message = "改通过PlatformMultiLinkWidget去获取连线服务，需针对LIVE_MULTI_LINK_COMPONENT_SCOPE_SERVICE_ENABLE开关双写")
    public static final <T extends InterfaceC271140AdB> T LIZIZ(Class<T> serviceType) {
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        InterfaceC268520AXn interfaceC268520AXnLIZ = C312660C7h.LIZ().LIZ(C0C8G.class);
        if (interfaceC268520AXnLIZ instanceof InterfaceC271140AdB) {
            return (T) interfaceC268520AXnLIZ;
        }
        return null;
    }
}
