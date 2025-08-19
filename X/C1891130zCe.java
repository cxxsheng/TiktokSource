package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationInformation;

/* renamed from: X.0zCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891130zCe implements AnimationInformation {
    public final AnimationInformation LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return 1;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameCount() {
        return this.LIZ.getFrameCount();
    }

    public C1891130zCe(AnimationBackend animationBackend) {
        this.LIZ = animationBackend;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameDurationMs(int i) {
        return this.LIZ.getFrameDurationMs(i);
    }
}
