package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2074107xg {

    @SerializedName("quick_slide_mixed_area_show_second")
    public final int LIZ;

    @SerializedName("quick_slide_mixed_area_show_color_second")
    public final int LIZIZ;

    @SerializedName("quick_slide_mixed_area_switch_second")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2074107xg) {
            return CheckNpe.checkEqual(((C2074107xg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdQuickSlideParams:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C2074107xg() {
        this(-1, -1, -1);
    }

    public C2074107xg(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
