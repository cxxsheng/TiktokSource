package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960860b0D {

    @SerializedName("draft_count")
    public final int LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960860b0D) {
            return CheckNpe.checkEqual(((C960860b0D) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SenderRetrySendInfo:%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C960860b0D() {
        this(0);
    }

    public C960860b0D(int i) {
        this.LIZ = i;
    }
}
