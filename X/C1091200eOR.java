package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091200eOR {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("radius")
    public final int LIZIZ;

    @SerializedName("color_str")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1091200eOR) {
            return CheckNpe.checkEqual(((C1091200eOR) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LPPBlurBackgroundExp$Config:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1091200eOR() {
        this(false, 400, "#B0000000");
    }

    public C1091200eOR(boolean z, int i, String colorStr) {
        Intrinsics.checkNotNullParameter(colorStr, "colorStr");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = colorStr;
    }
}
