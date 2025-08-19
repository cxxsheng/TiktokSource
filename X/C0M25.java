package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0M25, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M25 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_enter_anim")
    public final boolean LIZIZ;

    @SerializedName("enable_status_bar_update")
    public final boolean LIZJ;

    @SerializedName("max_scale_value")
    public final float LIZLLL;

    @SerializedName("min_scale_value")
    public final float LJ;

    @SerializedName("double_click_scale_value")
    public final float LJFF;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0M25) {
            return CheckNpe.checkEqual(((C0M25) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GestureConfigure:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final float LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public final float LJ() {
        return this.LJ;
    }

    public C0M25() {
        this(true, true, true, 10.0f, 0.7f, 3.0f);
    }

    public C0M25(boolean z, boolean z2, boolean z3, float f, float f2, float f3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = f3;
    }
}
