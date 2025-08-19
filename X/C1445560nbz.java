package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0nbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445560nbz {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("preview_create_room")
    public boolean LIZIZ;

    @SerializedName("category_recyclerview")
    public boolean LIZJ;

    @SerializedName("player_view")
    public boolean LIZLLL;

    @SerializedName("live_performance")
    public boolean LJ;

    @SerializedName("data_collector")
    public boolean LJFF;

    @SerializedName("live_streamer")
    public boolean LJI;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1445560nbz) {
            return CheckNpe.checkEqual(((C1445560nbz) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveGameLinkConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C1445560nbz() {
        this(false, false, false, false, false, false, false);
    }

    public C1445560nbz(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
    }
}
