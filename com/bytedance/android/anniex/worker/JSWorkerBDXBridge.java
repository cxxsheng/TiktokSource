package com.bytedance.android.anniex.worker;

import X.C1520790pZK;
import X.C1522000pbH;
import X.InterfaceC1520640pZ5;
import android.content.Context;
import android.view.View;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.worker.JsWorker;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class JSWorkerBDXBridge extends BDXBridge<ReadableMap, ReadableMap> implements JSEventDelegate {
    public final String LJIIJJI;
    public C1522000pbH LJIIL;
    public final Lazy LJIILIIL;
    public final C1520790pZK LJIILJJIL;

    public final void LIZJ() {
        initialize(this.LJIILJJIL);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final InterfaceC1520640pZ5<ReadableMap, ReadableMap> getBridgeCallInterceptor() {
        return new InterfaceC1520640pZ5<ReadableMap, ReadableMap>() { // from class: X.0pZQ
            @Override // X.InterfaceC1520640pZ5
            public final boolean LIZ(InterfaceC1520580pYz interfaceC1520580pYz, BaseBridgeCall call, BridgeCallContext bridgeContext) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                return false;
            }
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final void onRelease() {
        release();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final BaseBridgeHandler<ReadableMap, ReadableMap> getBridgeHandler() {
        return (BaseBridgeHandler) this.LJIILIIL.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<ReadableMap> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        return IDLXBridgeMethod.XBridgeThreadType.ASYNC_THREAD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pZK] */
    public JSWorkerBDXBridge(final Context context, final String containerID) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LJIIJJI = containerID;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(56));
        final View view = new View(context);
        this.LJIILJJIL = new BaseBDXBridgeContext(containerID, view, context, this) { // from class: X.0pZK
            public final JSEventDelegate LIZ;
            public final PlatformType LIZIZ;

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final JSEventDelegate getJsEventDelegate() {
                return this.LIZ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
            public final PlatformType getPlatformType() {
                return this.LIZIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(containerID, view, "");
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "jsEventDelegate");
                this.LIZ = this;
                this.LIZIZ = PlatformType.WORKER;
            }
        };
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1522000pbH c1522000pbH = this.LJIIL;
        if (c1522000pbH != null) {
            Gson gson = new Gson();
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("event_name", eventName);
            jsonObject.add("data", GsonProtectorUtils.toJsonTree(gson, map));
            String json = GsonProtectorUtils.toJson(gson, (JsonElement) jsonObject);
            JsWorker jsWorker = c1522000pbH.LIZIZ;
            if (jsWorker != null) {
                jsWorker.postMessage(json);
            }
        }
    }
}
