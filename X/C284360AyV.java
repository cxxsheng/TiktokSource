package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284360AyV {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("value")
    public final String LIZIZ;

    @SerializedName("sample")
    public final double LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C284360AyV) {
            return CheckNpe.checkEqual(((C284360AyV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FpsMonitorExtraSampleHitExperiment$ExtraEntry:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C284360AyV(String key, String value, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = value;
        this.LIZJ = d;
    }
}
