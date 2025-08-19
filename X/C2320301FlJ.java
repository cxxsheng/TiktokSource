package X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1FlJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320301FlJ {
    public static C2320301FlJ LIZIZ;
    public final List<InterfaceC2320351FlO> LIZ = new CopyOnWriteArrayList();

    public static C2320301FlJ LIZ() {
        if (LIZIZ == null) {
            synchronized (C2319461Fjx.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2320301FlJ();
                }
            }
        }
        return LIZIZ;
    }
}
