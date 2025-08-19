package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0WZy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829710WZy {

    @SerializedName("icon_size")
    public final float LIZ;

    @SerializedName("text_font_size")
    public final float LIZIZ;

    @SerializedName("more_function_container_height")
    public final float LIZJ;

    @SerializedName("more_function_icon_size")
    public final float LIZLLL;

    @SerializedName("more_function_text_font_size")
    public final float LJ;

    public final Object[] LJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829710WZy) {
            return CheckNpe.checkEqual(((C829710WZy) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$GridUiConfig:%s,%s,%s,%s,%s", LJ());
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZLLL;
    }

    public final float LIZLLL() {
        return this.LJ;
    }

    public final float LJFF() {
        return this.LIZIZ;
    }

    public C829710WZy(float f, float f2, float f3, float f4, float f5) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = f5;
    }
}
