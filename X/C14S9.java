package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.14S9, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14S9 {

    @SerializedName("delay_time")
    public final double LIZ;

    @SerializedName("request_count")
    public final int LIZIZ;

    @SerializedName("show_count")
    public final int LIZJ;

    @SerializedName("exit_interval")
    public final double LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Double.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14S9) {
            return CheckNpe.checkEqual(((C14S9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabPushGuideConfig:%s,%s,%s,%s", LIZJ());
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final double LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C14S9() {
        this(1.0d, 1000, 20, 7.0d);
    }

    public C14S9(double d, int i, int i2, double d2) {
        this.LIZ = d;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = d2;
    }
}
