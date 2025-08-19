package X;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ID2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ID2 implements InterfaceC467190IDq {
    public static volatile C0ID2 LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC467190IDq> LIZ = new CopyOnWriteArrayList<>();

    public static C0ID2 LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C0ID2.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0ID2();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC467190IDq
    public final void LIZ(String str) {
        Iterator<InterfaceC467190IDq> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str);
        }
    }
}
