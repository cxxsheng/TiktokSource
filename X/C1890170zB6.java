package X;

import com.facebook.fresco.animation.backend.AnimationInformation;

/* renamed from: X.0zB6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890170zB6 implements InterfaceC1890990zCQ {
    public final AnimationInformation LIZ;
    public long LIZIZ = -1;

    @Override // X.InterfaceC1890990zCQ
    public final InterfaceC1890990zCQ LJ(InterfaceC1890990zCQ interfaceC1890990zCQ) {
        return null;
    }

    @Override // X.InterfaceC1890990zCQ
    public final void setStartTime(long j) {
    }

    @Override // X.InterfaceC1890990zCQ
    public final boolean LIZLLL() {
        if (this.LIZ.getLoopCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1890990zCQ
    public final long LJFF() {
        long j = this.LIZIZ;
        if (j != -1) {
            return j;
        }
        this.LIZIZ = 0L;
        int frameCount = this.LIZ.getFrameCount();
        for (int i = 0; i < frameCount; i++) {
            this.LIZIZ += this.LIZ.getFrameDurationMs(i);
        }
        return this.LIZIZ;
    }

    public C1890170zB6(AnimationInformation animationInformation) {
        this.LIZ = animationInformation;
    }

    @Override // X.InterfaceC1890990zCQ
    public final long LIZIZ(int i) {
        long frameDurationMs = 0;
        for (int i2 = 0; i2 < i; i2++) {
            frameDurationMs += this.LIZ.getFrameDurationMs(i);
        }
        return frameDurationMs;
    }

    @Override // X.InterfaceC1890990zCQ
    public final long LIZ(long j) {
        long jLJFF = LJFF();
        long frameDurationMs = 0;
        if (jLJFF == 0) {
            return -1L;
        }
        if (!LIZLLL() && j / LJFF() >= this.LIZ.getLoopCount()) {
            return -1L;
        }
        long j2 = j % jLJFF;
        int frameCount = this.LIZ.getFrameCount();
        for (int i = 0; i < frameCount && frameDurationMs <= j2; i++) {
            frameDurationMs += this.LIZ.getFrameDurationMs(i);
        }
        return j + (frameDurationMs - j2);
    }

    @Override // X.InterfaceC1890990zCQ
    public final int LIZJ(long j, long j2) {
        if (!LIZLLL() && j / LJFF() >= this.LIZ.getLoopCount()) {
            return -1;
        }
        int i = 0;
        long frameDurationMs = 0;
        do {
            frameDurationMs += this.LIZ.getFrameDurationMs(i);
            i++;
        } while (j % LJFF() >= frameDurationMs);
        return i - 1;
    }
}
