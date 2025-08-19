package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ksT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340460ksT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("default_two_line")
    public final boolean LIZIZ;

    @SerializedName("delay_time")
    public final int LIZJ;

    @SerializedName("show_template_duration")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1340460ksT) {
            return CheckNpe.checkEqual(((C1340460ksT) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToolsDoubleLineAnchorConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public C1340460ksT() {
        this(false, true, 0, false);
    }

    public C1340460ksT(boolean z, boolean z2, int i, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
    }
}
