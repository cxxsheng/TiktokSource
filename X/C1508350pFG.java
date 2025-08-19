package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBridgeCall;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508350pFG implements IBDXBridgeContext {
    public final InterfaceC1508370pFI LIZ;
    public final BaseBridgeCall<?> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final PlatformType LJ;
    public final C1508360pFH LJFF;
    public final String LJI;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final View getEngineView() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final Activity getOwnerActivity() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final BaseBridgeCall<?> getBridgeCall() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final String getCallId() {
        return this.LJI;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getContainerID() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final JSEventDelegate getJsEventDelegate() {
        return this.LJFF;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getNamespace() {
        return this.LIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final PlatformType getPlatformType() {
        return this.LJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ.LIZ(map, eventName);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0pFH] */
    public C1508350pFG(C1GCT piaBridge, WebBridgeCall bridgeCall, String namespace) {
        Intrinsics.checkNotNullParameter(piaBridge, "piaBridge");
        Intrinsics.checkNotNullParameter(bridgeCall, "bridgeCall");
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        this.LIZ = piaBridge;
        this.LIZIZ = bridgeCall;
        this.LIZJ = namespace;
        this.LIZLLL = "";
        this.LJ = bridgeCall.LJJIL;
        this.LJFF = new JSEventDelegate() { // from class: X.0pFH
            @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                this.LIZ.LIZ.LIZ(map, eventName);
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.LJI = string;
    }
}
