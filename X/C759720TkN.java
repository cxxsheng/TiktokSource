package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TkN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759720TkN {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public final Function1<Integer, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C759720TkN(Function0<Unit> clickCover, Function0<Unit> clickChooseCover, Function1<? super Integer, Unit> resetEditorContainerHeight, Function1<? super Integer, Unit> setExpandButtonMarginLeft) {
        Intrinsics.checkNotNullParameter(clickCover, "clickCover");
        Intrinsics.checkNotNullParameter(clickChooseCover, "clickChooseCover");
        Intrinsics.checkNotNullParameter(resetEditorContainerHeight, "resetEditorContainerHeight");
        Intrinsics.checkNotNullParameter(setExpandButtonMarginLeft, "setExpandButtonMarginLeft");
        this.LIZ = clickCover;
        this.LIZIZ = clickChooseCover;
        this.LIZJ = resetEditorContainerHeight;
        this.LIZLLL = setExpandButtonMarginLeft;
    }
}
