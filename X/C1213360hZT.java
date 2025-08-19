package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213360hZT {
    public final String LIZ;
    public final long LIZIZ;
    public final float LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final float LJFF;
    public final long LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Float.valueOf(this.LJFF), Long.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, Long.valueOf(this.LJIIIZ), this.LJIIJ, Integer.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1213360hZT) {
            return CheckNpe.checkEqual(((C1213360hZT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleScrollRecordInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1213360hZT(String direction, float f, long j, float f2, long j2, String searchId, String searchKeyword, long j3, String channel, int i) {
        float f3;
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(searchKeyword, "searchKeyword");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = direction;
        this.LIZIZ = 0L;
        this.LIZJ = f;
        this.LIZLLL = j;
        this.LJ = 0L;
        this.LJFF = f2;
        this.LJI = j2;
        this.LJII = searchId;
        this.LJIIIIZZ = searchKeyword;
        this.LJIIIZ = j3;
        this.LJIIJ = channel;
        this.LJIIJJI = i;
        if (j2 != 0) {
            f3 = f2 / j2;
        } else {
            f3 = 0.0f;
        }
        this.LJIIL = f3;
        this.LJIILIIL = j != 0 ? f / j : 0.0f;
    }
}
