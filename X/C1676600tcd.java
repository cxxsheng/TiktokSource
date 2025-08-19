package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tcd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676600tcd {

    @SerializedName("time_interval")
    public final long LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("after_follow")
    public final boolean LIZJ;

    @SerializedName("after_digg")
    public final boolean LIZLLL;

    @SerializedName("after_click_comment_btn")
    public final boolean LJ;

    @SerializedName("after_collect")
    public final boolean LJFF;

    @SerializedName("after_click_share")
    public final boolean LJI;

    @SerializedName("after_comment_publish")
    public final boolean LJII;

    @SerializedName("after_first_play_complete")
    public final boolean LJIIIIZZ;

    public final Object[] LJII() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1676600tcd) {
            return CheckNpe.checkEqual(((C1676600tcd) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OtherProfilePredictOptConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LJII());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final long LJIIIIZZ() {
        return this.LIZ;
    }

    public C1676600tcd() {
        this(2000L, 1, false, false, false, false, false, false, false);
    }

    public C1676600tcd(long j, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
    }
}
