package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02yJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C804002yJ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("unselect_stop")
    public final boolean LIZIZ;

    @SerializedName("side_bar_opt")
    public final boolean LIZJ;

    @SerializedName("profile_opt")
    public final boolean LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C804002yJ) {
            return CheckNpe.checkEqual(((C804002yJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedWidgetAnimOpt:%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public C804002yJ() {
        this(false, false, false, false);
    }

    public C804002yJ(boolean z) {
        this(z, false, false, false);
    }

    public C804002yJ(boolean z, boolean z2) {
        this(z, z2, false, false);
    }

    public C804002yJ(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, false);
    }

    public C804002yJ(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
    }
}
