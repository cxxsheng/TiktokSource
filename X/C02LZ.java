package X;

import com.bytedance.ies.abmock.ConfigCenter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.bullet.experiments.HybridEnableFixAbParams;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Collection;
import kotlin.Unit;

/* renamed from: X.02LZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LZ {
    public static final C02LZ LIZ = new C02LZ();

    /* JADX WARN: Type inference failed for: r0v29, types: [T, kotlin.Unit] */
    public static Object LIZ(String str) {
        String json;
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, false);
        ((Boolean) HybridEnableFixAbParams.LIZ.getValue()).booleanValue();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            json = C1192580h1x.LIZIZ.toJson(valueByKey);
            callResult.value = Unit.INSTANCE;
        } else {
            json = "";
        }
        callScope.getCallResult();
        if (valueByKey == null) {
            return null;
        }
        if (valueByKey instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) valueByKey;
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            if (jsonPrimitive.isNumber()) {
                return Double.valueOf(jsonPrimitive.getAsDouble());
            }
            return jsonPrimitive.getAsString();
        }
        if (valueByKey instanceof JsonArray) {
            return C1192580h1x.LIZIZ.jsonArray(json);
        }
        if (valueByKey instanceof JsonObject) {
            return C1192580h1x.LIZIZ.jsonObject(json);
        }
        if (valueByKey.getClass().isPrimitive() || (valueByKey instanceof Integer) || (valueByKey instanceof Double) || (valueByKey instanceof Float) || (valueByKey instanceof Long) || (valueByKey instanceof String) || (valueByKey instanceof Boolean)) {
            return valueByKey;
        }
        if (!valueByKey.getClass().isArray() && !(valueByKey instanceof Collection) && !(valueByKey instanceof Object[])) {
            return C1192580h1x.LIZIZ.jsonObject(json);
        }
        return C1192580h1x.LIZIZ.jsonArray(json);
    }
}
