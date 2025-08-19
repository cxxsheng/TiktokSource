package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.084k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20999084k {

    @SerializedName("user_device_record_status")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20999084k) {
            return CheckNpe.checkEqual(((C20999084k) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoginHistoryFeatureStateResponse$Data:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C20999084k() {
        this(0);
    }

    public C20999084k(int i) {
        this.LIZ = i;
    }
}
