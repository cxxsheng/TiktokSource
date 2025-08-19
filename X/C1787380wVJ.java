package X;

import java.util.ArrayList;

/* renamed from: X.0wVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787380wVJ extends C783500Uhd {
    public static volatile boolean LIZJ;

    static {
        new ArrayList();
    }

    public static void LIZ() {
        if (LIZJ) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("c++_shared");
        arrayList.add("bytemonitor");
        arrayList.add("worker");
        arrayList.add("bytebench");
        InterfaceC783510Uhe interfaceC783510Uhe = C783500Uhd.LIZ;
        if (interfaceC783510Uhe != null) {
            if (!interfaceC783510Uhe.LIZ(arrayList)) {
                LIZJ = false;
                return;
            }
        } else if (!C783500Uhd.LIZIZ.LIZ(arrayList)) {
            LIZJ = false;
            return;
        }
        LIZJ = true;
    }
}
