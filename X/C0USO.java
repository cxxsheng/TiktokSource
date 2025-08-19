package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USO {

    @SerializedName("exit_live_for_call_with_rough_way")
    public final boolean LIZ;

    @SerializedName("exit_live_for_call_timeout")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USO) {
            return CheckNpe.checkEqual(((C0USO) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveInteractionConfig:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C0USO() {
        this(true, 5000L);
    }

    public C0USO(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
