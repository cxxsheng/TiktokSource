package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718130uhc {

    @SerializedName("show_line_fix")
    public final boolean LIZ;

    @SerializedName("action_jump_in_group_fix")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718130uhc) {
            return CheckNpe.checkEqual(((C1718130uhc) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImActionBarErrorFix$Config:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1718130uhc() {
        this(false, false);
    }

    public C1718130uhc(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
