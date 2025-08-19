package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;

/* renamed from: X.0zFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892920zFX extends AnimationBackendDelegate<AnimationBackend> {
    public final int LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZ;
    }

    public C1892920zFX(AnimationBackend animationBackend) {
        super(animationBackend);
        this.LIZ = 1;
    }
}
