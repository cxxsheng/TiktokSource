package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Qk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683080Qk3 {

    @SerializedName("font_default_zoom")
    public final float LIZ;

    @SerializedName("back_default_zoom")
    public final float LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C683080Qk3) {
            return CheckNpe.checkEqual(((C683080Qk3) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LoraCameraZoomConfig:%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZ;
    }

    public C683080Qk3(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
