package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180501AFh<V> {
    public final int LIZ;
    public int LIZIZ;
    public List<? extends V> LIZJ;
    public List<? extends V> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;

    public C2180501AFh() {
        throw null;
    }

    public final String toString() {
        String strValueOf;
        int iHashCode;
        StringBuilder sb = new StringBuilder("op: ");
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        strValueOf = String.valueOf(i);
                    } else {
                        strValueOf = "update";
                    }
                } else {
                    strValueOf = "refresh";
                }
            } else {
                strValueOf = "delete";
            }
        } else {
            strValueOf = "add";
        }
        sb.append(strValueOf);
        sb.append(", pos: ");
        sb.append(this.LIZIZ);
        sb.append(", toPos: ");
        sb.append(this.LJFF);
        sb.append(", items: ");
        List<? extends V> list = this.LIZJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            int iHashCode2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                iHashCode2 = next.hashCode();
            }
            arrayList.add(Integer.valueOf(iHashCode2));
        }
        sb.append(arrayList);
        sb.append(", olds: ");
        List<? extends V> list2 = this.LIZLLL;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (Object obj : list2) {
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            arrayList2.add(Integer.valueOf(iHashCode));
        }
        sb.append(arrayList2);
        sb.append(", count: ");
        sb.append(this.LJ);
        sb.append(", updateSame: ");
        sb.append(this.LJI);
        return sb.toString();
    }

    public C2180501AFh(int i, int i2, List items, List olds, int i3, int i4, boolean z, int i5) {
        items = (i5 & 4) != 0 ? C0CY0.LIZ : items;
        olds = (i5 & 8) != 0 ? C0CY0.LIZ : olds;
        i3 = (i5 & 16) != 0 ? 1 : i3;
        i4 = (i5 & 32) != 0 ? -1 : i4;
        z = (i5 & 128) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(olds, "olds");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = items;
        this.LIZLLL = olds;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = z;
    }
}
