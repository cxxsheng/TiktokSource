package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQI, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQI {

    @SerializedName("picture_size_limit")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UQI) {
            return CheckNpe.checkEqual(((C0UQI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageSizeLimitSettings$SizeLimitConfig:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0UQI() {
        this(5000);
    }

    public C0UQI(int i) {
        this.LIZ = i;
    }
}
