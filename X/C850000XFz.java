package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850000XFz {

    @SerializedName("icon_size")
    public final float LIZ;

    @SerializedName("icon_corner_radius")
    public final float LIZIZ;

    @SerializedName("text_font_size")
    public final float LIZJ;

    @SerializedName("vertical_margin")
    public final float LIZLLL;

    @SerializedName("banner_icon_size")
    public final float LJ;

    @SerializedName("banner_text_font_size")
    public final float LJFF;

    @SerializedName("max_text_badge_width")
    public final float LJI;

    @SerializedName("recommend_reason_font_size")
    public final float LJII;

    public final Object[] LJFF() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Float.valueOf(this.LJFF), Float.valueOf(this.LJI), Float.valueOf(this.LJII)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C850000XFz) {
            return CheckNpe.checkEqual(((C850000XFz) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$RecentlyVisitedAppUiConfig:%s,%s,%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final float LIZ() {
        return this.LJ;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LJI;
    }

    public final float LJI() {
        return this.LJII;
    }

    public final float LJII() {
        return this.LIZJ;
    }

    public final float LJIIIIZZ() {
        return this.LIZLLL;
    }

    public C850000XFz(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
        this.LJFF = f6;
        this.LJI = f7;
        this.LJII = f8;
    }
}
