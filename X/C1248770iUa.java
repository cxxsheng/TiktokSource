package X;

import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.timon.douyin.IUITrackerUserService;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.bytedance.timonbase.report.TMDataCollector;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0iUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248770iUa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(UIActionData uIActionData) {
        UIActionData uIActionData2;
        if (UITrackerConfig.LJIIIZ) {
            uIActionData.getExtra_info().put("job_id", String.valueOf(((IUITrackerUserService) ServiceManager.get().getService(IUITrackerUserService.class)).getJobID()));
            int i = C1248760iUZ.LIZIZ;
            if (i > 0 && (uIActionData2 = C1248760iUZ.LIZ.get(i - 1)) != null && Intrinsics.areEqual(uIActionData.getAction_type(), "Page_Appear") && Intrinsics.areEqual(uIActionData.getExtra_info(), uIActionData2.getExtra_info())) {
                return;
            }
            String strLIZJ = GsonUtils.LIZJ(uIActionData);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ui_action_data", strLIZJ);
            jSONObject.put("event_type", "ui_action");
            if (UITrackerConfig.LJI > 0) {
                while (C1248760iUZ.LIZIZ >= UITrackerConfig.LJI) {
                    C1248760iUZ.LIZ.remove(C1248760iUZ.LIZIZ - 1);
                    C1248760iUZ.LIZIZ--;
                }
                C1248760iUZ.LIZ.add(uIActionData);
                C1248760iUZ.LIZIZ++;
            }
            TMDataCollector.INSTANCE.reportAppLog("timon_privacy_action_data_log", jSONObject, false, null);
        }
    }
}
