package com.bytedance.android.live.liveinteract.plantform.dynamicframe.anniex;

import com.bytedance.android.annie.xbridge.mix.XBridgeConvertUtilsKt;
import com.bytedance.android.live.lynx.api.Jsb2MethodFinder;
import com.bytedance.ies.bullet.base.bridge.IDLBridgeTransformer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MultiLinkJsb2MethodFinder extends Jsb2MethodFinder {
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(297));

    @Override // com.bytedance.android.live.lynx.api.Jsb2MethodFinder, com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod findMethod(String bizId, String methodName) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        IDLXBridgeMethod iDLXBridgeMethod = (IDLXBridgeMethod) ((Map) this.LJFF.getValue()).get(methodName);
        if (iDLXBridgeMethod == null) {
            return super.findMethod(bizId, methodName);
        }
        return iDLXBridgeMethod;
    }

    @Override // com.bytedance.android.live.lynx.api.Jsb2MethodFinder, com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder
    public final <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method, ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        Map map = (Map) this.LJFF.getValue();
        IDLBridgeTransformer iDLBridgeTransformer = IDLBridgeTransformer.INSTANCE;
        if (contextProviderFactory == null) {
            contextProviderFactory = new ContextProviderFactory();
        }
        map.put(name, iDLBridgeTransformer.StateBridge2IDLXBridgeMethod(XBridgeConvertUtilsKt.getJSB2ToXBridge(name, (BaseStatelessMethod<?, ?>) method, contextProviderFactory)));
    }
}
