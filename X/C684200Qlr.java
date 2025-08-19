package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684200Qlr {
    public final Pair<Integer, Integer> LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684200Qlr) {
            return CheckNpe.checkEqual(((C684200Qlr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanFlashLightStates:%s,%s", LIZ());
    }

    public C684200Qlr(boolean z, Pair orientationState) {
        Intrinsics.checkNotNullParameter(orientationState, "orientationState");
        this.LIZ = orientationState;
        this.LIZIZ = z;
    }
}
