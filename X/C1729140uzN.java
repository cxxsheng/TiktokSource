package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uzN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729140uzN {

    @SerializedName("maxTaskNum")
    public final int LIZ;

    @SerializedName("maxPostNum")
    public final int LIZIZ;

    @SerializedName("costWindowCapacity")
    public final int LIZJ;

    @SerializedName("costWMinAvailableSize")
    public final int LIZLLL;

    @SerializedName("useThreadHanCover")
    public final boolean LJ;

    @SerializedName("postDelayMs")
    public final long LJFF;

    @SerializedName("reducePreloadOpt")
    public final boolean LJI;

    @SerializedName("instantUseThreadHanTask")
    public final boolean LJII;

    @SerializedName("optedViewFollowFragment")
    public final boolean LJIIIIZZ;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1729140uzN) {
            return CheckNpe.checkEqual(((C1729140uzN) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImConvPagePerfOpt1SettingConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final long LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LJIIIZ() {
        return this.LJ;
    }

    public C1729140uzN() {
        this(0, 1, 10, 0, true, 0L, true, true, true);
    }

    public C1729140uzN(int i, int i2, int i3, int i4, boolean z, long j, boolean z2, boolean z3, boolean z4) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = z2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
    }
}
