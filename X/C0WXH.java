package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* renamed from: X.0WXH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WXH {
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
