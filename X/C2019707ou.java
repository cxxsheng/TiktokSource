package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07ou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019707ou {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("default_sr_potential")
    public final float LIZIZ;

    @SerializedName("default_sr_potential_ad")
    public final float LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2019707ou) {
            return CheckNpe.checkEqual(((C2019707ou) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SRPotentialDefaultConfig:%s,%s,%s", LIZJ());
    }

    public final float LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C2019707ou() {
        this(0, 0.0f, 0.0f);
    }

    public C2019707ou(int i, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
