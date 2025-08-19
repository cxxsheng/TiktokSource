package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0joI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1299430joI {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("fix_hp_activity_anim_style")
    public final boolean LIZIZ;

    @SerializedName("fix_hp_pinch_end_show_bottom_activity")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1299430joI) {
            return CheckNpe.checkEqual(((C1299430joI) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HpMainStructSwipeBackConfigExp$MainStructSwipeBackPageData:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C1299430joI() {
        this(false, true, true);
    }

    public C1299430joI(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
