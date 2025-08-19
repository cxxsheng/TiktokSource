package X;

import android.view.SurfaceView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373800lkF {
    public final Function1<SurfaceView, Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public final Function2<Integer, Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1373800lkF) {
            return CheckNpe.checkEqual(((C1373800lkF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiEnhanceActions:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1373800lkF(Function0 cancel, Function0 confirm, Function0 onCompareStart, Function0 onCompareEnd, Function1 onSurfaceInflate, Function1 onAdjustBarChange, Function2 onAdjustBarFreeze) {
        Intrinsics.checkNotNullParameter(onSurfaceInflate, "onSurfaceInflate");
        Intrinsics.checkNotNullParameter(onAdjustBarChange, "onAdjustBarChange");
        Intrinsics.checkNotNullParameter(onAdjustBarFreeze, "onAdjustBarFreeze");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(onCompareStart, "onCompareStart");
        Intrinsics.checkNotNullParameter(onCompareEnd, "onCompareEnd");
        this.LIZ = onSurfaceInflate;
        this.LIZIZ = onAdjustBarChange;
        this.LIZJ = onAdjustBarFreeze;
        this.LIZLLL = cancel;
        this.LJ = confirm;
        this.LJFF = onCompareStart;
        this.LJI = onCompareEnd;
    }
}
