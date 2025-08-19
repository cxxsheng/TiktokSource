package X;

import android.content.Context;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.vmruntime.impl.VMRuntimeInstanceImpl;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.protocol.BDXBridge;
import com.bytedance.sdk.xbridge.cn.protocol.BaseBridgeHandler;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.BaseBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.BridgeCallContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pZL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520800pZL extends BDXBridge<ReadableMap, ReadableMap> implements JSEventDelegate {
    public final InterfaceC1869540ydp LJIIJJI;
    public final String LJIIL;
    public final TempoView LJIILIIL;
    public List<C1520830pZO> LJIILJJIL;
    public Boolean LJIILL;
    public final Lazy LJIILLIIL;
    public final C1520840pZP LJIIZILJ;

    public final String LIZJ() {
        return this.LJIIL;
    }

    public final void LIZLLL() {
        initialize(this.LJIIZILJ);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final InterfaceC1520640pZ5<ReadableMap, ReadableMap> getBridgeCallInterceptor() {
        return new InterfaceC1520640pZ5<ReadableMap, ReadableMap>() { // from class: X.0pZR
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
        return (BaseBridgeHandler) this.LJIILLIIL.getValue();
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.BDXBridge
    public final IDLXBridgeMethod.XBridgeThreadType getThreadType(BaseBridgeCall<ReadableMap> call) {
        List<C1520830pZO> list;
        Intrinsics.checkNotNullParameter(call, "call");
        if (!Intrinsics.areEqual(this.LJIILL, Boolean.FALSE) && (list = this.LJIILJJIL) != null) {
            return OptimizeConfigKt.LIZ(list, call);
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
    public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Gson gson = new Gson();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("event_name", eventName);
        jsonObject.add("data", GsonProtectorUtils.toJsonTree(gson, map));
        String json = GsonProtectorUtils.toJson(gson, (JsonElement) jsonObject);
        InterfaceC1869540ydp interfaceC1869540ydp = this.LJIIJJI;
        Intrinsics.checkNotNull(json);
        interfaceC1869540ydp.LIZ(json);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0pZP] */
    public C1520800pZL(final Context context, VMRuntimeInstanceImpl vmRuntime, final String containerID, final TempoView view) {
        super(context, containerID);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vmRuntime, "vmRuntime");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIIJJI = vmRuntime;
        this.LJIIL = containerID;
        this.LJIILIIL = view;
        this.LJIILL = Boolean.FALSE;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(204));
        this.LJIIZILJ = new BaseBDXBridgeContext(containerID, view, context, this) { // from class: X.0pZP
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
                this.LIZIZ = PlatformType.LYNX;
            }
        };
    }
}
