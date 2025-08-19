package com.bytedance.android.live.effect.api;

import X.C0ZZ6;
import com.bytedance.android.live.base.IService;

/* loaded from: classes25.dex */
public interface IMiddlewareEffectService extends IService {
    ILiveEffectContextFactoryType convertLiveEffectContextFactoryType(LiveEffectContextFactoryType liveEffectContextFactoryType);

    ILiveEffectContextService effectContext(ILiveEffectContextFactoryType iLiveEffectContextFactoryType);

    ILiveEffectContextService effectContext(LiveEffectContextFactoryType liveEffectContextFactoryType);

    IMiddlewareLiveEffectService effectService(LiveEffectContextFactoryType liveEffectContextFactoryType);

    C0ZZ6 vrEffectService();
}
