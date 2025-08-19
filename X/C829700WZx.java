package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829700WZx {

    @SerializedName("text_font_size")
    public final float LIZ;

    @SerializedName("icon_size")
    public final float LIZIZ;

    @SerializedName("sub_text_font_size")
    public final float LIZJ;

    @SerializedName("arrow_size")
    public final float LIZLLL;

    @SerializedName("more_function_container_height")
    public final float LJ;

    @SerializedName("more_function_icon_size")
    public final float LJFF;

    @SerializedName("more_function_text_font_size")
    public final float LJI;

    public final Object[] LJFF() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829700WZx) {
            return CheckNpe.checkEqual(((C829700WZx) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$ListUiConfig:%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final float LIZ() {
        return this.LIZLLL;
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LJFF;
    }

    public final float LJ() {
        return this.LJI;
    }

    public final float LJI() {
        return this.LIZJ;
    }

    public final float LJII() {
        return this.LIZ;
    }

    public C829700WZx(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
    }
}
