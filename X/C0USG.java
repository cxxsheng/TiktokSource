package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USG, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USG {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("exp_value")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USG) {
            return CheckNpe.checkEqual(((C0USG) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMOnceSeeEnduranceConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0USG() {
        this(true, 3);
    }

    public C0USG(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
