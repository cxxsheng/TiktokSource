package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;

/* renamed from: X.0zCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891100zCb extends AnimationBackendDelegate<AnimationBackend> {
    public final int LIZ;
    public final boolean LIZIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameCount() {
        return this.LIZ;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        if (this.LIZIZ) {
            return 1;
        }
        return super.getLoopCount();
    }

    public C1891100zCb(AnimationBackend animationBackend, int i, boolean z) {
        super(animationBackend);
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
