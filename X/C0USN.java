package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("weak_level")
    public final int LIZIZ;

    @SerializedName("weak_threshold")
    public final float LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USN) {
            return CheckNpe.checkEqual(((C0USN) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PadGoldenHouseBufferingExperiment$Config:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public C0USN() {
        this(false, -1, 0.0f);
    }

    public C0USN(boolean z, int i, float f) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
    }
}
