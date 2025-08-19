package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ts6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764510Ts6 {
    public final Function0<InterfaceC756950Tfu> LIZ;
    public final Function1<InterfaceC741680SwN, Unit> LIZIZ;
    public final Function1<InterfaceC741680SwN, Unit> LIZJ;
    public final Function1<InterfaceC741680SwN, Unit> LIZLLL;
    public final Function3<InterfaceC741680SwN, Integer, Integer, Unit> LJ;
    public final Function1<InterfaceC741680SwN, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C764510Ts6) {
            return CheckNpe.checkEqual(((C764510Ts6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniNoteThumbnailAction:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C764510Ts6(Function0<? extends InterfaceC756950Tfu> getInfProject, Function1<? super InterfaceC741680SwN, Unit> onSelect, Function1<? super InterfaceC741680SwN, Unit> onDelete, Function1<? super InterfaceC741680SwN, Unit> onSwapStart, Function3<? super InterfaceC741680SwN, ? super Integer, ? super Integer, Unit> onSwapEnd, Function1<? super InterfaceC741680SwN, Unit> onPlayClick, Function0<Unit> onDragEnd, Function0<Unit> onAdd) {
        Intrinsics.checkNotNullParameter(getInfProject, "getInfProject");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        Intrinsics.checkNotNullParameter(onSwapStart, "onSwapStart");
        Intrinsics.checkNotNullParameter(onSwapEnd, "onSwapEnd");
        Intrinsics.checkNotNullParameter(onPlayClick, "onPlayClick");
        Intrinsics.checkNotNullParameter(onDragEnd, "onDragEnd");
        Intrinsics.checkNotNullParameter(onAdd, "onAdd");
        this.LIZ = getInfProject;
        this.LIZIZ = onSelect;
        this.LIZJ = onDelete;
        this.LIZLLL = onSwapStart;
        this.LJ = onSwapEnd;
        this.LJFF = onPlayClick;
        this.LJI = onDragEnd;
        this.LJII = onAdd;
    }
}
