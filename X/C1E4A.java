package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E4A, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E4A {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final double LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Double.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, Integer.valueOf(this.LJIIIIZZ), this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1E4A) {
            return CheckNpe.checkEqual(((C1E4A) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecognitionResult:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1E4A(int i, String songId, String songUrl, double d, int i2, int i3, long j, String songName, int i4, String artistName) {
        Intrinsics.checkNotNullParameter(songId, "songId");
        Intrinsics.checkNotNullParameter(songUrl, "songUrl");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        this.LIZ = i;
        this.LIZIZ = songId;
        this.LIZJ = songUrl;
        this.LIZLLL = d;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = j;
        this.LJII = songName;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = artistName;
    }
}
