package X;

import com.facebook.fresco.animation.backend.AnimationBackend;

/* renamed from: X.0zCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890980zCP implements InterfaceC1890990zCQ {
    public final AnimationBackend LIZ;
    public int LIZJ;
    public boolean LJI;
    public final int LJII;
    public long LIZIZ = -1;
    public int LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;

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
        if (j2 >= j) {
            return j2;
        }
        return j + frameDurationMs;
    }

    @Override // X.InterfaceC1890990zCQ
    public final InterfaceC1890990zCQ LJ(InterfaceC1890990zCQ interfaceC1890990zCQ) {
        if (interfaceC1890990zCQ instanceof C1890980zCP) {
            C1890980zCP c1890980zCP = (C1890980zCP) interfaceC1890990zCQ;
            C1890980zCP c1890980zCP2 = new C1890980zCP(c1890980zCP.LIZ, c1890980zCP.LJII);
            c1890980zCP2.LIZLLL = this.LIZLLL;
            c1890980zCP2.LJFF = this.LJFF;
            c1890980zCP2.LIZJ = this.LIZJ;
            c1890980zCP2.LJ = this.LJ;
            return c1890980zCP2;
        }
        return null;
    }

    public C1890980zCP(AnimationBackend animationBackend, int i) {
        this.LIZ = animationBackend;
        this.LJII = i;
    }

    @Override // X.InterfaceC1890990zCQ
    public final int LIZJ(long j, long j2) {
        if (LJFF() == 0) {
            return -1;
        }
        if (!LIZLLL() && this.LIZJ >= this.LIZ.getLoopCount()) {
            return -1;
        }
        int i = this.LIZLLL;
        int i2 = 0;
        if (i != -1 && j2 == this.LJFF) {
            this.LJFF = j;
            if (this.LJ + this.LIZ.getFrameDurationMs(i) > j) {
                return this.LIZLLL;
            }
            this.LJ = j;
            int i3 = this.LIZLLL + 1;
            if (i3 >= this.LIZ.getFrameCount()) {
                int i4 = this.LJII;
                if (i4 != 0 && i4 != 3) {
                    i2 = i3 - 1;
                } else {
                    this.LIZJ++;
                }
            } else {
                i2 = i3;
            }
            this.LIZLLL = i2;
            return i2;
        }
        this.LJ = j;
        this.LJFF = j;
        if (i == -1 || this.LJI) {
            this.LIZLLL = 0;
            this.LJI = false;
        }
        this.LIZJ = 0;
        return this.LIZLLL;
    }
}
