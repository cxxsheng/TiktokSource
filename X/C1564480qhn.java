package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* renamed from: X.0qhn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564480qhn {
    public static final JSONObject LIZ(String str, JSONObject jSONObject) {
        try {
            return JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.hy.set1.SettingsKt", "getJSONObjectSafely", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                return new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, str));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ly.hy.set1.SettingsKt", "getJSONObjectSafely", "java/lang/Throwable", ProfileManager.VERSION);
                InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                C595820NIj.LIZ(LogLevel.E, O.C("could not parse content to JSONObject at ", str, ", error message: ", th2.getMessage()), "HybridSettings");
                return null;
            }
        }
    }
}
