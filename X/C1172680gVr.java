package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172680gVr {
    public final String LIZ;
    public final List<C1172690gVs> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1172680gVr) {
            return CheckNpe.checkEqual(((C1172680gVr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabActionSet:%s,%s", LIZ());
    }

    public C1172680gVr(String tabName, List<C1172690gVs> actionCombinations) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(actionCombinations, "actionCombinations");
        this.LIZ = tabName;
        this.LIZIZ = actionCombinations;
    }
}
