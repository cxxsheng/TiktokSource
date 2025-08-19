package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vUN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748360vUN {

    @SerializedName("not_allow")
    public final boolean LIZ;

    @SerializedName("is_normal_pass")
    public final boolean LIZIZ;

    @SerializedName("is_recover_pass")
    public final boolean LIZJ;

    @SerializedName("is_notice_push_guide_force_show")
    public final boolean LIZLLL;

    @SerializedName("is_same_date_optimize")
    public final boolean LJ;

    @SerializedName("is_widget_compatible")
    public final boolean LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1748360vUN) {
            return CheckNpe.checkEqual(((C1748360vUN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMContinuesChatPushGuideLocalConfig:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C1748360vUN() {
        this(false, false, false, false, true, true);
    }

    public C1748360vUN(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
