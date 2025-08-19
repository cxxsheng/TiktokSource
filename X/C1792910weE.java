package X;

import android.graphics.Paint;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0weE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792910weE {
    public Surface LIZ;
    public MediaMuxer LIZIZ;
    public MediaCodec LIZJ;
    public MediaCodec.BufferInfo LIZLLL;
    public MediaCodec LJ;
    public MediaCodec.BufferInfo LJFF;
    public final Paint LJI = new Paint();
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIJ;
    public C1792950weI LJIIJJI;
    public C1792940weH LJIIL;

    public final void LIZ() {
        AtomicBoolean atomicBoolean = C1792960weJ.LJ;
        atomicBoolean.set(true);
        AtomicBoolean atomicBoolean2 = C1792960weJ.LIZLLL;
        atomicBoolean2.set(true);
        C1792950weI c1792950weI = this.LJIIJJI;
        if (c1792950weI != null) {
            atomicBoolean2.set(true);
            c1792950weI.x = true;
        }
        C1792940weH c1792940weH = this.LJIIL;
        if (c1792940weH != null) {
            atomicBoolean.set(true);
            c1792940weH.x = true;
        }
        this.LJIIJJI = null;
        this.LJIIL = null;
    }
}
