package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.iesgurd.sync.SyncMsgModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* renamed from: X.0qaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559810qaG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SyncMsgModel syncMsgModel, boolean z) {
        Object obj;
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sync_task_id", syncMsgModel.getSyncTaskId());
            jSONObject.put("sync_task_type", syncMsgModel.getMsgType());
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("sync_stats_type", i);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.sy.SyncManager", "uploadEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (Result.m1873isSuccessimpl(obj)) {
            C1559850qaK.LIZJ("geckosdk_bytesync_stats", (JSONObject) obj);
        }
        if (Result.m1869exceptionOrNullimpl(obj) != null) {
            GeckoLogger.LIZ("upload sync event failed: " + syncMsgModel.getSyncTaskId() + ", " + syncMsgModel.getMsgType() + ", " + z);
        }
    }
}
