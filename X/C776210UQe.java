package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776210UQe {

    @SerializedName("enable")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776210UQe) {
            return CheckNpe.checkEqual(((C776210UQe) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchJumpOuterSettings$SearchJumpOuterBean:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C776210UQe() {
        this(true);
    }

    public C776210UQe(boolean z) {
        this.LIZ = z;
    }
}
