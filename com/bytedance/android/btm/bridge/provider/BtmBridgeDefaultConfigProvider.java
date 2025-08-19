package com.bytedance.android.btm.bridge.provider;

import android.view.View;
import com.bytedance.android.btm.api.provider.BtmDefaultConfigProvider;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class BtmBridgeDefaultConfigProvider {
    public static final BtmBridgeDefaultConfigProvider INSTANCE = new BtmBridgeDefaultConfigProvider();
    public static final Lazy service$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(60));

    private final IBtmBridgeDefaultConfig getService() {
        return (IBtmBridgeDefaultConfig) service$delegate.getValue();
    }

    public final IHybridContainerContext getHybridContainerContext() {
        IBtmBridgeDefaultConfig service;
        IHybridContainerContext hybridContainerContext;
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt() || (service = getService()) == null || (hybridContainerContext = service.getHybridContainerContext()) == null) {
            return null;
        }
        return hybridContainerContext;
    }

    public final List<Class<? extends View>> getHybridViewClasses() {
        IBtmBridgeDefaultConfig service;
        List<Class<? extends View>> hybridViewClasses;
        if (!BtmDefaultConfigProvider.INSTANCE.isLazyOpt() || (service = getService()) == null || (hybridViewClasses = service.getHybridViewClasses()) == null) {
            return null;
        }
        return hybridViewClasses;
    }
}
