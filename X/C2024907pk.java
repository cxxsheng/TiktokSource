package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2024907pk {

    @SerializedName("enable_fission")
    public boolean LIZ;

    @SerializedName("enable_auto_read_invite_code")
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2024907pk) {
            return CheckNpe.checkEqual(((C2024907pk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DogFissionConfigData:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C2024907pk() {
        this(false, false);
    }

    public C2024907pk(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
