package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogMonitor;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.150A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C150A {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ILuckyDogCommonSettingsService.Channel channel, int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", channel);
        jSONObject.put("error_code", i);
        jSONObject.put("fail_reason", str);
        LuckyDogMonitor.onMonitorEvent("lucky_dog_common_settings_fail_reason", jSONObject);
    }

    public static void LIZIZ(ILuckyDogCommonSettingsService.Channel channel, boolean z, int i, int i2, int i3, int i4, String str) {
        int i5;
        try {
            JSONObject jSONObject = new JSONObject();
            int i6 = AnonymousClass1511.LIZ[channel.ordinal()];
            int i7 = 0;
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        return;
                    }
                    i5 = 0;
                } else {
                    i5 = 1;
                }
            } else {
                i5 = 0;
            }
            jSONObject.put("channel", i5);
            if (z) {
                i7 = 1;
            }
            jSONObject.put("success", i7);
            jSONObject.put(Scene.SCENE_SERVICE, i);
            jSONObject.put("new_version", i2);
            jSONObject.put("ttnet_code", i3);
            jSONObject.put("http_code", i4);
            jSONObject.put("error_msg", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_settings_update", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.set1.commonsettings.ut.CommonSettingsMonitorHelper", "monitorSettingsRequestResult", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("CommonSettingsMonitorHelper", O.C("monitorSettingsRequestResult ", th.getLocalizedMessage()), th);
        }
    }
}
