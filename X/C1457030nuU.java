package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;

/* renamed from: X.0nuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457030nuU {

    @SerializedName("state")
    public final int LIZ;

    @SerializedName("in")
    public final long LIZIZ;

    @SerializedName("out")
    public final long LIZJ;

    @SerializedName("stay")
    public final long LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final long LJ;

    @SerializedName("switch")
    public final long LJFF;

    @SerializedName("special_in")
    public final long LJI;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1457030nuU) {
            return CheckNpe.checkEqual(((C1457030nuU) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Duration:%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LIZLLL;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public C1457030nuU() {
        this(1, 800L, 1000L, 2000L, 2000L, 500L, 200L);
    }

    public C1457030nuU(int i, long j, long j2, long j3, long j4, long j5, long j6) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = j6;
    }
}
