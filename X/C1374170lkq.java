package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374170lkq {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<MotionEvent, Boolean> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function1<C1391640mD1, Unit> LJ;
    public final Function1<C1391680mD5, Unit> LJFF;
    public final Function1<C1391640mD1, Unit> LJI;
    public final Function3<C1391640mD1, Integer, IntensityChangeState, Unit> LJII;
    public final Function1<Boolean, Unit> LJIIIIZZ;
    public final Function1<Boolean, Unit> LJIIIZ;
    public final Function1<Integer, Unit> LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374170lkq) {
            return CheckNpe.checkEqual(((C1374170lkq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniBeautyPanelActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1374170lkq(Function0<Unit> onCancelClick, Function0<Unit> onSaveClick, Function1<? super MotionEvent, Boolean> onHandleGesture, Function1<? super Boolean, Unit> onCompareTouch, Function1<? super C1391640mD1, Unit> onItemShow, Function1<? super C1391680mD5, Unit> onCategorySelect, Function1<? super C1391640mD1, Unit> onItemSelect, Function3<? super C1391640mD1, ? super Integer, ? super IntensityChangeState, Unit> onIntensityChange, Function1<? super Boolean, Unit> onSeekBarShowOrHide, Function1<? super Boolean, Unit> onUserTouchProgress, Function1<? super Integer, Unit> onProgressChanged) {
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onSaveClick, "onSaveClick");
        Intrinsics.checkNotNullParameter(onHandleGesture, "onHandleGesture");
        Intrinsics.checkNotNullParameter(onCompareTouch, "onCompareTouch");
        Intrinsics.checkNotNullParameter(onItemShow, "onItemShow");
        Intrinsics.checkNotNullParameter(onCategorySelect, "onCategorySelect");
        Intrinsics.checkNotNullParameter(onItemSelect, "onItemSelect");
        Intrinsics.checkNotNullParameter(onIntensityChange, "onIntensityChange");
        Intrinsics.checkNotNullParameter(onSeekBarShowOrHide, "onSeekBarShowOrHide");
        Intrinsics.checkNotNullParameter(onUserTouchProgress, "onUserTouchProgress");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        this.LIZ = onCancelClick;
        this.LIZIZ = onSaveClick;
        this.LIZJ = onHandleGesture;
        this.LIZLLL = onCompareTouch;
        this.LJ = onItemShow;
        this.LJFF = onCategorySelect;
        this.LJI = onItemSelect;
        this.LJII = onIntensityChange;
        this.LJIIIIZZ = onSeekBarShowOrHide;
        this.LJIIIZ = onUserTouchProgress;
        this.LJIIJ = onProgressChanged;
    }
}
