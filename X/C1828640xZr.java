package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0xZr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828640xZr {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("large_mode_view_scale")
    public final float LIZIZ;

    @SerializedName("large_mode_font_scale")
    public final float LIZJ;

    @SerializedName("middle_mode_view_scale")
    public final float LIZLLL;

    public final Object[] LJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1828640xZr) {
            return CheckNpe.checkEqual(((C1828640xZr) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImBigFontStyleV3Config:%s,%s,%s,%s", LJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZLLL;
    }

    public C1828640xZr() {
        this(false, 1.15f, 1.0f, 1.05f);
    }

    public C1828640xZr(boolean z, float f, float f2, float f3) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
    }
}
