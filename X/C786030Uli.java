package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uli, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786030Uli {
    public final int LIZ;
    public final InterfaceC786040Ulj LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786030Uli) {
            return CheckNpe.checkEqual(((C786030Uli) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyGuideSceneBean:%s,%s", LIZ());
    }

    public C786030Uli(int i, InterfaceC786040Ulj trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.LIZ = i;
        this.LIZIZ = trigger;
    }
}
