package X;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02AQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AQ {
    public static final HashMap<String, C025X<?>> LIZ = new HashMap<>();

    @JvmStatic
    public static final C025X<?> LIZ(String str) {
        return LIZ.get(str);
    }

    @JvmStatic
    public static final <T> void LIZIZ(C025X<T> c025x) {
        HashMap<String, C025X<?>> map = LIZ;
        synchronized (map) {
            map.put(c025x.name(), c025x);
        }
    }
}
