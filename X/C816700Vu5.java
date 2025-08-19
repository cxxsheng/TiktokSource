package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vu5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816700Vu5 {

    @SerializedName("enable_measure")
    public final boolean LIZ;

    @SerializedName("enable_debug")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C816700Vu5) {
            return CheckNpe.checkEqual(((C816700Vu5) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LandscapeCalcParamConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C816700Vu5() {
        this(false, false);
    }

    public C816700Vu5(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
