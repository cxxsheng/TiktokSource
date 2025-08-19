package X;

import android.app.Activity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0WWY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WWY {
    public static final C0WWY LIZIZ = new C0WWY();
    public static final LinkedList<C0WWZ> LIZ = new LinkedList<>();

    public static LinkedList LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = new LinkedList(LIZ).iterator();
        while (it.hasNext()) {
            C0WWZ c0wwz = (C0WWZ) it.next();
            Activity activity = c0wwz.LIZ.get();
            InterfaceC1152050fya interfaceC1152050fya = c0wwz.LIZIZ.get();
            C0WWY c0wwy = LIZIZ;
            if (activity != null && interfaceC1152050fya != null && c0wwy != null) {
                if (activity == null) {
                    Intrinsics.throwNpe();
                }
                if (interfaceC1152050fya == null) {
                    Intrinsics.throwNpe();
                }
                arrayList.add(new C0WWW(activity, interfaceC1152050fya));
            }
        }
        return new LinkedList(arrayList);
    }

    public static void LIZJ(InterfaceC1152050fya interfaceC1152050fya) {
        LinkedList<C0WWZ> linkedList = LIZ;
        C0WWZ c0wwzLIZ = LIZ(interfaceC1152050fya);
        if (linkedList != null) {
            TypeIntrinsics.asMutableCollection(linkedList).remove(c0wwzLIZ);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
    }

    public static C0WWZ LIZ(InterfaceC1152050fya interfaceC1152050fya) {
        C0WWZ next;
        Iterator<C0WWZ> it = LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(interfaceC1152050fya, next.LIZIZ.get())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return next;
    }
}
