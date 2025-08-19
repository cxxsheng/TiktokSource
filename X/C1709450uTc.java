package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709450uTc {

    @SerializedName("long_press_entrance")
    public final boolean LIZ;

    @SerializedName("multi_select_entrance")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709450uTc) {
            return CheckNpe.checkEqual(((C1709450uTc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ThreadReportEntryConfig:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1709450uTc() {
        this(true, true);
    }

    public C1709450uTc(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
