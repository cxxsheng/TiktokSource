package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279310jHq {
    public static final Gson LIZ = new Gson();

    @JvmStatic
    public static final <T> String LIZ(T t2) {
        String json = GsonProtectorUtils.toJson(LIZ, t2);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }
}
