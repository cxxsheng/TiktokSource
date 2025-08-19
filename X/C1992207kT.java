package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992207kT {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("cold_launch_duration_threshold")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1992207kT) {
            return CheckNpe.checkEqual(((C1992207kT) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ColdLaunchScene:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C1992207kT() {
        this(false, 30000);
    }

    public C1992207kT(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
