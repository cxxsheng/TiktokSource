package X;

import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.io.IOException;
import java.util.LinkedList;

/* renamed from: X.0wQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784580wQn implements InterfaceC1784690wQy {
    public LinkedList<C1784600wQp> LIZ;
    public boolean LIZIZ;
    public MediaMuxer LIZJ;
    public MediaFormat[] LIZLLL;
    public int LJ;
    public int LJFF;

    public C1784580wQn(String str, int i) {
        try {
            LIZIZ(new MediaMuxer(str, 0), i);
        } catch (IOException | IllegalArgumentException unused) {
        }
    }

    public final void LIZIZ(MediaMuxer mediaMuxer, int i) {
        this.LJFF = i;
        this.LIZJ = mediaMuxer;
        mediaMuxer.setOrientationHint(0);
        this.LJ = 0;
        this.LIZIZ = false;
        this.LIZ = new LinkedList<>();
        this.LIZLLL = new MediaFormat[i];
    }

    public final void LIZ(int i, MediaFormat mediaFormat) {
        MediaFormat[] mediaFormatArr = this.LIZLLL;
        mediaFormatArr[i] = mediaFormat;
        int i2 = this.LJ + 1;
        this.LJ = i2;
        if (i2 == this.LJFF) {
            for (MediaFormat mediaFormat2 : mediaFormatArr) {
                this.LIZJ.addTrack(mediaFormat2);
            }
            this.LIZJ.start();
            this.LIZIZ = true;
            while (!this.LIZ.isEmpty()) {
                C1784600wQp c1784600wQpRemoveFirst = this.LIZ.removeFirst();
                this.LIZJ.writeSampleData(c1784600wQpRemoveFirst.LIZ, c1784600wQpRemoveFirst.LIZIZ, c1784600wQpRemoveFirst.LIZJ);
            }
        }
    }
}
