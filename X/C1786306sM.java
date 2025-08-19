package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.06sM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1786306sM {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("delay_time")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1786306sM) {
            return CheckNpe.checkEqual(((C1786306sM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PullStreamChangeConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1786306sM() {
        this(true, 0L);
    }

    public C1786306sM(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
