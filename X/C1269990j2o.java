package X;

import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0j2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269990j2o {
    public static volatile C1269990j2o LIZ;

    public static C1269990j2o LIZIZ() {
        if (LIZ == null) {
            synchronized (C1269990j2o.class) {
                if (LIZ == null) {
                    LIZ = new C1269990j2o();
                }
            }
        }
        return LIZ;
    }

    public static void LIZ(InterfaceC1270050j2u interfaceC1270050j2u) {
        ((CopyOnWriteArrayList) C1270070j2w.LIZ.LJI).add(interfaceC1270050j2u);
    }
}
