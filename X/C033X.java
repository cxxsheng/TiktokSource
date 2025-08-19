package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033X, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033X {

    @SerializedName("enable_bytesync_push_settings")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033X) {
            return CheckNpe.checkEqual(((C033X) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CJSDKSettingsConfigBean:%s", LIZ());
    }

    public C033X() {
        this(0);
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public C033X(int i) {
        this.LIZ = i;
    }
}
