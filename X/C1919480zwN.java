package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919480zwN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enter_animate_opt")
    public final boolean LIZIZ;

    @SerializedName("preload_cover")
    public final int LIZJ;

    @SerializedName("doFrame_opt")
    public final boolean LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919480zwN) {
            return CheckNpe.checkEqual(((C1919480zwN) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptimizeConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C1919480zwN() {
        this(false, true, 0, true);
    }

    public C1919480zwN(boolean z, boolean z2, int i, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
    }
}
