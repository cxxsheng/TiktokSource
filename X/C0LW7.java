package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0LW7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LW7 {

    @SerializedName("cnt")
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LW7) {
            return CheckNpe.checkEqual(((C0LW7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveMsgOnlineUserStatus:%s", LIZ());
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C0LW7() {
        this(0L);
    }

    public C0LW7(long j) {
        this.LIZ = j;
    }
}
