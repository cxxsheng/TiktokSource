package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871870Y2c {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(C871920Y2h e, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("author_id", e.LIZ);
        jSONObject.put("aweme_type", e.LIZIZ);
        jSONObject.put("enter_from", e.LIZJ);
        jSONObject.put("enter_method", "long_press");
        jSONObject.put("group_id", e.LJ);
        jSONObject.put("speed_method", "long_press");
        jSONObject.put("speed_position", "general_search_result_page");
        if (z) {
            str = "2.0";
        } else {
            str = "1.0";
        }
        jSONObject.put("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("change_speed_mode", jSONObject, "com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackEventHelper", "com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackEventHelper", "speedEvent", "(Lcom/ss/android/ugc/aweme/discover/helper/DoubleSpeedPlaybackEventHelper$EventParam;Z)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZIZ(C871920Y2h e, boolean z) {
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", e.LIZJ);
        jSONObject.put("impr_id", e.LJFF);
        String str = "0";
        jSONObject.put("is_aladdin", "0");
        jSONObject.put("log_pb", e.LJI);
        jSONObject.put("rank", e.LJII);
        jSONObject.put("search_id", e.LJIIIIZZ);
        jSONObject.put("search_keyword", e.LJIIIZ);
        jSONObject.put("search_result_id", e.LJIIJ);
        String str2 = e.LJIIJJI;
        if (str2 != null) {
            jSONObject.put("token_type", str2);
        }
        if (z) {
            str = ProfileManager.VERSION;
        }
        jSONObject.put("is_first_time_hint", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("speed_mode_hint_show", jSONObject, "com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackEventHelper", "com.ss.android.ugc.aweme.discover.helper.DoubleSpeedPlaybackEventHelper", "uiEvent", "(Lcom/ss/android/ugc/aweme/discover/helper/DoubleSpeedPlaybackEventHelper$EventParam;Z)V", ProfileManager.VERSION);
    }
}
