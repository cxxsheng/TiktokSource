package com.bytedance.android.live.effect.api;

import X.C1435430nLe;
import X.InterfaceC1431570nFQ;
import X.InterfaceC1433810nJ2;
import X.InterfaceC1435410nLc;
import com.bytedance.android.live.effect.utils.LiveEffectBaseProxy;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class MiddlewareEffectServiceDelegate implements IMiddlewareEffectServiceDelegate {
    public MiddlewareEffectServiceDelegate() {
        ServiceManager.registerService(IMiddlewareEffectServiceDelegate.class, this);
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate
    public InterfaceC1431570nFQ baseEffectProxy() {
        Lazy<LiveEffectBaseProxy> lazy = LiveEffectBaseProxy.LIZ;
        return LiveEffectBaseProxy.LIZ.getValue();
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate
    public InterfaceC1435410nLc baseEffectContext(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C1435430nLe.LIZ(type);
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate
    public InterfaceC1433810nJ2 baseEffectService(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C1435430nLe.LIZIZ(type);
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectServiceDelegate
    public ILiveEffectComposerManager composerManager(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return C1435430nLe.LIZJ(type);
    }
}
