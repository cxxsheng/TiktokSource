package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1992307kU {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enter_background_duration_threshold")
    public final int LIZIZ;

    @SerializedName("cold_launch_duration_threshold")
    public final int LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1992307kU) {
            return CheckNpe.checkEqual(((C1992307kU) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrictBackgroundScene:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1992307kU() {
        this(false, 15000, 20000);
    }

    public C1992307kU(boolean z, int i, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
