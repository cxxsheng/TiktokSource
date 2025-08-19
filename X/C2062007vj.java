package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.07vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2062007vj {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("path_exemption_list")
    public final List<String> LIZIZ;

    @SerializedName("host_exemption_list")
    public final List<String> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2062007vj) {
            return CheckNpe.checkEqual(((C2062007vj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkExemption$ExemptionConfig:%s,%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C2062007vj(boolean z, List<String> list, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
