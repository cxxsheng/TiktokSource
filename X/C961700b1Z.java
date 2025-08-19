package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961700b1Z {

    @SerializedName("enable_act_common_opt")
    public final boolean LIZ;

    @SerializedName("enable_freq_check_opt")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961700b1Z) {
            return CheckNpe.checkEqual(((C961700b1Z) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckySdkInterceptOptConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C961700b1Z() {
        this(false, false);
    }

    public C961700b1Z(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
