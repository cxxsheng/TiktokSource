package X;

import android.media.AudioTrack;

/* renamed from: X.1Bg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215101Bg1 {
    public final C2215111Bg2 LIZ;
    public int LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    public final void LIZ() {
        if (this.LIZ != null) {
            LIZIZ(0);
        }
    }

    public C2215101Bg1(AudioTrack audioTrack) {
        if (C1784820wRB.LIZ >= 19) {
            this.LIZ = new C2215111Bg2(audioTrack);
            LIZ();
        } else {
            this.LIZ = null;
            LIZIZ(3);
        }
    }

    public final void LIZIZ(int i) {
        this.LIZIZ = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        this.LIZLLL = 500000L;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.LIZLLL = 10000000L;
                return;
            }
            this.LIZLLL = 5000L;
            return;
        }
        this.LJ = 0L;
        this.LJFF = -1L;
        this.LIZJ = System.nanoTime() / 1000;
        this.LIZLLL = 5000L;
    }
}
