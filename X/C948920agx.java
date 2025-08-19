package X;

import Y.AComparatorS791S0100000_4;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948920agx {
    public static final <T> int LJ(ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        return arrayList.size();
    }

    public static final <T> ArrayList<T> LJIIJJI(T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return CollectionsKt__CollectionsKt.arrayListOf(Arrays.copyOf(elements, elements.length));
    }

    public static final <T> T LJIIIZ(ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (!arrayList.isEmpty()) {
            return arrayList.remove(arrayList.size() - 1);
        }
        return null;
    }

    public static final <T> int LIZ(ArrayList<T> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        try {
            Field declaredField = ArrayList.class.getDeclaredField("elementData");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(arrayList);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            return ((Object[]) obj).length;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.rts.fou.RTSArrayKt", "capacity", "java/lang/Exception", ProfileManager.VERSION);
            return arrayList.size();
        }
    }

    public static final void LJIIJ(Object obj, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        arrayList.add(obj);
    }

    public static final <T> ArrayList<T> LIZIZ(ArrayList<T> arrayList, ArrayList<T>... arrays) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(arrays, "arrays");
        ArrayList<T> arrayList2 = new ArrayList<>();
        arrayList2.addAll(arrayList);
        for (ArrayList<T> arrayList3 : arrays) {
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    public static boolean LJFF(ArrayList arrayList, Object obj) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        if (arrayList.size() <= 0) {
            return false;
        }
        return CollectionsKt___CollectionsKt.drop(arrayList, 0).contains(obj);
    }

    public static final String LJI(String separator, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, separator, null, null, 0, null, null, 62, null);
    }

    public static final void LJIILL(ArrayList arrayList, Function2 compareFn) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(compareFn, "compareFn");
        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS791S0100000_4(compareFn, 1));
    }

    public static final <T> ArrayList<T> LIZJ(ArrayList<T> arrayList, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            T next = it.next();
            if (predicate.invoke(next).booleanValue()) {
                arrayList2.add(next);
            }
        }
        return new ArrayList<>(arrayList2);
    }

    public static final <T> int LIZLLL(ArrayList<T> arrayList, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Iterator<T> it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!predicate.invoke(it.next()).booleanValue()) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static final <T, R> ArrayList<R> LJII(ArrayList<T> arrayList, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList<R> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(transform.invoke(arrayList.get(i)));
        }
        return arrayList2;
    }

    public static final <T, R> ArrayList<R> LJIIIIZZ(ArrayList<T> arrayList, Function3<? super T, ? super Integer, ? super ArrayList<T>, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ArrayList<R> arrayList2 = new ArrayList<>();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(transform.invoke(arrayList.get(i), Integer.valueOf(i), arrayList));
        }
        return arrayList2;
    }

    public static final <T> boolean LJIILJJIL(ArrayList<T> arrayList, Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            if (predicate.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <T> ArrayList<T> LJIIL(ArrayList<T> arrayList, int i, int i2) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        int size = arrayList.size();
        if (i < 0) {
            i += size;
        }
        if (i2 < 0) {
            i2 += size;
        }
        ArrayList<T> arrayList2 = new ArrayList<>();
        arrayList2.addAll(arrayList.subList(i, Math.min(i2, arrayList.size())));
        return arrayList2;
    }

    public static final void LJIILLIIL(ArrayList arrayList, int i, int i2, Object... items) {
        int iMin;
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(items, "items");
        if (i > arrayList.size()) {
            LJIIJJI(new Object[0]);
            return;
        }
        int size = arrayList.size();
        if (i < 0) {
            iMin = Math.max(size + i, 0);
        } else {
            iMin = Math.min(i, size);
        }
        int iMin2 = Math.min(Math.max(i2, 0), arrayList.size() - iMin);
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < iMin2; i3++) {
            arrayList2.add(arrayList.get(iMin));
            arrayList.remove(iMin);
        }
        for (int length = items.length - 1; -1 < length; length--) {
            arrayList.add(iMin, items[length]);
        }
    }
}
