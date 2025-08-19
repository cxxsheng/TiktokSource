package com.bytedance.android.ec.hybrid.bridge;

import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "USE ECHybridStatefulBridge")
/* loaded from: classes.dex */
public class LynxStatefulBridgeProxy extends LynxStatefulBridgeProxyBase {
    public final Function1<Map<String, ? extends Object>, Map<String, Object>> e;
    public final String f;

    @Override // com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxyBase, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
    public final String getName() {
        return this.f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LynxStatefulBridgeProxy(final Function1<? super Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> handler, String name) {
        super(new Function2<Map<String, ? extends Object>, IBDXBridgeContext, Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.hybrid.bridge.LynxStatefulBridgeProxy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke(Map<String, ? extends Object> map, IBDXBridgeContext iBDXBridgeContext) {
                Map<String, ? extends Object> params = map;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iBDXBridgeContext, "<unused var>");
                return handler.invoke(params);
            }
        }, name);
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(name, "name");
        this.e = handler;
        this.f = name;
    }
}
