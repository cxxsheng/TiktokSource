package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BMC, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BMC {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("min_height")
    public final int LIZIZ;

    @SerializedName("left_slide_hide")
    public final int LIZJ;

    @SerializedName("right_slide_weak")
    public final int LIZLLL;

    @SerializedName("right_slide_weak_threshold")
    public final int LJ;

    @SerializedName("left_slide_tips_threshold")
    public final int LJFF;

    @SerializedName("left_slide_hide_threshold")
    public final int LJI;

    public final Object[] LJFF() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BMC) {
            return CheckNpe.checkEqual(((C1BMC) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DragConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJ;
    }

    public C1BMC() {
        this(0, 1762, 0, 0, 10, 40, 80);
    }

    public C1BMC(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }
}
