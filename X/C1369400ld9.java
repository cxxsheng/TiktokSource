package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ld9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369400ld9 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<C1369290lcy, Unit> LIZLLL;
    public final Function1<C1369280lcx, Unit> LJ;
    public final Function1<C1369280lcx, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function1<C1369280lcx, Unit> LJIIJ;
    public final Function1<Integer, Unit> LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final Function0<Unit> LJIILIIL;
    public final Function0<Unit> LJIILJJIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1369400ld9) {
            return CheckNpe.checkEqual(((C1369400ld9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterUIActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1369400ld9(Function0<Unit> outsideTouch, Function0<Unit> adjustClick, Function0<Unit> clearClick, Function1<? super C1369290lcy, Unit> tabClick, Function1<? super C1369280lcx, Unit> contentClick, Function1<? super C1369280lcx, Unit> itemShowBlock, Function0<Unit> onConfirm, Function0<Unit> onCancel, Function0<Unit> onRightBottomBtnClick, Function0<Unit> onScroll, Function1<? super C1369280lcx, Unit> scrollEnd, Function1<? super Integer, Unit> onSeekBarProgress, Function0<Unit> onSeekBarProgressStop, Function0<Unit> onCompareBtnTouching, Function0<Unit> onCompareBtnTouchingEnd) {
        Intrinsics.checkNotNullParameter(outsideTouch, "outsideTouch");
        Intrinsics.checkNotNullParameter(adjustClick, "adjustClick");
        Intrinsics.checkNotNullParameter(clearClick, "clearClick");
        Intrinsics.checkNotNullParameter(tabClick, "tabClick");
        Intrinsics.checkNotNullParameter(contentClick, "contentClick");
        Intrinsics.checkNotNullParameter(itemShowBlock, "itemShowBlock");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onRightBottomBtnClick, "onRightBottomBtnClick");
        Intrinsics.checkNotNullParameter(onScroll, "onScroll");
        Intrinsics.checkNotNullParameter(scrollEnd, "scrollEnd");
        Intrinsics.checkNotNullParameter(onSeekBarProgress, "onSeekBarProgress");
        Intrinsics.checkNotNullParameter(onSeekBarProgressStop, "onSeekBarProgressStop");
        Intrinsics.checkNotNullParameter(onCompareBtnTouching, "onCompareBtnTouching");
        Intrinsics.checkNotNullParameter(onCompareBtnTouchingEnd, "onCompareBtnTouchingEnd");
        this.LIZ = outsideTouch;
        this.LIZIZ = adjustClick;
        this.LIZJ = clearClick;
        this.LIZLLL = tabClick;
        this.LJ = contentClick;
        this.LJFF = itemShowBlock;
        this.LJI = onConfirm;
        this.LJII = onCancel;
        this.LJIIIIZZ = onRightBottomBtnClick;
        this.LJIIIZ = onScroll;
        this.LJIIJ = scrollEnd;
        this.LJIIJJI = onSeekBarProgress;
        this.LJIIL = onSeekBarProgressStop;
        this.LJIILIIL = onCompareBtnTouching;
        this.LJIILJJIL = onCompareBtnTouchingEnd;
    }
}
