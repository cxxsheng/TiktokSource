package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UOR, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UOR {

    @SerializedName("vv_num")
    public final int LIZ;

    @SerializedName("launch_times")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UOR) {
            return CheckNpe.checkEqual(((C0UOR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserAppLogFlushConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0UOR() {
        this(10, 5);
    }

    public C0UOR(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
