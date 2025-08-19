package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Qy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C374901Qy {

    @SerializedName("sync_init_needed")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C374901Qy) {
            return CheckNpe.checkEqual(((C374901Qy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GatewayOptConfig$GatewayOpt:%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C374901Qy() {
        this(true);
    }

    public C374901Qy(boolean z) {
        this.LIZ = z;
    }
}
