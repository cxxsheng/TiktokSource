package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.salamander.ability.RtsBridge;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.tasm.LynxView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pZG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520750pZG extends BaseBDXBridgeContext {
    public final LynxView LIZ;
    public final JSEventDelegate LIZIZ;
    public final PlatformType LIZJ;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final JSEventDelegate getJsEventDelegate() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final PlatformType getPlatformType() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1520750pZG(String containerID, AnnieXLynxView view, RtsBridge jsEventDelegate, String namespace) {
        super(containerID, view, namespace);
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(jsEventDelegate, "jsEventDelegate");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LIZ = view;
        this.LIZIZ = jsEventDelegate;
        this.LIZJ = PlatformType.LYNX;
    }
}
