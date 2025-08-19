package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.motion.config.MotionGlobalAlgorithmSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HQS {
    public static final JsonObject LIZ(C1HQT optExistJson, String key) {
        JsonObject optKv;
        Intrinsics.checkNotNullParameter(optExistJson, "$this$optExistJson");
        Intrinsics.checkNotNullParameter(key, "key");
        JsonObject optKvJson = optExistJson.getOptKvJson();
        if (optKvJson != null && optKvJson.has(key)) {
            return optKvJson;
        }
        MotionGlobalAlgorithmSetting motionGlobalAlgorithmSettingLIZIZ = C1HQV.LIZIZ();
        if (motionGlobalAlgorithmSettingLIZIZ == null || (optKv = motionGlobalAlgorithmSettingLIZIZ.getOptKv()) == null || !optKv.has(key)) {
            return null;
        }
        return optKv;
    }

    public static final int LIZIZ(C1HQT optIntConfigValue, String key, int i) {
        JsonElement jsonElement;
        Intrinsics.checkNotNullParameter(optIntConfigValue, "$this$optIntConfigValue");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JsonObject jsonObjectLIZ = LIZ(optIntConfigValue, key);
            if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get(key)) != null) {
                i = jsonElement.getAsInt();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.motion.con1.ConfigExtentionsKt", "optIntConfigValue", "java/lang/Exception", ProfileManager.VERSION);
        }
        C2361801HQp.LIZIZ.getClass();
        C2361801HQp.LIZ("opt_kv:" + key + '=' + i, 1);
        return i;
    }
}
