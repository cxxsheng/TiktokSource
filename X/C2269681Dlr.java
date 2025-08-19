package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269681Dlr extends AbstractC2269701Dlt {
    public final String LIZ;
    public final C08D9 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2269681Dlr) {
            return CheckNpe.checkEqual(((C2269681Dlr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MotivateState$SendPositionMessage:%s,%s", LIZ());
    }

    public C2269681Dlr(C08D9 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = "updateCurrentAwemePosition";
        this.LIZIZ = value;
    }
}
