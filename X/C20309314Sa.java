package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14Sa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20309314Sa {

    @SerializedName("expire_state")
    public final boolean LIZ;

    @SerializedName("acked_count")
    public final int LIZIZ;

    @SerializedName("reach_target")
    public final boolean LIZJ;

    @SerializedName("do_action")
    public final boolean LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20309314Sa) {
            return CheckNpe.checkEqual(((C20309314Sa) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTimerNetworkManager$CounterReportData:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public C20309314Sa() {
        this(false, 0, false, false);
    }

    public C20309314Sa(boolean z, int i, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = z3;
    }
}
