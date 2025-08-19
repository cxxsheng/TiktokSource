package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1B6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203811B6y {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("max_count")
    public final int LIZIZ;

    @SerializedName("duration")
    public final int LIZJ;

    @SerializedName("clear_old")
    public final int LIZLLL;

    @SerializedName("show_in_replace")
    public final int LJ;

    @SerializedName("disable_big_banner_remove_toast")
    public final int LJFF;

    @SerializedName("switch_duration")
    public final long LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2203811B6y) {
            return CheckNpe.checkEqual(((C2203811B6y) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BannerConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final long LJII() {
        return this.LJI;
    }

    public C2203811B6y() {
        this(0, 3, 3000, 0, 0, 0, 0L);
    }

    public C2203811B6y(int i, int i2, int i3, int i4, int i5, int i6, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = j;
    }
}
