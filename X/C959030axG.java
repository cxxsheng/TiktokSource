package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959030axG {

    @SerializedName("draw_tag_times_leave_enable")
    public boolean LIZ;

    @SerializedName("draw_tag_times_leave_max_time")
    public int LIZIZ;

    @SerializedName("draw_tag_times_leave_back_seconds")
    public long LIZJ;

    @SerializedName("draw_tag_close_icon_enable")
    public boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959030axG) {
            return CheckNpe.checkEqual(((C959030axG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VTagExitConfig:%s,%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C959030axG() {
        this(false, 60, 604800L, false);
    }

    public C959030axG(boolean z, int i, long j, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = z2;
    }
}
