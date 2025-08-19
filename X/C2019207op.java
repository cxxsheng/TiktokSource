package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019207op {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("full_aweme_interval_seconds")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2019207op) {
            return CheckNpe.checkEqual(((C2019207op) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AwemeDetailOptimizeConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public C2019207op() {
        this(false, 0L);
    }

    public C2019207op(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
