package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0874, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0874 {
    public static final LinkedList<String> LIZ = new LinkedList<>();
    public static final HashMap<String, int[]> LIZIZ = new HashMap<>();
    public static final int LIZJ = 2;

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(String plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        LinkedList<String> linkedList = LIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = linkedList.iterator();
        int i = 0;
        while (it.hasNext()) {
            String next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i < LIZJ) {
                arrayList.add(next);
            }
            i = i2;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            HashMap<String, int[]> map = LIZIZ;
            Object obj = map.get(next2);
            Object obj2 = obj;
            if (obj == null) {
                int[] iArr = {0, 0};
                map.put(next2, iArr);
                obj2 = iArr;
            }
            int[] iArr2 = (int[]) obj2;
            if (Intrinsics.areEqual(plugin, next2)) {
                iArr2[0] = iArr2[0] + 1;
            } else {
                iArr2[1] = iArr2[1] + 1;
            }
        }
    }
}
