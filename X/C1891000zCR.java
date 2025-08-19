package X;

import com.facebook.fresco.animation.backend.AnimationBackend;

/* renamed from: X.0zCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891000zCR implements InterfaceC1890990zCQ {
    public final AnimationBackend LIZ;
    public int LIZJ;
    public final int LJII;
    public long LIZIZ = -1;
    public int LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;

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

    @Override // X.InterfaceC1890990zCQ
    public final void setStartTime(long j) {
        this.LJI = j;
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
        if (LJFF() == 0) {
            return -1L;
        }
        if (!LIZLLL() && this.LIZJ >= this.LIZ.getLoopCount()) {
            return -1L;
        }
        long frameDurationMs = this.LIZ.getFrameDurationMs(this.LIZLLL);
        long j2 = this.LJ + frameDurationMs;
        if (j2 < j) {
            j2 = j + frameDurationMs;
        }
        long j3 = this.LJI;
        return ((((j2 + j3) / 34) + 1) * 34) - j3;
    }

    @Override // X.InterfaceC1890990zCQ
    public final InterfaceC1890990zCQ LJ(InterfaceC1890990zCQ interfaceC1890990zCQ) {
        if (interfaceC1890990zCQ instanceof C1891000zCR) {
            C1891000zCR c1891000zCR = (C1891000zCR) interfaceC1890990zCQ;
            C1891000zCR c1891000zCR2 = new C1891000zCR(c1891000zCR.LIZ, c1891000zCR.LJII);
            c1891000zCR2.LIZLLL = this.LIZLLL;
            c1891000zCR2.LJFF = this.LJFF;
            c1891000zCR2.LIZJ = this.LIZJ;
            c1891000zCR2.LJ = this.LJ;
            return c1891000zCR2;
        }
        return null;
    }

    public C1891000zCR(AnimationBackend animationBackend, int i) {
        this.LIZ = animationBackend;
        this.LJII = i;
    }

    @Override // X.InterfaceC1890990zCQ
    public final int LIZJ(long j, long j2) {
        long jLJFF = LJFF();
        long frameDurationMs = 0;
        if (jLJFF == 0) {
            return -1;
        }
        if (!LIZLLL() && j / jLJFF >= this.LIZ.getLoopCount()) {
            return -1;
        }
        int i = 0;
        int i2 = 0;
        do {
            frameDurationMs += this.LIZ.getFrameDurationMs(i2);
            i2++;
        } while (j % jLJFF >= frameDurationMs);
        int i3 = i2 - 1;
        if (this.LIZLLL != -1 && j2 == this.LJFF) {
            this.LJFF = j;
            if (this.LJ + this.LIZ.getFrameDurationMs(r4) > j) {
                return this.LIZLLL;
            }
            this.LJ = j;
            int i4 = this.LIZLLL + 1;
            if (i4 >= this.LIZ.getFrameCount()) {
                int i5 = this.LJII;
                if (i5 != 0 && i5 != 3) {
                    i = i4 - 1;
                } else {
                    this.LIZJ++;
                }
            } else {
                i = i4;
            }
            if (this.LIZ.hasCacheFrame(i)) {
                this.LIZLLL = i;
                return i;
            }
            return this.LIZLLL;
        }
        this.LJ = j;
        this.LJFF = j;
        this.LIZLLL = i3;
        this.LIZJ = 0;
        return i3;
    }
}
