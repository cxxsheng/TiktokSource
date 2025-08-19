package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C684290Qm0 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C684290Qm0) {
            return CheckNpe.checkEqual(((C684290Qm0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanToolsActions:%s,%s", LIZ());
    }

    public C684290Qm0(Function0<Unit> onLightClick, Function0<Unit> onHistoryClick) {
        Intrinsics.checkNotNullParameter(onLightClick, "onLightClick");
        Intrinsics.checkNotNullParameter(onHistoryClick, "onHistoryClick");
        this.LIZ = onLightClick;
        this.LIZIZ = onHistoryClick;
    }
}
