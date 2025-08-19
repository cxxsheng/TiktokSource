package X;

import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368100lb3 {
    public final Function1<AdjustmentData, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function4<AdjustmentData, Integer, Boolean, Boolean, Unit> LJIIIIZZ;
    public final Function1<AbstractC1368080lb1, Unit> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1368100lb3(Function1<? super AdjustmentData, Unit> onItemClicked, Function0<Unit> onFilterTabClicked, Function0<Unit> onCancelClicked, Function0<Unit> onSaveClicked, Function0<Unit> onOutsideClicked, Function0<Unit> onRetryClicked, Function0<Unit> onRightBottomBtnClicked, Function0<Unit> onStartTrackingTouch, Function4<? super AdjustmentData, ? super Integer, ? super Boolean, ? super Boolean, Unit> onProgressChanged, Function1<? super AbstractC1368080lb1, Unit> onComparePressed) {
        Intrinsics.checkNotNullParameter(onItemClicked, "onItemClicked");
        Intrinsics.checkNotNullParameter(onFilterTabClicked, "onFilterTabClicked");
        Intrinsics.checkNotNullParameter(onCancelClicked, "onCancelClicked");
        Intrinsics.checkNotNullParameter(onSaveClicked, "onSaveClicked");
        Intrinsics.checkNotNullParameter(onOutsideClicked, "onOutsideClicked");
        Intrinsics.checkNotNullParameter(onRetryClicked, "onRetryClicked");
        Intrinsics.checkNotNullParameter(onRightBottomBtnClicked, "onRightBottomBtnClicked");
        Intrinsics.checkNotNullParameter(onStartTrackingTouch, "onStartTrackingTouch");
        Intrinsics.checkNotNullParameter(onProgressChanged, "onProgressChanged");
        Intrinsics.checkNotNullParameter(onComparePressed, "onComparePressed");
        this.LIZ = onItemClicked;
        this.LIZIZ = onFilterTabClicked;
        this.LIZJ = onCancelClicked;
        this.LIZLLL = onSaveClicked;
        this.LJ = onOutsideClicked;
        this.LJFF = onRetryClicked;
        this.LJI = onRightBottomBtnClicked;
        this.LJII = onStartTrackingTouch;
        this.LJIIIIZZ = onProgressChanged;
        this.LJIIIZ = onComparePressed;
    }
}
