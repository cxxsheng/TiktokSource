package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5Q {
    public static final Gson LIZ = new Gson();

    public static Object LIZ(String jsonStr, Class clazz) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return GsonProtectorUtils.fromJson(LIZ, jsonStr, clazz);
    }
}
