package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* renamed from: X.08x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2325508x8 {
    public static Gson LIZ;

    public static Gson LIZIZ() {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return LIZ;
    }

    public static String LIZJ(Object obj) {
        return GsonProtectorUtils.toJson(LIZIZ(), obj);
    }

    public static <T> T LIZ(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZIZ(), str, (Class) cls);
    }
}
