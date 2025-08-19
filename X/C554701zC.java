package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C554701zC {
    public static final JsonObject LIZ(Gson gson, String content) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        JsonObject asJsonObject = GsonProtectorUtils.parse(new JsonParser(), content).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }
}
