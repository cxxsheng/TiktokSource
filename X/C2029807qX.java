package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029807qX {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("refresh_interval_seconds")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2029807qX) {
            return CheckNpe.checkEqual(((C2029807qX) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImAbAwemeSafetyCheckConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C2029807qX() {
        this(false, 0L);
    }

    public C2029807qX(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
