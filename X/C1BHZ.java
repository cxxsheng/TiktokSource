package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BHZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BHZ {

    @SerializedName("show_snackbar_with_condition")
    public final int LIZ;

    @SerializedName("enter_last_days_a")
    public final int LIZIZ;

    @SerializedName("enter_c2_days")
    public final int LIZJ;

    @SerializedName("click_last_days_c")
    public final int LIZLLL;

    @SerializedName("click_c2_cell_days")
    public final int LJ;

    @SerializedName("snackbar_guide_text")
    public final String LJFF;

    @SerializedName("snackbar_button_text")
    public final String LJI;

    @SerializedName("show_snackbar_count")
    public final int LJII;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), this.LJFF, this.LJI, Integer.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1BHZ) {
            return CheckNpe.checkEqual(((C1BHZ) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("C2SwitchDirectlySnackBarConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public C1BHZ() {
        this(0, 0, 0, 0, 0, "设置单击切换模式,一键发现更多兴趣内容", "确认", 0);
    }

    public C1BHZ(int i, int i2, int i3, int i4, int i5, String snackBarText, String snackBarBtnText, int i6) {
        Intrinsics.checkNotNullParameter(snackBarText, "snackBarText");
        Intrinsics.checkNotNullParameter(snackBarBtnText, "snackBarBtnText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = snackBarText;
        this.LJI = snackBarBtnText;
        this.LJII = i6;
    }
}
