package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Wa0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C829730Wa0 {

    @SerializedName("text_font_size")
    public final float LIZ;

    @SerializedName("icon_size")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C829730Wa0) {
            return CheckNpe.checkEqual(((C829730Wa0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeSideBarUiConfig$ImpartialUiConfig:%s,%s", LIZIZ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public C829730Wa0(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
