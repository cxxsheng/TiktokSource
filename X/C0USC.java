package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USC, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USC {

    @SerializedName("new_bubble")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USC) {
            return CheckNpe.checkEqual(((C0USC) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowInfo:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C0USC() {
        this(false);
    }

    public C0USC(boolean z) {
        this.LIZ = z;
    }
}
