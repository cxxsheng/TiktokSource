package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONObject;

/* renamed from: X.14zD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20486414zD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ActionTaskModel actionTaskModel, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", str);
            LIZJ(actionTaskModel, "luckydog_countdown_complete_jump", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "luckyDogCountdownCompleteJumpEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("luckyDogCountdownPendantShowSuccessEvent", th.getLocalizedMessage()), th);
        }
    }

    public static void LIZIZ(ActionTaskModel actionTaskModel, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            LIZJ(actionTaskModel, "luckydog_countdown_pendant_show_failed", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "luckyDogCountdownPendantShowFailedEvent", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("luckyDogCountdownPendantShowFailedEvent", th.getLocalizedMessage()), th);
        }
    }

    public static void LIZJ(ActionTaskModel actionTaskModel, String str, JSONObject jSONObject) {
        String globalTaskId;
        String taskId;
        String activityId;
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.tasktimer.LuckyTimerTaskEvent", "re", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyTimerTaskEvent", ExtsKt.LIZ("reportEvent", th.getLocalizedMessage()), th);
                return;
            }
        }
        String str2 = "";
        if (actionTaskModel == null || (globalTaskId = actionTaskModel.getGlobalTaskId()) == null) {
            globalTaskId = "";
        }
        jSONObject.put("global_task_id", globalTaskId);
        if (actionTaskModel == null || (taskId = actionTaskModel.getTaskId()) == null) {
            taskId = "";
        }
        jSONObject.put("task_id", taskId);
        if (actionTaskModel != null && (activityId = actionTaskModel.getActivityId()) != null) {
            str2 = activityId;
        }
        jSONObject.put("activity_id", str2);
        LuckyDogAppLog.onAppLogEvent(str, jSONObject);
    }
}
