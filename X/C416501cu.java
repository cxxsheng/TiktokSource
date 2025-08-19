package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01cu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C416501cu {

    @SerializedName("now")
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C416501cu) {
            return CheckNpe.checkEqual(((C416501cu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleExtra:%s", LIZ());
    }

    public C416501cu() {
        this(0L);
    }

    public C416501cu(long j) {
        this.LIZ = j;
    }
}
