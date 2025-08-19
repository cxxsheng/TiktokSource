package X;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.19kO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21668519kO extends AbstractC21675019lR {
    public static final C21672119ky LIZLLL = new C0H2N<InterfaceC21668419kN>() { // from class: X.19ky
        @Override // X.C0H2N
        public final InterfaceC21668419kN LIZ(Object[] objArr) {
            return new C21668519kO() { // from class: X.19lS
                @Override // X.AbstractC21675019lR
                public final void LJIJ(int i, int i2, List<String> list, Throwable th, String str, Object... objArr2) {
                    List<String> list2;
                    if (C21675219lT.LIZ.isEmpty() && ((ConcurrentHashMap) C21675219lT.LIZIZ).isEmpty()) {
                        return;
                    }
                    C21675419lV c21675419lV = new C21675419lV();
                    C21675619lX c21675619lX = c21675419lV.LIZ;
                    c21675619lX.LIZLLL = i;
                    c21675619lX.LIZJ = i2;
                    String name = ThreadMethodProxy.currentThread().getName();
                    C21675619lX c21675619lX2 = c21675419lV.LIZ;
                    c21675619lX2.LIZIZ = name;
                    c21675619lX2.LJII = th;
                    if (list != null && list.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.addAll(this.LIZIZ);
                        arrayList.addAll(list);
                        list2 = arrayList;
                    } else {
                        list2 = this.LIZIZ;
                    }
                    c21675419lV.LIZ.LJ = list2;
                    String strLJIIZILJ = AbstractC21675019lR.LJIIZILJ(str, objArr2);
                    C21675619lX c21675619lX3 = c21675419lV.LIZ;
                    c21675619lX3.LJFF = strLJIIZILJ;
                    C21675219lT.LIZ(c21675619lX3);
                    Iterator it = ((ConcurrentHashMap) C21675219lT.LIZIZ).values().iterator();
                    while (it.hasNext()) {
                        ((InterfaceC21675519lW) it.next()).LIZ(c21675619lX3);
                    }
                }
            };
        }
    };

    public static InterfaceC21668419kN LJIJJ() {
        return LIZLLL.LIZIZ(new Object[0]);
    }

    @Override // X.InterfaceC21668419kN
    public final void LIZ(String str, Object... objArr) {
        LJIILLIIL(null, str, null, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJ(String str, Object... objArr) {
        LJFF(0, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIILIIL(String str, Object... objArr) {
        LJIIJ(0, null, str, objArr);
    }

    public final void LJIJI(String str, Object... objArr) {
        LJII(5, null, str, objArr);
    }

    public final void LJIJJLI(String str, Object... objArr) {
        LJIJ(1, 0, null, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LIZIZ(int i, String str, Object... objArr) {
        LJFF(i, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LIZJ(List<String> list, String str, Object... objArr) {
        LJIIJ(0, list, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIIIZ(List<String> list, String str, Object... objArr) {
        LIZLLL(0, list, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIIJJI(List<String> list, String str, Object... objArr) {
        LJIILLIIL(list, str, null, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIIL(List<String> list, String str, Object... objArr) {
        LJFF(0, list, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIILJJIL(int i, String str, Object... objArr) {
        LJIIJ(i, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIILL(String str, Throwable th, Object... objArr) {
        LJIILLIIL(null, str, th, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LIZLLL(int i, List<String> list, String str, Object... objArr) {
        LJIJ(i, 2, list, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJFF(int i, List<String> list, String str, Object... objArr) {
        LJIJ(i, 1, list, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJI(int i, String str, Throwable th, Object... objArr) {
        LJIIIIZZ(i, null, str, th, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJII(int i, List<String> list, String str, Object... objArr) {
        LJIIIIZZ(i, list, str, null, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIIJ(int i, List<String> list, String str, Object... objArr) {
        LJIJ(i, 3, list, null, str, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIILLIIL(List<String> list, String str, Throwable th, Object... objArr) {
        LJIIIIZZ(0, list, str, th, objArr);
    }

    @Override // X.InterfaceC21668419kN
    public final void LJIIIIZZ(int i, List<String> list, String str, Throwable th, Object... objArr) {
        LJIJ(i, 4, list, th, str, objArr);
    }
}
