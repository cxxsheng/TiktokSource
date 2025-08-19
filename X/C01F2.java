package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01F2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01F2 {

    @SerializedName("terminal_when_auto_accept")
    public final boolean LIZ;

    @SerializedName("terminal_when_illegal_publish")
    public final boolean LIZIZ;

    @SerializedName("terminal_when_illegal_capture")
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01F2) {
            return CheckNpe.checkEqual(((C01F2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrSecurityTerminalConfig:%s,%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C01F2() {
        this(false, false, false);
    }

    public C01F2(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
