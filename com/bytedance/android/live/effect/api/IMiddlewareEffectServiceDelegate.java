package com.bytedance.android.live.effect.api;

import X.InterfaceC1431570nFQ;
import X.InterfaceC1433810nJ2;
import X.InterfaceC1435410nLc;
import com.bytedance.android.live.base.IService;

/* loaded from: classes25.dex */
public interface IMiddlewareEffectServiceDelegate extends IService {
    InterfaceC1435410nLc baseEffectContext(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type);

    InterfaceC1431570nFQ baseEffectProxy();

    InterfaceC1433810nJ2 baseEffectService(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type);

    ILiveEffectComposerManager composerManager(LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type);
}
