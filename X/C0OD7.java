package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0OD7, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OD7 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_drag_down")
    public boolean LIZIZ;

    @SerializedName("enable_system_back_anim")
    public boolean LIZJ;

    @SerializedName("async_opt")
    public final boolean LIZLLL;

    @SerializedName("swipe_background_opt")
    public final boolean LJ;

    @SerializedName("use_holder_card")
    public final boolean LJFF;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OD7) {
            return CheckNpe.checkEqual(((C0OD7) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DetailDragExitABV2$Config:%s,%s,%s,%s,%s,%s", LJ());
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

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LJFF;
    }

    public C0OD7() {
        this(false, false, true, false, false, false);
    }

    public C0OD7(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
    }
}
