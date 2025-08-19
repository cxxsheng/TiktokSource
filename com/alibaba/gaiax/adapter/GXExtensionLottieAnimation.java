package com.alibaba.gaiax.adapter;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.template.animation.GXLottieAnimation;

/* loaded from: classes46.dex */
public final class GXExtensionLottieAnimation implements GXRegisterCenter.GXIExtensionLottieAnimation {
    @Override // com.alibaba.gaiax.GXRegisterCenter.GXIExtensionLottieAnimation
    public GXLottieAnimation create() {
        return new GXAdapterLottieAnimation();
    }
}
