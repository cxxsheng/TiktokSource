package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;

/* renamed from: X.0cDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007840cDz {
    public static Gson LIZ;

    public static Gson LIZIZ() {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return LIZ;
    }

    public static JsonElement LIZJ(Object obj) {
        return GsonProtectorUtils.toJsonTree(LIZIZ(), obj);
    }

    public static <T> T LIZ(String str, Class<T> cls) {
        return (T) GsonProtectorUtils.fromJson(LIZIZ(), str, (Class) cls);
    }
}
