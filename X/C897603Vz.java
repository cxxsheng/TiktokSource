package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C897603Vz {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName("template_type")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C897603Vz) {
            return CheckNpe.checkEqual(((C897603Vz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateRequestBean:%s,%s", LIZ());
    }

    public C897603Vz(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
