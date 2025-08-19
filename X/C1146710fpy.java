package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146710fpy {
    public static final Gson LIZ = new Gson();

    public static String LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        String json = GsonProtectorUtils.toJson(LIZ, obj);
        Intrinsics.checkNotNullExpressionValue(json, "GSON.toJson(obj)");
        return json;
    }

    public static Object LIZ(String json, Class typeClass) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeClass, "typeClass");
        return GsonProtectorUtils.fromJson(LIZ, json, typeClass);
    }
}
