package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rct, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704120Rct {
    public final boolean LIZ;
    public final Function0<Boolean> LIZIZ;

    public C704120Rct() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C704120Rct) {
            return CheckNpe.checkEqual(((C704120Rct) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CameraDegradationConfig:%s,%s", LIZ());
    }

    public /* synthetic */ C704120Rct(int i) {
        this(false, AFLambdaS314S0000000_16.get$arr$(546));
    }

    public C704120Rct(boolean z, Function0<Boolean> forbidOpenCameraInBackground) {
        Intrinsics.checkNotNullParameter(forbidOpenCameraInBackground, "forbidOpenCameraInBackground");
        this.LIZ = z;
        this.LIZIZ = forbidOpenCameraInBackground;
    }
}
