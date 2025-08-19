package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationBackendDelegate;

/* renamed from: X.0krc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339930krc extends AnimationBackendDelegate {
    public final int LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationBackendDelegate, com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZ;
    }

    public C1339930krc(AnimationBackend animationBackend, int i) {
        super(animationBackend);
        this.LIZ = i;
    }
}
