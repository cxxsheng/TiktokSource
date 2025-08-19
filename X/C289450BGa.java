package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289450BGa {

    @SerializedName("reason_type_id")
    public final int LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("toast")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C289450BGa) {
            return CheckNpe.checkEqual(((C289450BGa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdReportItem:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C289450BGa() {
        this(0, "", "");
    }

    public C289450BGa(int i, String text, String toast) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = i;
        this.LIZIZ = text;
        this.LIZJ = toast;
    }
}
