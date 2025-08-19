package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0CbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321040CbT {

    @SerializedName("collapse")
    public final boolean LIZ;

    @SerializedName("expand")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C321040CbT) {
            return CheckNpe.checkEqual(((C321040CbT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientStorage:%s,%s", LIZ());
    }

    public C321040CbT() {
        this(false, false);
    }

    public C321040CbT(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
