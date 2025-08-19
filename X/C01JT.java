package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01JT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JT {

    @SerializedName("enable_add_bypass_token")
    public final boolean LIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01JT) {
            return CheckNpe.checkEqual(((C01JT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BDACSSettingsModel:%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C01JT() {
        this(true);
    }

    public C01JT(boolean z) {
        this.LIZ = z;
    }
}
