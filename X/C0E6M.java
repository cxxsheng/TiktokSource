package X;

import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0E6M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6M {

    @SerializedName("yata_session")
    public final String LIZ;

    @SerializedName("protocol_id")
    public final String LIZIZ;

    @SerializedName("operations")
    public final List<PatchInfo> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0E6M) {
            return CheckNpe.checkEqual(((C0E6M) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Patches:%s,%s,%s", LIZ());
    }

    public final List<PatchInfo> LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C0E6M() {
        this(null, null, null);
    }

    public final Long LIZLLL() {
        String str = this.LIZIZ;
        if (str != null) {
            return C0E6S.LIZ(str);
        }
        return null;
    }

    public C0E6M(String str, String str2, List<PatchInfo> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
