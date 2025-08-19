package X;

import java.util.HashMap;

/* renamed from: X.08WA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08WA {
    public static final HashMap<Class, C08WB> LIZ = new HashMap<>();

    public static void LIZ(Class cls, C08WB c08wb) {
        HashMap<Class, C08WB> map = LIZ;
        synchronized (map) {
            map.put(cls, c08wb);
        }
    }
}
