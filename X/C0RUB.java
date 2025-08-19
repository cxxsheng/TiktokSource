package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RUB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUB {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("tool_prop_source_m_opacity")
    public final float LIZIZ;

    @SerializedName("tool_prop_source_f_opacity")
    public final float LIZJ;

    @SerializedName("tool_prop_target_m_opacity")
    public final float LIZLLL;

    @SerializedName("tool_prop_target_f_opacity")
    public final float LJ;

    public final Object[] LJFF() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RUB) {
            return CheckNpe.checkEqual(((C0RUB) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExternalOpacityConfig:%s,%s,%s,%s,%s", LJFF());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public C0RUB() {
        this(false, -1.0f, -1.0f, -1.0f, -1.0f);
    }

    public C0RUB(boolean z, float f, float f2, float f3, float f4) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
