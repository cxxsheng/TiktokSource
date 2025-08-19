package X;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0IvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C486250IvM {
    public static C486250IvM LIZIZ;
    public final List<String> LIZ = new CopyOnWriteArrayList();

    public static C486250IvM LIZ() {
        if (LIZIZ == null) {
            synchronized (C486250IvM.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C486250IvM();
                }
            }
        }
        return LIZIZ;
    }
}
