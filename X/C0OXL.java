package X;

import android.os.SystemClock;
import com.bytedance.android.livesdk.livecommerce.event.ECEventV3;

/* renamed from: X.0OXL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXL {
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public long LIZ = -1;
    public long LJ = -1;
    public long LJFF = -1;
    public long LJI = -1;

    public final void LIZIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.LJFF > 0) {
            this.LJI = jElapsedRealtime;
        }
        Long lValueOf = Long.valueOf(this.LJ);
        if (lValueOf.longValue() > 0) {
            this.LIZIZ += SystemClock.elapsedRealtime() - lValueOf.longValue();
        }
        this.LJ = -1L;
    }

    public final void LIZJ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.LJ = jElapsedRealtime;
        if (this.LJFF > 0) {
            this.LJII = true;
            Long lValueOf = Long.valueOf(this.LJI);
            if (lValueOf.longValue() > 0) {
                this.LIZLLL += jElapsedRealtime - lValueOf.longValue();
                this.LJI = -1L;
            }
        }
    }

    public final void LIZ() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long lValueOf = Long.valueOf(this.LJFF);
        if (lValueOf.longValue() > 0) {
            long jLongValue = jElapsedRealtime - lValueOf.longValue();
            this.LIZJ += jLongValue;
            if (!this.LJII) {
                this.LIZLLL += jLongValue;
            } else {
                long j = this.LJI;
                if (1 <= j && j < jElapsedRealtime) {
                    this.LIZLLL += jElapsedRealtime - j;
                }
            }
        }
        this.LJFF = -1L;
        this.LJI = -1L;
        this.LJII = false;
    }

    public final void LIZLLL() {
        if (!this.LJIIIIZZ && this.LIZ > 0 && 1 != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.LJ;
            if (j > 0) {
                this.LIZIZ += jElapsedRealtime - j;
            }
            long j2 = this.LJFF;
            if (j2 > 0) {
                this.LIZJ += jElapsedRealtime - j2;
                if (j <= 0) {
                    Long lValueOf = Long.valueOf(this.LJI);
                    long jLongValue = lValueOf.longValue();
                    if (1 <= jLongValue && jLongValue < jElapsedRealtime) {
                        this.LIZLLL += jElapsedRealtime - lValueOf.longValue();
                    }
                }
            }
            ECEventV3 eCEventV3 = new ECEventV3() { // from class: X.15Xo
                {
                    LIZLLL("room_id", C622130OLo.LJIIJJI("room_id"));
                    LIZLLL("anchor_id", C622130OLo.LJIIJJI("anchor_id"));
                    LIZLLL("enter_method", C622130OLo.LJIIJJI("enter_method"));
                }
            };
            Long lValueOf2 = Long.valueOf(jElapsedRealtime - this.LIZ);
            if (lValueOf2.longValue() >= 0) {
                eCEventV3.LIZJ(lValueOf2.longValue(), "room_duration");
            }
            Long lValueOf3 = Long.valueOf(this.LIZIZ);
            if (lValueOf3.longValue() >= 0) {
                eCEventV3.LIZJ(lValueOf3.longValue(), "list_show_duration");
            }
            Long lValueOf4 = Long.valueOf(this.LIZJ);
            if (lValueOf4.longValue() >= 0) {
                eCEventV3.LIZJ(lValueOf4.longValue(), "card_show_duration");
            }
            Long lValueOf5 = Long.valueOf(this.LIZLLL);
            if (lValueOf5.longValue() >= 0) {
                eCEventV3.LIZJ(lValueOf5.longValue(), "card_show_duration_without_list");
            }
            eCEventV3.LJII();
        }
        this.LJIIIIZZ = true;
    }
}
