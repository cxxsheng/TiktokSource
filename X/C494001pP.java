package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C494001pP {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (str.length() == 0) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(str);
        }
        if (str2 != null && str2.length() != 0) {
            jSONObject2 = new JSONObject(str2);
        } else {
            jSONObject2 = new JSONObject();
        }
        LIZIZ(jSONObject2, jSONObject);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (!jSONObject2.has(next)) {
                    jSONObject2.put(next, obj);
                } else if (obj instanceof JSONObject) {
                    JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, next);
                    Intrinsics.checkNotNullExpressionValue(jSONObject3, "getJSONObject(...)");
                    LIZIZ((JSONObject) obj, jSONObject3);
                } else {
                    jSONObject2.put(next, obj);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.dep.rif.rif3", "mer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
