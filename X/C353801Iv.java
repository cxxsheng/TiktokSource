package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353801Iv {

    @SerializedName("resolve_target")
    public final boolean LIZ;

    @SerializedName("app_leave_scan")
    public final C353701Iu LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C353801Iv) {
            return CheckNpe.checkEqual(((C353801Iv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LaunchAfter:%s,%s", LIZ());
    }

    public C353801Iv() {
        this(true, new C353701Iu(false, 1000L));
    }

    public C353801Iv(boolean z, C353701Iu c353701Iu) {
        this.LIZ = z;
        this.LIZIZ = c353701Iu;
    }
}
