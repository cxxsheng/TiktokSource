package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615460NyH {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            Integer numValueOf = Integer.valueOf(data.optInt("__jsb_invoke_back_mode", 0));
            if (numValueOf == null) {
                return false;
            }
            if (numValueOf.intValue() <= 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.br.bri4", "usepip1d", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                Integer numValueOf = Integer.valueOf(jSONObject.optInt("jsb_invoke_back_mode", 0));
                if (numValueOf != null && numValueOf.intValue() > 0 && jSONObject2 != null) {
                    jSONObject2.putOpt("__jsb_invoke_back_mode", 1);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.br.bri4", "afla", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }

    public static void LIZ(JsonObject jsonObject, JsonObject jsonObject2) {
        Number asNumber;
        Integer numValueOf;
        Unit unit = null;
        if (jsonObject != null) {
            try {
                JsonPrimitive asJsonPrimitive = jsonObject.getAsJsonPrimitive("jsb_invoke_back_mode");
                if (asJsonPrimitive != null && asJsonPrimitive.isNumber() && (asNumber = asJsonPrimitive.getAsNumber()) != null && (numValueOf = Integer.valueOf(asNumber.intValue())) != null && numValueOf.intValue() > 0 && jsonObject2 != null) {
                    jsonObject2.addProperty("__jsb_invoke_back_mode", asNumber);
                    unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.br.bri4", "afla", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(unit);
    }
}
