package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849950XFu {

    @SerializedName("dot_badge_size")
    public final float LIZ;

    @SerializedName("number_badge_size")
    public final float LIZIZ;

    @SerializedName("number_badge_font_size")
    public final float LIZJ;

    @SerializedName("text_badge_size")
    public final float LIZLLL;

    @SerializedName("text_badge_font_size")
    public final float LJ;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C849950XFu) {
            return CheckNpe.checkEqual(((C849950XFu) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$BadgeUiConfig:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LJ;
    }

    public final float LJFF() {
        return this.LIZLLL;
    }

    public C849950XFu(float f, float f2, float f3, float f4, float f5) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
    }
}
