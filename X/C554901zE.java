package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

/* renamed from: X.01zE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C554901zE {
    public static Gson LIZ;
    public static JsonParser LIZIZ;

    public static <T> JsonObject LIZ(T t2) {
        if (LIZIZ == null) {
            LIZIZ = new JsonParser();
        }
        JsonParser jsonParser = LIZIZ;
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return GsonProtectorUtils.parse(jsonParser, GsonProtectorUtils.toJson(LIZ, t2)).getAsJsonObject();
    }
}
