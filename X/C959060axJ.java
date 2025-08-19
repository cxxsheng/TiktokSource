package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0axJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959060axJ {

    @SerializedName("pre_status")
    public int LIZ;

    @SerializedName("result_status")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959060axJ) {
            return CheckNpe.checkEqual(((C959060axJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PermissionStatusData:%s,%s", LIZ());
    }

    public C959060axJ() {
        this(0, 0);
    }

    public C959060axJ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
