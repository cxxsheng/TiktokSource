package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b2I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962150b2I {

    @SerializedName("login_time")
    public long LIZ;

    @SerializedName("login_type")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C962150b2I) {
            return CheckNpe.checkEqual(((C962150b2I) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TxLoginSession:%s,%s", LIZ());
    }

    public C962150b2I() {
        this(0L, -1);
    }

    public C962150b2I(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
