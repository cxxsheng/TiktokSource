package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960760b03 {

    @SerializedName("exit_when_click_negative_btn_n_times")
    public final int LIZ;

    @SerializedName("active_exit_m_days")
    public final long LIZIZ;

    @SerializedName("exit_when_pass_directly_r_times")
    public final int LIZJ;

    @SerializedName("passive_exit_s_days")
    public final long LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960760b03) {
            return CheckNpe.checkEqual(((C960760b03) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedContactPermissionCardExitFrequencyConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LIZLLL;
    }

    public C960760b03() {
        this(2, 30L, 3, 14L);
    }

    public C960760b03(int i, long j, int i2, long j2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
        this.LIZLLL = j2;
    }
}
