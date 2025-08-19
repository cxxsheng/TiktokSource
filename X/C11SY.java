package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11SY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SY {

    @SerializedName("enter_room_check_install_enable")
    public final boolean LIZ;

    @SerializedName("check_install_fail_push_enable")
    public final boolean LIZIZ;

    @SerializedName("install_fail_tips_strategy_time")
    public final int LIZJ;

    @SerializedName("enter_room_delay_milliseconds")
    public final long LIZLLL;

    @SerializedName("check_install_cancel_enable")
    public final boolean LJ;

    @SerializedName("push_delay_milliseconds")
    public final long LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11SY) {
            return CheckNpe.checkEqual(((C11SY) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InstallFailTipsConfig:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public final long LJI() {
        return this.LJFF;
    }

    public C11SY() {
        this(false, true, 15, 8000L, false, 5000L);
    }

    public C11SY(boolean z, boolean z2, int i, long j, boolean z3, long j2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = j;
        this.LJ = z3;
        this.LJFF = j2;
    }
}
