package X;

import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.imageformat.DefaultImageFormats;
import com.facebook.imagepipeline.core.ImagePipelineFactory;

/* renamed from: X.0zAu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1890050zAu implements InterfaceC1890990zCQ {
    public final AnimationBackend LIZ;
    public int LIZJ;
    public final int[] LJI;
    public long LIZIZ = -1;
    public int LIZLLL = -1;
    public long LJ = -1;
    public long LJFF = -1;

    @Override // X.InterfaceC1890990zCQ
    public final InterfaceC1890990zCQ LJ(InterfaceC1890990zCQ interfaceC1890990zCQ) {
        return interfaceC1890990zCQ;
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
        int length = this.LJI.length;
        for (int i = 0; i < length; i++) {
            this.LIZIZ += LJI(this.LJI[i]);
        }
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1890990zCQ
    public final long LIZIZ(int i) {
        long jLJI = 0;
        for (int i2 = 0; i2 < i; i2++) {
            jLJI += LJI(i);
        }
        return jLJI;
    }

    public final int LJI(int i) {
        if (i >= this.LIZ.getFrameCount()) {
            return this.LIZ.getFrameDurationMs(0);
        }
        return this.LIZ.getFrameDurationMs(i);
    }

    @Override // X.InterfaceC1890990zCQ
    public final long LIZ(long j) {
        if (LJFF() == 0) {
            return -1L;
        }
        if (!LIZLLL() && this.LIZJ >= this.LIZ.getLoopCount()) {
            return -1L;
        }
        long jLJI = LJI(this.LJI[this.LIZLLL]);
        long j2 = this.LJ + jLJI;
        if (j2 >= j) {
            return j2;
        }
        return j + jLJI;
    }

    public C1890050zAu(AnimationBackend animationBackend, int[] iArr) {
        this.LIZ = animationBackend;
        this.LJI = iArr;
    }

    @Override // X.InterfaceC1890990zCQ
    public final int LIZJ(long j, long j2) {
        if (!LIZLLL() && j / LJFF() >= this.LIZ.getLoopCount()) {
            return -1;
        }
        long jLJFF = j % LJFF();
        if (j2 == -1 && ImagePipelineFactory.getInstance().isAnimatedHeifIndividualCacheEnabled() && DefaultImageFormats.isHeifFormatAnimated(this.LIZ.getImageFormat())) {
            jLJFF = 1;
        }
        int i = 0;
        long jLJI = 0;
        int i2 = 0;
        do {
            jLJI += LJI(this.LJI[i2]);
            i2++;
        } while (jLJFF >= jLJI);
        int i3 = i2 - 1;
        if (this.LIZLLL != -1 && j2 == this.LJFF) {
            this.LJFF = j;
            if (this.LJ + LJI(this.LJI[r4]) > j) {
                return this.LJI[this.LIZLLL];
            }
            this.LJ = j;
            int i4 = this.LIZLLL + 1;
            int[] iArr = this.LJI;
            if (i4 >= iArr.length) {
                this.LIZJ++;
            } else {
                i = i4;
            }
            if (this.LIZ.hasCacheFrame(iArr[i])) {
                this.LIZLLL = i;
                return this.LJI[i];
            }
            return this.LJI[this.LIZLLL];
        }
        this.LJ = j;
        this.LJFF = j;
        this.LIZLLL = i3;
        return this.LJI[i3];
    }
}
