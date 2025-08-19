package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0O8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618780O8r {

    @SerializedName("day")
    public final int LIZ;

    @SerializedName("max_times")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C618780O8r) {
            return CheckNpe.checkEqual(((C618780O8r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowRuleModel:%s,%s", LIZ());
    }

    public C618780O8r() {
        this(14, 1);
    }

    public C618780O8r(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
