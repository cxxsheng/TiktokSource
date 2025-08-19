package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0cZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021230cZa {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("skip_count")
    public final int LIZIZ;

    @SerializedName("delay_count")
    public final int LIZJ;

    @SerializedName("delay_time")
    public final long LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1021230cZa) {
            return CheckNpe.checkEqual(((C1021230cZa) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedModuleBindDelayConfig:%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1021230cZa() {
        this(false, 0, 2, 0L);
    }

    public C1021230cZa(boolean z, int i, int i2, long j) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
    }
}
