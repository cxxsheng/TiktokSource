package X;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;

/* renamed from: X.1AMT, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMT {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public float LIZLLL;

    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = 1.0f;
    }

    public C1AMT(VideoSegment videoSegment) {
        this.LIZLLL = 1.0f;
        this.LIZ = videoSegment.LJIIIIZZ();
        this.LIZIZ = videoSegment.LJ();
        this.LIZJ = videoSegment.k;
        this.LIZLLL = videoSegment.LJII();
        if (videoSegment.LJIIIZ()) {
            this.LIZ = videoSegment.p.getVideoStart();
            this.LIZIZ = videoSegment.p.getVideoEnd();
        }
    }

    public final void LIZ(VideoSegment videoSegment) {
        this.LIZ = videoSegment.LJIIIIZZ();
        this.LIZIZ = videoSegment.LJ();
        this.LIZJ = videoSegment.k;
        this.LIZLLL = videoSegment.LJII();
        if (videoSegment.LJIIIZ()) {
            this.LIZ = videoSegment.p.getVideoStart();
            this.LIZIZ = videoSegment.p.getVideoEnd();
        }
    }
}
