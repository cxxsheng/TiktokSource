package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USD, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USD {

    @SerializedName("new_bubble")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USD) {
            return CheckNpe.checkEqual(((C0USD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HistoryChatShowInfo:%s", LIZ());
    }

    public C0USD() {
        this(false);
    }

    public C0USD(boolean z) {
        this.LIZ = z;
    }
}
