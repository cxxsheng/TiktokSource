package X;

import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1630906Ka {
    public static final HashMap<Integer, C1631206Kd> LIZ = new HashMap<>();
    public static final HashMap<C1631206Kd, Integer> LIZIZ = new HashMap<>();
    public static final Object LIZJ = new Object();

    @JvmStatic
    public static final C1631206Kd LIZ(Integer num) {
        C1631206Kd c1631206Kd;
        if (num == null) {
            return null;
        }
        HashMap<Integer, C1631206Kd> map = LIZ;
        if (!map.containsKey(num)) {
            synchronized (LIZJ) {
                c1631206Kd = new C1631206Kd();
                map.put(num, c1631206Kd);
                LIZIZ.put(c1631206Kd, num);
            }
            return c1631206Kd;
        }
        C1631206Kd c1631206Kd2 = map.get(num);
        Intrinsics.checkNotNull(c1631206Kd2);
        return c1631206Kd2;
    }
}
