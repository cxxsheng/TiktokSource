package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967480bAt {
    public final Integer LIZ;
    public final Boolean LIZIZ;
    public final Boolean LIZJ;
    public List<Integer> LIZLLL;
    public Function1<? super Integer, ? extends List<Integer>> LJ;

    public final void LIZ(int[] posArray) {
        Intrinsics.checkNotNullParameter(posArray, "posArray");
        this.LIZLLL = null;
        this.LJ = null;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i : posArray) {
            if (i > 0) {
                arrayList2.add(Integer.valueOf(i));
            }
        }
        arrayList.addAll(CollectionsKt___CollectionsKt.toList(arrayList2));
        this.LIZLLL = arrayList;
    }

    public /* synthetic */ C967480bAt(Integer num, Boolean bool, Boolean bool2, List list, int i) {
        this(num, bool, bool2, (List<Integer>) ((i & 8) != 0 ? null : list), (Function1<? super Integer, ? extends List<Integer>>) null);
    }

    public C967480bAt(Integer num, Boolean bool, Boolean bool2, List<Integer> list, Function1<? super Integer, ? extends List<Integer>> function1) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = list;
        this.LJ = function1;
    }
}
