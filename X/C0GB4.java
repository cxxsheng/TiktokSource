package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GB4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GB4 {

    @SerializedName("order_type")
    public int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GB4) {
            return CheckNpe.checkEqual(((C0GB4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderCenterReqBody:%s", LIZ());
    }

    public C0GB4() {
        this(OrderType.UNKNOWN.getValue());
    }

    public final void LIZIZ(int i) {
        this.LIZ = i;
    }

    public C0GB4(int i) {
        this.LIZ = i;
    }
}
