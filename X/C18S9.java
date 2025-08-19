package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18S9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18S9 {
    public static Gson LIZ;
    public static C18S9 LIZIZ;

    public C18S9() {
        LIZ = new Gson();
    }

    public static Object LIZ(Class clz, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clz, "clz");
        Gson gson = LIZ;
        if (gson == null) {
            Intrinsics.throwUninitializedPropertyAccessException("gson");
            gson = null;
        }
        return GsonProtectorUtils.fromJson(gson, json, (Type) clz);
    }
}
