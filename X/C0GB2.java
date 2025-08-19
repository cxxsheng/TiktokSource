package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GB2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GB2 {

    @SerializedName("upper_limit")
    public long LIZ;

    @SerializedName("lower_limit")
    public long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GB2) {
            return CheckNpe.checkEqual(((C0GB2) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeConfig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C0GB2() {
        this(5000L, 300L);
    }

    public C0GB2(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
