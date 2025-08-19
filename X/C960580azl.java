package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960580azl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("local_time")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960580azl) {
            return CheckNpe.checkEqual(((C960580azl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImImprovedContinuesChatLocalDebugConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C960580azl() {
        this(false, false);
    }

    public C960580azl(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
