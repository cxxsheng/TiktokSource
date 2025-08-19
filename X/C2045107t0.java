package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2045107t0 {

    @SerializedName("is_redpacket_show")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2045107t0) {
            return CheckNpe.checkEqual(((C2045107t0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UnLoginPendantData$UnLoginPendantBodyData:%s", LIZ());
    }

    public C2045107t0() {
        this(false);
    }

    public C2045107t0(boolean z) {
        this.LIZ = z;
    }
}
