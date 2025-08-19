package X;

import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0jSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1285810jSK {
    public static volatile C1285810jSK LIZIZ;
    public final CopyOnWriteArraySet<InterfaceC1286470jTO> LIZ = new CopyOnWriteArraySet<>();

    public static C1285810jSK LIZ() {
        if (LIZIZ == null) {
            synchronized (C1285810jSK.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1285810jSK();
                }
            }
        }
        return LIZIZ;
    }
}
