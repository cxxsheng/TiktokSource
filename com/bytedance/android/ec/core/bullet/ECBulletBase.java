package com.bytedance.android.ec.core.bullet;

import X.C1548170qHU;
import android.app.Application;
import com.bytedance.android.ec.core.bullet.ECBulletBridgeProvider;
import com.bytedance.android.ec.host.api.bullet.HostBulletBuilder;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.base.InitializeConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ECBulletBase {
    public static final ECBulletBase INSTANCE = new ECBulletBase();
    public static final Lazy ecBid$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(62));

    public final String getEcBid() {
        return (String) ecBid$delegate.getValue();
    }

    public final void init() {
        boolean zBooleanValue;
        HostBulletBuilder hostBulletBuilder = HostBulletBuilder.INSTANCE;
        Application application = hostBulletBuilder.getApplication();
        Intrinsics.checkNotNull(application);
        InitializeConfig initializeConfig = new InitializeConfig(application, "EC");
        Boolean debuggable = hostBulletBuilder.getDebuggable();
        boolean zBooleanValue2 = false;
        if (debuggable != null) {
            zBooleanValue = debuggable.booleanValue();
        } else {
            zBooleanValue = false;
        }
        initializeConfig.setDebuggable(zBooleanValue);
        DebugInfo debugInfo = new DebugInfo();
        Boolean showDebugTagView = hostBulletBuilder.getShowDebugTagView();
        if (showDebugTagView != null) {
            zBooleanValue2 = showDebugTagView.booleanValue();
        }
        debugInfo.setShowDebugTagView(zBooleanValue2);
        debugInfo.setDebugTagPrefix("EC");
        initializeConfig.setDebugInfo(debugInfo);
        BulletSdk.INSTANCE.init(initializeConfig);
        if (!C1548170qHU.LIZ) {
            ServiceCenter.Companion companion = ServiceCenter.Companion;
            companion.instance().bind("e_commerce", IBridgeService.class, new BaseBridgeService() { // from class: X.0qHP
                @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    ECBulletBridgeProvider.LIZ.getValue().getClass();
                    return ECBulletBridgeProvider.LIZ(providerFactory);
                }
            });
            companion.instance().bind("EC", IBridgeService.class, new BaseBridgeService() { // from class: X.0qHP
                @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
                public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                    Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                    ECBulletBridgeProvider.LIZ.getValue().getClass();
                    return ECBulletBridgeProvider.LIZ(providerFactory);
                }
            });
            C1548170qHU.LIZ = true;
        }
    }
}
