package X;

import android.os.SystemClock;
import com.bytedance.locallife.dito.plugin.DitoComponentStage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0zn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913680zn1 {
    public static final /* synthetic */ int LJIILJJIL = 0;
    public Long LIZ;
    public double LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public DitoComponentStage LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public C1910780ziL LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public DitoComponentStage LJIILIIL;

    public C1913680zn1() {
        DitoComponentStage ditoComponentStage = DitoComponentStage.UNKNOWN;
        this.LJI = ditoComponentStage;
        this.LJIILIIL = ditoComponentStage;
    }

    public final void LIZIZ() {
        if (this.LIZ != null) {
            this.LIZIZ += (SystemClock.uptimeMillis() - r0.longValue()) / 1000.0d;
            this.LIZ = null;
        }
    }

    public final String toString() {
        return "DitoComponentStats(longestStage=" + this.LJI + ", firstErrorStage=" + this.LJIILIIL + ", lastResumeTimestamp=" + this.LIZ + ", foregroundDurationInS=" + this.LIZIZ + ", subType=" + this.LJ + ", tag=" + this.LIZJ + ", customTag=" + this.LIZLLL + ", isViewStub=" + this.LJII + ", logId=" + this.LJIIIIZZ + ", url=" + this.LJIIIZ + ", errorMsg=" + this.LJIIJJI + ", errorType=" + this.LJIIL + ", customComponentStatics=" + this.LJIIJ + ')';
    }

    public final void LIZ(DitoComponentStage value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJI = (DitoComponentStage) RangesKt___RangesKt.coerceAtLeast(this.LJI, value);
    }
}
