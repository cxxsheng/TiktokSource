package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0elV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105500elV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String topic, String target) throws JSONException {
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(target, "target");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", topic);
        jSONObject.put("results_type", "snackbar");
        jSONObject.put("incentive_type", "coin");
        jSONObject.put("target", target);
        jSONObject.put("task_name", "serial_follow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notify_guide_results_click", jSONObject, "com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskMobHelper", "com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskMobHelper", "mobClickPush", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
