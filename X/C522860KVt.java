package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C522860KVt implements IBDXBridgeContext {
    public final BaseBridgeCall<?> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PlatformType LIZLLL;
    public final C518490KEy LJ;
    public final String LJFF;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final View getEngineView() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public Activity getOwnerActivity() {
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final BaseBridgeCall<?> getBridgeCall() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final String getCallId() {
        return this.LJFF;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getContainerID() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final JSEventDelegate getJsEventDelegate() {
        return this.LJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getNamespace() {
        return this.LIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final PlatformType getPlatformType() {
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0KEy] */
    public C522860KVt(BaseBridgeCall<?> bridgeCall) {
        Intrinsics.checkNotNullParameter(bridgeCall, "bridgeCall");
        this.LIZ = bridgeCall;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = bridgeCall.LIZJ();
        this.LJ = new JSEventDelegate() { // from class: X.0KEy
            @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.LJFF = string;
    }
}
