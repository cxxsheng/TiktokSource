package com.bytedance.android.live.effect.api;

import com.ss.android.ugc.effectmanager.EffectManager;

/* loaded from: classes52.dex */
public interface ILiveEffectContextService {
    String LIZ();

    IMiddlewareLiveComposerManager getComposerManager();

    EffectManager getEffectManager();

    IMiddlewareLiveEffectService getEffectService();
}
