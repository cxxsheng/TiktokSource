package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20489514zi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(PendantModel pendantModel) throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        if (pendantModel != null) {
            try {
                JSONObject jSONObjectPut = jSONObject.put("activity_name", pendantModel.getActivityId());
                if (pendantModel.getAckedTs() >= pendantModel.getTargetTs()) {
                    str = "done";
                } else {
                    str = "not_done";
                }
                jSONObjectPut.put("status", str).put("cross_domain_id", pendantModel.getCrossDomainId());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantEventHelper", "onTimePendantShow", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_time_pendant_show", jSONObject);
    }

    public static void LIZIZ(PendantModel pendantModel, String str) {
        JSONObject jSONObject = new JSONObject();
        if (pendantModel != null) {
            try {
                jSONObject.put("cross_token", pendantModel.getCrossToken()).put("status", str).put("cross_domain_id", pendantModel.getCrossDomainId());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantEventHelper", "onTimerPendantCompleteJump", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_time_pendant_complete_jump", jSONObject);
    }
}
