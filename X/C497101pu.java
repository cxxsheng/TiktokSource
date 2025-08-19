package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C497101pu {
    public static final Object LIZ(Object obj, List list, int i) throws JSONException, NumberFormatException {
        Object objCreateFailure;
        Object objCreateFailure2;
        boolean z;
        if (i != list.size()) {
            if (obj instanceof JSONObject) {
                String str = (String) list.get(i);
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.has(str)) {
                    Object obj2 = jSONObject.get(str);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    return LIZ(obj2, list, i + 1);
                }
            } else if (obj instanceof JSONArray) {
                String str2 = (String) list.get(i);
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                int i2 = Integer.parseInt(str2);
                if (i2 >= 0 && i2 < length) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Object obj3 = jSONArray.get(i2);
                    Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                    return LIZ(obj3, list, i + 1);
                }
            } else if (obj instanceof String) {
                try {
                    objCreateFailure = (JsonObject) GsonHelper.get().fromJson((String) obj, JsonObject.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.livehybrid.mid9.lit.im.abi.set.LiveGetClientSettingAbility", "getClientSettingImpl$traversalByJsonPath", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (objCreateFailure != null) {
                    return LIZ(new JSONObject((String) obj), list, i);
                }
                try {
                    objCreateFailure2 = (JsonArray) GsonHelper.get().fromJson((String) obj, JsonArray.class);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.livehybrid.mid9.lit.im.abi.set.LiveGetClientSettingAbility", "getClientSettingImpl$traversalByJsonPath", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                if (objCreateFailure2 != null) {
                    return LIZ(new JSONArray((String) obj), list, i);
                }
            }
            return null;
        }
        return obj;
    }
}
