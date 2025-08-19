package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UR7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UR7 {

    @SerializedName("preload_all")
    public boolean LIZ;

    @SerializedName("preload_way_opt")
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UR7) {
            return CheckNpe.checkEqual(((C0UR7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoFirstRefreshPreloadOptConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C0UR7() {
        this(false, false);
    }

    public C0UR7(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
