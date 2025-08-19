package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.backend.AnimationInformation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FZI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FZI implements AnimationInformation {
    public final AnimationInformation LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return 1;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameCount() {
        return this.LIZ.getFrameCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameDurationMs(int i) {
        return this.LIZ.getFrameDurationMs(i);
    }

    public C1FZI(AnimationBackend mInfo) {
        Intrinsics.checkNotNullParameter(mInfo, "mInfo");
        this.LIZ = mInfo;
    }
}
