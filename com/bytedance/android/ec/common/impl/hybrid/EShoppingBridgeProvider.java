package com.bytedance.android.ec.common.impl.hybrid;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class EShoppingBridgeProvider implements IECBridgeProviderFactory {
    public static final EShoppingBridgeProvider LIZ = new EShoppingBridgeProvider();

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getBulletBridgeProvider() {
        return AFLambdaS303S0000000_7.get$arr$(3);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getHostBridgeProvider() {
        return AFLambdaS303S0000000_7.get$arr$(4);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECBridgeProviderFactory
    public final Function0<List<ECBaseBridgeMethod>> getLiveBridgeProvider() {
        return AFLambdaS303S0000000_7.get$arr$(5);
    }
}
