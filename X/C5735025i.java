package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.025i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5735025i {
    public static final JsonElement LIZ(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement instanceof JsonPrimitive) {
            if (((JsonPrimitive) jsonElement).isString()) {
                try {
                    JsonElement jsonElement2 = GsonProtectorUtils.parse(new JsonParser(), jsonElement.getAsString());
                    Intrinsics.checkExpressionValueIsNotNull(jsonElement2, "JsonParser().parse(value.asString)");
                    return jsonElement2;
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.eco.bc.tr.im.mon.PointCheckerKt", "pak", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
            }
        } else if (jsonElement == null) {
            JsonNull jsonNull = JsonNull.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(jsonNull, "JsonNull.INSTANCE");
            return jsonNull;
        }
        return jsonElement;
    }
}
