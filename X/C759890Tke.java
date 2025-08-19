package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759890Tke {
    public final Function1<Integer, Unit> LIZ;
    public final Function3<Boolean, Integer, Integer, Unit> LIZIZ;
    public final Function1<Integer, Unit> LIZJ;
    public final Function1<Integer, Unit> LIZLLL;
    public final Function1<Integer, Boolean> LJ;
    public final Function2<Integer, Boolean, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function2<Integer, Integer, Unit> LJIIIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C759890Tke(Function1<? super Integer, Unit> onDragStart, Function3<? super Boolean, ? super Integer, ? super Integer, Unit> swapMediaPosition, Function1<? super Integer, Unit> updateCoverIndex, Function1<? super Integer, Unit> deleteMediaAt, Function1<? super Integer, Boolean> interceptDelete, Function2<? super Integer, ? super Boolean, Unit> clickMediaAt, Function0<Unit> addMediasClick, Function0<Unit> clickChooseCover, Function0<Boolean> isSkipEditToPublish, Function2<? super Integer, ? super Integer, Unit> onMediaSlide) {
        Intrinsics.checkNotNullParameter(onDragStart, "onDragStart");
        Intrinsics.checkNotNullParameter(swapMediaPosition, "swapMediaPosition");
        Intrinsics.checkNotNullParameter(updateCoverIndex, "updateCoverIndex");
        Intrinsics.checkNotNullParameter(deleteMediaAt, "deleteMediaAt");
        Intrinsics.checkNotNullParameter(interceptDelete, "interceptDelete");
        Intrinsics.checkNotNullParameter(clickMediaAt, "clickMediaAt");
        Intrinsics.checkNotNullParameter(addMediasClick, "addMediasClick");
        Intrinsics.checkNotNullParameter(clickChooseCover, "clickChooseCover");
        Intrinsics.checkNotNullParameter(isSkipEditToPublish, "isSkipEditToPublish");
        Intrinsics.checkNotNullParameter(onMediaSlide, "onMediaSlide");
        this.LIZ = onDragStart;
        this.LIZIZ = swapMediaPosition;
        this.LIZJ = updateCoverIndex;
        this.LIZLLL = deleteMediaAt;
        this.LJ = interceptDelete;
        this.LJFF = clickMediaAt;
        this.LJI = addMediasClick;
        this.LJII = clickChooseCover;
        this.LJIIIIZZ = isSkipEditToPublish;
        this.LJIIIZ = onMediaSlide;
    }
}
