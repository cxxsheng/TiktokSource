package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;

/* renamed from: X.0zFV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892900zFV extends AnimationBackendDelegate<AnimationBackend> {
    public final int LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZ;
    }

    public C1892900zFV(AnimationBackend animationBackend, int i) {
        super(animationBackend);
        this.LIZ = i;
    }
}
