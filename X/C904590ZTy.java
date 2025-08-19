package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ZTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904590ZTy {

    @SerializedName("timer_interval")
    public long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C904590ZTy) {
            return CheckNpe.checkEqual(((C904590ZTy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WidgetLifeCheckInfo$CheckInfo:%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C904590ZTy() {
        this(1000L);
    }

    public C904590ZTy(long j) {
        this.LIZ = j;
    }
}
