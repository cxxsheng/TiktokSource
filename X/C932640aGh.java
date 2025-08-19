package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932640aGh {

    @SerializedName("show_count")
    public int LIZ;

    @SerializedName("last_show_time")
    public long LIZIZ;

    @SerializedName("first_show_time")
    public long LIZJ;

    @SerializedName("op_record")
    public int LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C932640aGh) {
            return CheckNpe.checkEqual(((C932640aGh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyInfo:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public C932640aGh() {
        this(-1, -1L, -1L, 0);
    }

    public C932640aGh(int i, long j, long j2, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i2;
    }

    public static C932640aGh LIZ(C932640aGh c932640aGh, long j, int i, int i2) {
        int i3;
        long j2;
        int i4 = i;
        long j3 = j;
        if ((i2 & 1) != 0) {
            i3 = c932640aGh.LIZ;
        } else {
            i3 = 0;
        }
        if ((i2 & 2) != 0) {
            j3 = c932640aGh.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            j2 = c932640aGh.LIZJ;
        } else {
            j2 = 0;
        }
        if ((i2 & 8) != 0) {
            i4 = c932640aGh.LIZLLL;
        }
        return new C932640aGh(i3, j3, j2, i4);
    }
}
