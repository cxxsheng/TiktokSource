package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557620qWj {

    @SerializedName("enable_detect")
    public final boolean LIZ;

    @SerializedName("enable_intercept")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1557620qWj) {
            return CheckNpe.checkEqual(((C1557620qWj) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdUrlCheckSwitchConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C1557620qWj() {
        this(true, false);
    }

    public C1557620qWj(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
