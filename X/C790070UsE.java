package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790070UsE {
    public final Set<C790100UsH> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C790070UsE) {
            return CheckNpe.checkEqual(((C790070UsE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AViewSignalBuffer$RowViewAttachInfo:%s,%s", LIZ());
    }

    public C790070UsE(Set<C790100UsH> attachEvent, int i) {
        Intrinsics.checkNotNullParameter(attachEvent, "attachEvent");
        this.LIZ = attachEvent;
        this.LIZIZ = i;
    }
}
