package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* renamed from: X.0Axr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283960Axr {
    public static JSONObject LIZ(JSONObject seiJson) {
        Intrinsics.checkNotNullParameter(seiJson, "seiJson");
        try {
            if (seiJson.has("app_data")) {
                String string = JSONObjectProtectorUtils.getString(seiJson, "app_data");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new JSONObject(new Regex("\\\\").replace(string, ""));
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.ut.sei3", "getAppDataJsonFromSeiJson", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject LIZIZ(String str) {
        JSONObject jSONObjectLIZ;
        boolean z;
        boolean z2 = false;
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            try {
                if (str == null) {
                    jSONObjectLIZ = new JSONObject(str);
                } else {
                    jSONObjectLIZ = C283990Axu.LIZ(str);
                }
                if (jSONObjectLIZ.has("info") && jSONObjectLIZ.has("source") && Intrinsics.areEqual(jSONObjectLIZ.optString("source"), "zego")) {
                    JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObjectLIZ, "info");
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                    return jSONObject;
                }
                return jSONObjectLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.ut.sei3", "getSeiJsonFromString", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
