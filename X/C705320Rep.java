package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.VEDisplaySettings;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705320Rep {
    public final float LIZ;
    public final VEDisplaySettings.VEDisplayFitMode LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C705320Rep) {
            return CheckNpe.checkEqual(((C705320Rep) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordResolutionHelper$Strategy:%s,%s", LIZ());
    }

    public C705320Rep(float f, VEDisplaySettings.VEDisplayFitMode fitMode) {
        Intrinsics.checkNotNullParameter(fitMode, "fitMode");
        this.LIZ = f;
        this.LIZIZ = fitMode;
    }
}
