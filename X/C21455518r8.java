package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18r8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21455518r8 {

    @SerializedName("when_to_load_more")
    public final int LIZ;

    @SerializedName("max_item_count")
    public final int LIZIZ;

    @SerializedName("first_request_ad_count")
    public final int LIZJ;

    @SerializedName("load_more_request_ad_count")
    public final int LIZLLL;

    @SerializedName("enable_correct_send_count")
    public final boolean LJ;

    @SerializedName("load_more_view_type")
    public final int LJFF;

    @SerializedName("first_request_loading_style")
    public final int LJI;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21455518r8) {
            return CheckNpe.checkEqual(((C21455518r8) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DrawConfig:%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public C21455518r8() {
        this(3, 20, 4, 4, true, 2, LoadingDialogStyle.NO_LOADING.getStyle());
    }

    public C21455518r8(int i, int i2, int i3, int i4, boolean z, int i5, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = z;
        this.LJFF = i5;
        this.LJI = i6;
    }
}
