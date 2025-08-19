package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768940TzF {
    public final Function1<Boolean, Unit> LIZ;
    public final Function3<Integer, Boolean, String, Unit> LIZIZ;
    public final Function2<Integer, Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Integer, Unit> LJ;
    public final Function1<Boolean, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final C1EKL LJII;
    public final Function1<Integer, Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C768940TzF) {
            return CheckNpe.checkEqual(((C768940TzF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TrimEditPanelAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C768940TzF(Function1<? super Boolean, Unit> onBackCoverClick, Function3<? super Integer, ? super Boolean, ? super String, Unit> onSelectChange, Function2<? super Integer, ? super Integer, Unit> onSwapSlot, Function0<Unit> onPlayClick, Function1<? super Integer, Unit> onMoveTimePlayHead, Function1<? super Boolean, Unit> onExpanded, Function0<Unit> onAdd, C1EKL clipHandler, Function1<? super Integer, Unit> onDragStart, Function0<Unit> onDragEnd) {
        Intrinsics.checkNotNullParameter(onBackCoverClick, "onBackCoverClick");
        Intrinsics.checkNotNullParameter(onSelectChange, "onSelectChange");
        Intrinsics.checkNotNullParameter(onSwapSlot, "onSwapSlot");
        Intrinsics.checkNotNullParameter(onPlayClick, "onPlayClick");
        Intrinsics.checkNotNullParameter(onMoveTimePlayHead, "onMoveTimePlayHead");
        Intrinsics.checkNotNullParameter(onExpanded, "onExpanded");
        Intrinsics.checkNotNullParameter(onAdd, "onAdd");
        Intrinsics.checkNotNullParameter(clipHandler, "clipHandler");
        Intrinsics.checkNotNullParameter(onDragStart, "onDragStart");
        Intrinsics.checkNotNullParameter(onDragEnd, "onDragEnd");
        this.LIZ = onBackCoverClick;
        this.LIZIZ = onSelectChange;
        this.LIZJ = onSwapSlot;
        this.LIZLLL = onPlayClick;
        this.LJ = onMoveTimePlayHead;
        this.LJFF = onExpanded;
        this.LJI = onAdd;
        this.LJII = clipHandler;
        this.LJIIIIZZ = onDragStart;
        this.LJIIIZ = onDragEnd;
    }
}
