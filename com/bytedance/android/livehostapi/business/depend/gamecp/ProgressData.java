package com.bytedance.android.livehostapi.business.depend.gamecp;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ProgressData {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final long LJI;
    public final float LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public ProgressData() {
        int i = 0;
        this(i, i, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProgressData)) {
            return false;
        }
        ProgressData progressData = (ProgressData) obj;
        return this.LIZ == progressData.LIZ && Intrinsics.areEqual(this.LIZIZ, progressData.LIZIZ) && this.LIZJ == progressData.LIZJ && Intrinsics.areEqual(this.LIZLLL, progressData.LIZLLL) && this.LJ == progressData.LJ && this.LJFF == progressData.LJFF && this.LJI == progressData.LJI && Float.compare(this.LJII, progressData.LJII) == 0 && Intrinsics.areEqual(this.LJIIIIZZ, progressData.LJIIIIZZ) && this.LJIIIZ == progressData.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        return ((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LJII)) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String getDownloadRedeemText() {
        return this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{progress=");
        sb.append(this.LIZ);
        sb.append(", speed=");
        sb.append(this.LIZIZ);
        sb.append(", lastRealSpeed=");
        sb.append(this.LJII);
        sb.append(", progressTransformed=");
        sb.append(this.LIZJ);
        sb.append(",speedTransformed=");
        sb.append(this.LIZLLL);
        sb.append(", disguisedProgress=");
        sb.append(this.LJ);
        sb.append("},downloadRedeemText=");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProgressData(int i, int i2, int i3) {
        String str;
        int i4 = i2;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 2) != 0) {
            str = "0Kb/s";
        } else {
            str = null;
        }
        this(i5, str, 0, (i3 & 8) == 0 ? null : "0Kb/s", (i3 & 16) != 0 ? 0 : i4, 0L, 0L, 0.0f, (i3 & 256) != 0 ? "" : null, false);
    }

    public ProgressData(int i, String speed, int i2, String speedTransformed, int i3, long j, long j2, float f, String downloadRedeemText, boolean z) {
        Intrinsics.checkNotNullParameter(speed, "speed");
        Intrinsics.checkNotNullParameter(speedTransformed, "speedTransformed");
        Intrinsics.checkNotNullParameter(downloadRedeemText, "downloadRedeemText");
        this.LIZ = i;
        this.LIZIZ = speed;
        this.LIZJ = i2;
        this.LIZLLL = speedTransformed;
        this.LJ = i3;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = f;
        this.LJIIIIZZ = downloadRedeemText;
        this.LJIIIZ = z;
    }
}
