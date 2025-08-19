package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xHJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817140xHJ {
    @JvmStatic
    public static Object LIZ(JsonElement element, Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(element, "element");
        return GsonProtectorUtils.fromJson(C1815290xEK.LIZ, element, type);
    }

    @JvmStatic
    public static Object LIZIZ(Class type, String string) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(string, "string");
        return GsonProtectorUtils.fromJson(C1815290xEK.LIZ, string, type);
    }
}
