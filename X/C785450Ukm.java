package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ukm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785450Ukm {
    public static final Gson LIZ = new Gson();

    public static JSONObject LIZIZ(String str) {
        Object objCreateFailure;
        try {
            if (str == null) {
                str = "{}";
            }
            objCreateFailure = new JSONObject(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.biz.com.ut.JsonUtil", "safpa", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = new JSONObject();
        }
        return (JSONObject) objCreateFailure;
    }

    public static String LIZ(String targetJsonStr, String jsonStr) throws JSONException {
        Intrinsics.checkNotNullParameter(targetJsonStr, "targetJsonStr");
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        int i = 0;
        JSONObject[] jSONObjectArr = {LIZIZ(targetJsonStr), LIZIZ(jsonStr)};
        JSONObject jSONObject = new JSONObject();
        do {
            JSONObject jSONObject2 = jSONObjectArr[i];
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "obj.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            i++;
        } while (i < 2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "mergeJSONObjects(targetJson, json).toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
