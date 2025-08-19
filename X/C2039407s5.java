package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2039407s5 {
    public static List<C2039307s4> LIZ = new ArrayList();

    public static void LIZ(String str) {
        if (str != null && str.length() != 0) {
            LIZ.add(new C2039307s4(str, System.currentTimeMillis()));
        }
    }

    public static int LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        List<C2039307s4> list = LIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Math.abs(((C2039307s4) obj).LIZIZ - System.currentTimeMillis()) / 3600000 <= 24.0f) {
                arrayList.add(obj);
            }
        }
        List<C2039307s4> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        LIZ = mutableList;
        if (!(mutableList instanceof Collection) || !mutableList.isEmpty()) {
            Iterator<T> it = mutableList.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(str, ((C2039307s4) it.next()).LIZ)) {
                    List<C2039307s4> list2 = LIZ;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        if (Intrinsics.areEqual(str, ((C2039307s4) obj2).LIZ)) {
                            arrayList2.add(obj2);
                        }
                    }
                    return arrayList2.size();
                }
            }
        }
        return 0;
    }
}
