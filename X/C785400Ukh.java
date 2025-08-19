package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ukh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785400Ukh {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("perf_level")
    public final int LIZIZ;

    @SerializedName("min")
    public final float LIZJ;

    @SerializedName("max")
    public final float LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C785400Ukh) {
            return CheckNpe.checkEqual(((C785400Ukh) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdSelectDelay2FirstFramePythiaOptConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZIZ() {
        return this.LIZLLL;
    }

    public final float LIZJ() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C785400Ukh() {
        this(false, 1, 0.0f, 100.0f);
    }

    public C785400Ukh(boolean z, int i, float f, float f2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = f;
        this.LIZLLL = f2;
    }
}
