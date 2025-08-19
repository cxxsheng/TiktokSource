package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919390zwE {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_calc_screen")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919390zwE) {
            return CheckNpe.checkEqual(((C1919390zwE) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindmillLiveWindowConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1919390zwE() {
        this(false, false);
    }

    public C1919390zwE(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
