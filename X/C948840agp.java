package X;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948840agp<T> {
    public final Function1<? super Integer, Unit> LIZ;
    public final Function1<? super Integer, Unit> LIZIZ;
    public final Function1<? super ArrayList<Object[]>, Unit> LIZJ;
    public final Function1<? super ArrayList<Integer>, Unit> LIZLLL;
    public final Function1<? super Integer, Unit> LJ;
    public final Function1<? super Function0<Integer>, ? extends Function0<Double>> LJFF;
    public final Function1<? super Function0<Integer>, ? extends Function0<Double>> LJI;
    public final Function1<? super Function0<Integer>, ? extends Function0<Integer>> LJII;
    public final Function0<Integer> LJIIIIZZ;
    public final Function0<? extends ArrayList<Object[]>> LJIIIZ;

    public C948840agp(Function1<? super Integer, Unit> setScrollOffset, Function1<? super Integer, Unit> setRootSize, Function1<? super ArrayList<Object[]>, Unit> setItems, Function1<? super ArrayList<Integer>, Unit> setItemSizes, Function1<? super Integer, Unit> setOverscanCount, Function1<? super Function0<Integer>, ? extends Function0<Double>> getUpperThreshold, Function1<? super Function0<Integer>, ? extends Function0<Double>> getLowerThreshold, Function1<? super Function0<Integer>, ? extends Function0<Integer>> getItemOffset___, Function0<Integer> containerSize___, Function0<? extends ArrayList<Object[]>> filteredItems___) {
        Intrinsics.checkNotNullParameter(setScrollOffset, "setScrollOffset");
        Intrinsics.checkNotNullParameter(setRootSize, "setRootSize");
        Intrinsics.checkNotNullParameter(setItems, "setItems");
        Intrinsics.checkNotNullParameter(setItemSizes, "setItemSizes");
        Intrinsics.checkNotNullParameter(setOverscanCount, "setOverscanCount");
        Intrinsics.checkNotNullParameter(getUpperThreshold, "getUpperThreshold");
        Intrinsics.checkNotNullParameter(getLowerThreshold, "getLowerThreshold");
        Intrinsics.checkNotNullParameter(getItemOffset___, "getItemOffset___");
        Intrinsics.checkNotNullParameter(containerSize___, "containerSize___");
        Intrinsics.checkNotNullParameter(filteredItems___, "filteredItems___");
        this.LIZ = setScrollOffset;
        this.LIZIZ = setRootSize;
        this.LIZJ = setItems;
        this.LIZLLL = setItemSizes;
        this.LJ = setOverscanCount;
        this.LJFF = getUpperThreshold;
        this.LJI = getLowerThreshold;
        this.LJII = getItemOffset___;
        this.LJIIIIZZ = containerSize___;
        this.LJIIIZ = filteredItems___;
    }
}
