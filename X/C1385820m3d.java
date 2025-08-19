package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385820m3d {
    public final Function0<Unit> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1385820m3d) {
            return CheckNpe.checkEqual(((C1385820m3d) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DirectExitAction:%s,%s", LIZ());
    }

    public C1385820m3d(Function0<Unit> actionRunnable, String actionKey) {
        Intrinsics.checkNotNullParameter(actionRunnable, "actionRunnable");
        Intrinsics.checkNotNullParameter(actionKey, "actionKey");
        this.LIZ = actionRunnable;
        this.LIZIZ = actionKey;
    }
}
