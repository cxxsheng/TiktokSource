package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ymy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888730Ymy {
    public static final Map<Integer, C0Z5W> LIZ = new HashMap();

    public static C0Z5W LIZ(int i, Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        HashMap map = (HashMap) LIZ;
        C0Z5W c0z5w = (C0Z5W) map.get(Integer.valueOf(i));
        if (c0z5w == null) {
            Object objNewInstance = clazz.newInstance();
            C0Z5W c0z5w2 = (C0Z5W) objNewInstance;
            map.put(Integer.valueOf(i), c0z5w2);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "apply(...)");
            return c0z5w2;
        }
        return c0z5w;
    }
}
