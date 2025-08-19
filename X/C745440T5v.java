package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0T5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745440T5v {

    @SerializedName("tab_position")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C745440T5v) {
            return CheckNpe.checkEqual(((C745440T5v) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabPositionInfo:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C745440T5v(int i) {
        this.LIZ = i;
    }
}
