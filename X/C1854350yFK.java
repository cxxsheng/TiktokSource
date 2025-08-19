package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0yFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854350yFK {

    @SerializedName("delay")
    public final int LIZ;

    @SerializedName("heartbeat")
    public final int LIZIZ;

    @SerializedName("im_heartbeat")
    public final int LIZJ;

    @SerializedName("group_delay")
    public final int LIZLLL;

    @SerializedName("server_update_threshold")
    public final double LJ;

    @SerializedName("long_heartbeat")
    public final int LJFF;

    public final Object[] LJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1854350yFK) {
            return CheckNpe.checkEqual(((C1854350yFK) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserActiveStatusConfig:%s,%s,%s,%s,%s,%s", LJ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public static C1854350yFK LIZ(C1854350yFK c1854350yFK) {
        int i = c1854350yFK.LIZ;
        int i2 = c1854350yFK.LIZIZ;
        int i3 = c1854350yFK.LIZJ;
        int i4 = c1854350yFK.LIZLLL;
        double d = c1854350yFK.LJ;
        int i5 = c1854350yFK.LJFF;
        c1854350yFK.getClass();
        return new C1854350yFK(i, i2, i3, i4, d, i5);
    }

    public C1854350yFK(int i, int i2, int i3, int i4, double d, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = d;
        this.LJFF = i5;
    }
}
