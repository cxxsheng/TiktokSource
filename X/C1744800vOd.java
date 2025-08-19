package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744800vOd {
    public Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Long LJFF;
    public Double LJI;
    public Double LJII;
    public int LJIIIIZZ;
    public Long LJIIIZ;
    public Long LJIIJ;
    public String LJIIJJI;
    public int LJIIL = -1;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;

    public final String toString() {
        return "LocalMobParams(sendStartTime=" + this.LIZ + ", screenTime=" + this.LIZIZ + ", screenDuration=" + this.LIZJ + ", encodeDuration=" + this.LIZLLL + ", uploadDuration=" + this.LJ + ", totalDuration=" + this.LJFF + ", size=" + this.LJI + ", originSize=" + this.LJII + ", uploadStatus=" + this.LJIIIIZZ + ", msgSendStartTime=" + this.LJIIIZ + ", originalFilePath=" + this.LJIIJJI + ", isFromGallery=" + this.LJIIL + ", isAutoRetry=" + this.LJIILJJIL + ')';
    }

    public final void LIZ(Long l) {
        this.LIZIZ = l;
        if (l != null && this.LIZ != null) {
            long jLongValue = l.longValue();
            Long l2 = this.LIZ;
            Intrinsics.checkNotNull(l2);
            if (jLongValue > l2.longValue()) {
                long jLongValue2 = l.longValue();
                Long l3 = this.LIZ;
                Intrinsics.checkNotNull(l3);
                this.LIZJ = Long.valueOf(jLongValue2 - l3.longValue());
            }
        }
    }
}
