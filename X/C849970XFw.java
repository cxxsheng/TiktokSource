package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849970XFw {

    @SerializedName("icon_size")
    public final float LIZ;

    @SerializedName("text_font_size")
    public final float LIZIZ;

    @SerializedName("sub_text_font_size")
    public final float LIZJ;

    @SerializedName("hint_font_size")
    public final float LIZLLL;

    @SerializedName("opt_hint_font_size")
    public final float LJ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C849970XFw) {
            return CheckNpe.checkEqual(((C849970XFw) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$NotificationUiConfig:%s,%s,%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZLLL;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LJ;
    }

    public final float LJ() {
        return this.LIZJ;
    }

    public C849970XFw(float f, float f2, float f3, float f4, float f5) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
    }
}
