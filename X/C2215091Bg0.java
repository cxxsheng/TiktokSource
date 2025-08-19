package X;

import android.media.AudioTrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.TTPlayerConfiger;

/* renamed from: X.1Bg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215091Bg0 {
    public boolean LIZIZ;
    public AudioTrack LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJII;
    public boolean LJIIIZ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public int LJIIZILJ;
    public int LJIJ;
    public float LIZ = 1.0f;
    public float LJI = 1.0f;
    public int LJIIIIZZ = 2;
    public int LJIIJ = 8;
    public boolean LJIILLIIL = true;
    public final boolean[] LJIJI = {false, false};

    public final void LIZ() {
        if (this.LJIILL > 0 && this.LJIIJJI == 3) {
            TTPlayerConfiger.setValue(74, this.LJFF);
        }
        this.LIZJ = null;
    }

    public final boolean LIZIZ(int i) {
        int bufferSizeInFrames = this.LIZJ.getBufferSizeInFrames();
        this.LJFF = this.LIZJ.setBufferSizeInFrames(((bufferSizeInFrames / 64) + i) * 64) * this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioLatencyTuner log: Buffer size changed from ");
        sb.append(this.LIZLLL * bufferSizeInFrames);
        sb.append(" to ");
        sb.append(this.LJFF);
        StringBuilderCache.release(sb);
        if (this.LJFF == bufferSizeInFrames * this.LIZLLL) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZJ(int r9, long r10) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2215091Bg0.LIZJ(int, long):int");
    }
}
