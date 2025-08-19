package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.09Ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2375509Ck {

    @SerializedName("pre_init_time_ms")
    public final long LIZ;

    @SerializedName("hint_time_ms")
    public final long LIZIZ;

    @SerializedName("preload_enable")
    public final boolean LIZJ;

    @SerializedName("preload_data_available_duration_ms")
    public final long LIZLLL;

    @SerializedName("preload_position")
    public final int LJ;

    @SerializedName("filter_ad_when_ad_ratio_bigger_than_main")
    public final boolean LJFF;

    @SerializedName("mid_ad_hint_btn_disable")
    public final boolean LJI;

    @SerializedName("mid_ad_card_disable")
    public final boolean LJII;

    public final Object[] LJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2375509Ck) {
            return CheckNpe.checkEqual(((C2375509Ck) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MLVideoMidAdsConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final long LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public C2375509Ck() {
        this(15000L, 5000L, false, 600000L, 1, false, false, false);
    }

    public C2375509Ck(long j, long j2, boolean z, long j3, int i, boolean z2, boolean z3, boolean z4) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = j3;
        this.LJ = i;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = z4;
    }
}
