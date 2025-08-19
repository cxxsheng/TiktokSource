package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849960XFv {

    @SerializedName("icon_size")
    public final float LIZ;

    @SerializedName("text_font_size")
    public final float LIZIZ;

    @SerializedName("vertical_margin")
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C849960XFv) {
            return CheckNpe.checkEqual(((C849960XFv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$RecentlyVisitedUserUiConfig:%s,%s,%s", LIZ());
    }

    public final float LIZIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public C849960XFv(float f, float f2, float f3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
    }
}
