package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ejn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377160Ejn {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(JsonElement json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String json2 = GsonProtectorUtils.toJson(OutAbilityKt.LIZ().getGson(), json);
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        return json2;
    }

    public static Object LIZ(String json, Class clazz) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return GsonProtectorUtils.fromJson(OutAbilityKt.LIZ().getGson(), json, clazz);
    }
}
