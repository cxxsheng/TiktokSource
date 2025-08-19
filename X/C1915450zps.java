package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915450zps {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final long LJI;
    public final long LJII;
    public final Drawable LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1915450zps)) {
            return false;
        }
        C1915450zps c1915450zps = (C1915450zps) obj;
        return this.LIZ == c1915450zps.LIZ && this.LIZIZ == c1915450zps.LIZIZ && this.LIZJ == c1915450zps.LIZJ && Float.compare(this.LIZLLL, c1915450zps.LIZLLL) == 0 && Float.compare(this.LJ, c1915450zps.LJ) == 0 && this.LJFF == c1915450zps.LJFF && this.LJI == c1915450zps.LJI && this.LJII == c1915450zps.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1915450zps.LJIIIIZZ) && this.LJIIIZ == c1915450zps.LJIIIZ && this.LJIIJ == c1915450zps.LJIIJ;
    }

    public final int hashCode() {
        int iFloatToIntBits = (((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        long j = this.LJI;
        int i = (iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Drawable drawable = this.LJIIIIZZ;
        int iHashCode = drawable == null ? 0 : drawable.hashCode();
        long j3 = this.LJIIIZ;
        int i3 = (((i2 + iHashCode) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIJ;
        return i3 + ((int) (j4 ^ (j4 >>> 32)));
    }

    public final String toString() {
        return "LocateActionParam(needLocate=" + this.LIZ + ", locateIndex=" + this.LIZIZ + ", smoothScroll=" + this.LIZJ + ", scrollOffset=" + this.LIZLLL + ", speedMultiple=" + this.LJ + ", needHighlight=" + this.LJFF + ", highlightDelay=" + this.LJI + ", highlightDuration=" + this.LJII + ", highlightBackground=" + this.LJIIIIZZ + ", delayCheckInterval=" + this.LJIIIZ + ", halfPageExpandDelay=" + this.LJIIJ + ')';
    }

    public C1915450zps() {
        this(true, 0, false, 0.0f, 1.0f, false, 0L, PageSessionHandleDelay.DEFAULT, null, 300L, 120L);
    }

    public C1915450zps(boolean z, int i, boolean z2, float f, float f2, boolean z3, long j, long j2, Drawable drawable, long j3, long j4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = z3;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = drawable;
        this.LJIIIZ = j3;
        this.LJIIJ = j4;
    }
}
