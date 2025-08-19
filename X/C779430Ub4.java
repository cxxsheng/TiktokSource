package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ub4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C779430Ub4 {

    @SerializedName("mv_one_key_same_switch")
    public final boolean LIZ;

    @SerializedName("mv_clipping_same_switch")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C779430Ub4) {
            return CheckNpe.checkEqual(((C779430Ub4) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Anchor:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C779430Ub4() {
        this(false, false);
    }

    public C779430Ub4(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
