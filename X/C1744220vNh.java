package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744220vNh {
    public static final List<C1744240vNj> LIZ = new ArrayList();

    public static void LIZIZ(int i, String cid) {
        Object next;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1744240vNj c1744240vNj = (C1744240vNj) next;
                if (c1744240vNj.LIZIZ == i && Intrinsics.areEqual(c1744240vNj.LIZ, cid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1744240vNj c1744240vNj2 = (C1744240vNj) next;
        if (c1744240vNj2 != null) {
            c1744240vNj2.LIZLLL = true;
        }
    }

    public static void LIZ(int i, String cid) {
        Object next;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1744240vNj c1744240vNj = (C1744240vNj) next;
                if (c1744240vNj.LIZIZ == i && Intrinsics.areEqual(c1744240vNj.LIZ, cid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1744240vNj c1744240vNj2 = (C1744240vNj) next;
        if (c1744240vNj2 != null) {
            c1744240vNj2.LIZJ = true;
            ArrayList arrayList = (ArrayList) LIZ;
            arrayList.remove(c1744240vNj2);
            arrayList.add(c1744240vNj2);
        }
        ListIterator listIterator = ((ArrayList) LIZ).listIterator();
        while (listIterator.hasNext() && ((ArrayList) LIZ).size() >= 5) {
            if (((C1744240vNj) listIterator.next()).LIZJ) {
                listIterator.remove();
            }
        }
    }

    public static void LIZJ(int i, String cid) {
        Object next;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1744240vNj c1744240vNj = (C1744240vNj) next;
                if (c1744240vNj.LIZIZ == i && Intrinsics.areEqual(c1744240vNj.LIZ, cid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1744240vNj c1744240vNj2 = (C1744240vNj) next;
        if (c1744240vNj2 != null) {
            c1744240vNj2.LIZLLL = false;
            ArrayList arrayList = (ArrayList) LIZ;
            arrayList.remove(c1744240vNj2);
            arrayList.add(0, c1744240vNj2);
            return;
        }
        ((ArrayList) LIZ).add(0, new C1744240vNj(cid, i));
    }
}
