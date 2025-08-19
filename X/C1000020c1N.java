package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0c1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000020c1N {

    @SerializedName("preload_timing")
    public final int LIZ;

    @SerializedName("use_cache")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1000020c1N) {
            return CheckNpe.checkEqual(((C1000020c1N) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyDiamondPreloadExperimentConfig:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1000020c1N() {
        this(0, 0);
    }

    public C1000020c1N(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
