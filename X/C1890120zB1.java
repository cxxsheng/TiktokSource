package X;

import com.facebook.fresco.animation.backend.AnimationInformation;

/* renamed from: X.0zB1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890120zB1 implements AnimationInformation {
    public final InterfaceC1890100zAz LIZ;

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameCount() {
        return this.LIZ.getFrameCount();
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getLoopCount() {
        return this.LIZ.getLoopCount();
    }

    public C1890120zB1(InterfaceC1890100zAz interfaceC1890100zAz) {
        this.LIZ = interfaceC1890100zAz;
    }

    @Override // com.facebook.fresco.animation.backend.AnimationInformation
    public final int getFrameDurationMs(int i) {
        return this.LIZ.getDurationMsForFrame(i);
    }
}
