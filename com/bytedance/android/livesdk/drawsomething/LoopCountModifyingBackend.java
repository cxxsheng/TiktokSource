package com.bytedance.android.livesdk.drawsomething;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;

/* loaded from: classes32.dex */
public class LoopCountModifyingBackend extends AnimationBackendDelegate {
    public final int LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZ;
    }

    public LoopCountModifyingBackend(AnimationBackend animationBackend, int i) {
        super(animationBackend);
        this.LIZ = i;
    }
}
