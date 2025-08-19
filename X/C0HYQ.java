package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HYQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HYQ {
    public static volatile C0HYQ LIZIZ;
    public final Map<String, C0HW7> LIZ = new HashMap();

    public static C0HYQ LIZ() {
        if (LIZIZ == null) {
            synchronized (C0HYQ.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0HYQ();
                }
            }
        }
        return LIZIZ;
    }
}
