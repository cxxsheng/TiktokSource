package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0wX8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788510wX8 {

    @SerializedName("single_user_count")
    public final int LIZ;

    @SerializedName("max_count")
    public final int LIZIZ;

    @SerializedName("expire_time_in_hours")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1788510wX8) {
            return CheckNpe.checkEqual(((C1788510wX8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentPreloadConfigSetting$Config:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1788510wX8() {
        this(3, 40, 72L);
    }

    public C1788510wX8(int i, int i2, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
    }
}
