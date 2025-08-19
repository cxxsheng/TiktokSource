package X;

import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0My9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589900My9 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZIZ(LayoutHelper layoutHelper) {
        Intrinsics.checkNotNullParameter(layoutHelper, "<this>");
        layoutHelper.LJIILLIIL(layoutHelper.LJI() - 1);
        if (layoutHelper.LJI() > 0) {
            T t2 = layoutHelper.getRange().LIZIZ;
            Intrinsics.checkNotNullExpressionValue(t2, "getUpper(...)");
            int iIntValue = ((Number) t2).intValue();
            T t3 = layoutHelper.getRange().LIZ;
            Intrinsics.checkNotNullExpressionValue(t3, "getLower(...)");
            int iIntValue2 = ((Number) t3).intValue();
            if (iIntValue2 >= 0 && iIntValue2 < iIntValue) {
                T t4 = layoutHelper.getRange().LIZ;
                Intrinsics.checkNotNullExpressionValue(t4, "getLower(...)");
                layoutHelper.LJIIZILJ(((Number) t4).intValue(), ((Number) layoutHelper.getRange().LIZIZ).intValue() - 1);
                return;
            }
        }
        layoutHelper.LJIIZILJ(-1, -1);
    }

    public static final void LIZ(C619400OBb c619400OBb, int i) {
        Intrinsics.checkNotNullParameter(c619400OBb, "<this>");
        int i2 = i + 1;
        int[] iArr = c619400OBb.LJIJJLI.LIZ;
        if (iArr != null && i2 >= 0 && i2 < iArr.length) {
            Arrays.fill(iArr, i2, iArr.length, Integer.MIN_VALUE);
        }
    }

    public static final void LIZJ(VirtualLayoutManager virtualLayoutManager, List<? extends LayoutHelper> old, List<? extends LayoutHelper> list, Function1<? super List<? extends LayoutHelper>, Unit> function1) {
        int size;
        Intrinsics.checkNotNullParameter(virtualLayoutManager, "<this>");
        Intrinsics.checkNotNullParameter(old, "old");
        Intrinsics.checkNotNullParameter(list, "new");
        ArrayList arrayList = new ArrayList(virtualLayoutManager.getLayoutHelpers());
        if (!old.isEmpty()) {
            Integer numValueOf = Integer.valueOf(arrayList.indexOf(CollectionsKt___CollectionsKt.first((List) old)));
            if (numValueOf.intValue() < 0) {
                return;
            }
            Iterator<T> it = old.iterator();
            while (it.hasNext()) {
                arrayList.remove(it.next());
            }
            size = numValueOf.intValue();
        } else {
            size = arrayList.size();
        }
        arrayList.addAll(size, list);
        function1.invoke(arrayList);
        virtualLayoutManager.setLayoutHelpers(arrayList);
    }
}
