package X;

import com.relax.relaxframework.ScrollOrientation;
import com.relax.relaxframework.ScrollViewEventScroll;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948820agn<T> {
    public final ArrayList<InterfaceC949680aiB> LIZ;
    public final ScrollOrientation LIZIZ;
    public final Function0<? extends ArrayList<T>> LIZJ;
    public final Function2<? super Function0<? extends T>, ? super Function0<Integer>, ? extends InterfaceC500170Jci> LIZLLL;
    public final Function0<Integer> LJ;
    public final Function0<Integer> LJFF;
    public final Function0<Integer> LJI;
    public final Function1<? super ScrollViewEventScroll, Unit> LJII;
    public final Function1<? super ScrollViewEventScroll, Unit> LJIIIIZZ;
    public final Function1<? super ScrollViewEventScroll, Unit> LJIIIZ;
    public final String LJIIJ;
    public final Function2<? super T, ? super Integer, C948300afx> LJIIJJI;

    public C948820agn(ArrayList arrayList, ScrollOrientation scrollOrientation, Function0 data, Function2 renderItem, Function0 overscanCount, Function0 function0, Function1 function1, Function2 getItemProps, int i) {
        arrayList = (i & 1) != 0 ? null : arrayList;
        scrollOrientation = (i & 2) != 0 ? null : scrollOrientation;
        function0 = (i & 64) != 0 ? null : function0;
        function1 = (i & 512) != 0 ? null : function1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        Intrinsics.checkNotNullParameter(overscanCount, "overscanCount");
        Intrinsics.checkNotNullParameter(getItemProps, "getItemProps");
        this.LIZ = arrayList;
        this.LIZIZ = scrollOrientation;
        this.LIZJ = data;
        this.LIZLLL = renderItem;
        this.LJ = overscanCount;
        this.LJFF = null;
        this.LJI = function0;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = function1;
        this.LJIIJ = null;
        this.LJIIJJI = getItemProps;
    }
}
