package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_xbridge_adapter.LokiAdapterExternalXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.service.JSEventDelegate;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pZd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1520980pZd implements IBDXBridgeContext {
    public final C1520970pZc LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C1520990pZe LIZLLL;
    public final String LJ;
    public final PlatformType LJFF;
    public final /* synthetic */ LokiAdapterExternalXBridgeMethod LJI;
    public final /* synthetic */ InterfaceC21510018zv LJII;
    public final /* synthetic */ WritableMap LJIIIIZZ;

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final BaseBridgeCall<ReadableMap> getBridgeCall() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext
    public final String getCallId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getContainerID() {
        return this.LIZJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final JSEventDelegate getJsEventDelegate() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final String getNamespace() {
        return this.LJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final PlatformType getPlatformType() {
        return this.LJFF;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final View getEngineView() {
        IComponentView iComponentViewLJIIJ = this.LJII.LJIIJ();
        if (iComponentViewLJIIJ != null) {
            return iComponentViewLJIIJ.realView();
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final Activity getOwnerActivity() {
        Context context = this.LJI.LIZLLL;
        if (!(context instanceof Activity)) {
            context = null;
        }
        return (Activity) context;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final <T> T getService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (Intrinsics.areEqual(C1521000pZf.class, clazz)) {
            final Object obj = this.LJI.LIZ;
            return (T) new Object(obj) { // from class: X.0pZf
                public final Object LIZ;

                {
                    this.LIZ = obj;
                }
            };
        }
        return null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.IBDXContainerContext
    public final void sendEvent(String eventName, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IComponentView iComponentViewLJIIJ = this.LJII.LJIIJ();
        if (iComponentViewLJIIJ != null) {
            iComponentViewLJIIJ.sendEvent(eventName, map);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0pZe] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0pZc] */
    public C1520980pZd(LokiAdapterExternalXBridgeMethod lokiAdapterExternalXBridgeMethod, InterfaceC21510018zv interfaceC21510018zv, WritableMap writableMap) {
        this.LJI = lokiAdapterExternalXBridgeMethod;
        this.LJII = interfaceC21510018zv;
        this.LJIIIIZZ = writableMap;
        this.LIZ = new BaseBridgeCall<ReadableMap>(this, lokiAdapterExternalXBridgeMethod.LIZJ) { // from class: X.0pZc
            public final WritableMap LJJIJL;
            public final PlatformType LJJIJLIJ = PlatformType.LYNX;
            public final String LJJIL;

            @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
            public final PlatformType LIZJ() {
                return this.LJJIJLIJ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
            public final String LIZLLL() {
                return this.LJJIL;
            }

            @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
            public final ReadableMap getParams() {
                return this.LJJIJL;
            }

            {
                this.LJJIJL = this.LJIIIIZZ;
                String templateUrl = this.LJII.LJIIIZ().getTemplateUrl();
                this.LJJIL = templateUrl == null ? "" : templateUrl;
            }
        };
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "UUID.randomUUID().toString()");
        this.LIZIZ = string;
        this.LIZJ = "";
        this.LIZLLL = new JSEventDelegate() { // from class: X.0pZe
            @Override // com.bytedance.sdk.xbridge.cn.service.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IComponentView iComponentViewLJIIJ = this.LIZ.LJII.LJIIJ();
                if (iComponentViewLJIIJ != null) {
                    iComponentViewLJIIJ.sendEvent(eventName, map);
                }
            }
        };
        this.LJ = "loki";
        this.LJFF = PlatformType.LYNX;
    }
}
