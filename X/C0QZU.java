package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZU {
    public final Function0<Unit> LIZ;
    public final Function1<C0QZS, Unit> LIZIZ;
    public final Function2<C769110TzW, Integer, Unit> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function1<Integer, Unit> LJ;
    public final Function0<Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QZU) {
            return CheckNpe.checkEqual(((C0QZU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlotEditAction:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0QZU(Function0 dismiss, Function0 onClickPlayBtn, Function1 onClickFunctionItem, Function1 onUserTouchProgress, Function1 onProgressChanged, Function2 onClickItemAction) {
        Intrinsics.checkNotNullParameter(dismiss, "dismiss");
        Intrinsics.checkNotNullParameter(onClickFunctionItem, "onClickFunctionItem");
        Intrinsics.checkNotNullParameter(onClickItemAction, "onClickItemAction");
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(onClickPlayBtn, "onClickPlayBtn");
        this.LIZ = dismiss;
        this.LIZIZ = onClickFunctionItem;
        this.LIZJ = onClickItemAction;
        this.LIZLLL = onUserTouchProgress;
        this.LJ = onProgressChanged;
        this.LJFF = onClickPlayBtn;
    }
}
