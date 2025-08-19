package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03WL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WL {
    public static void LIZ(Aweme aweme, Map map) {
        String str;
        JumpTabInfoStruct jumpTabInfoStruct;
        String str2;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(map, "map");
        if (aweme == null) {
            return;
        }
        Object obj = map.get("video_guide_mall");
        JSONObject jSONObject = null;
        if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
            try {
                List<JumpTabInfoStruct> list = aweme.jumpTabInfoList;
                if (list != null && (jumpTabInfoStruct = (JumpTabInfoStruct) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (str2 = jumpTabInfoStruct.clientExtra) != null && (jSONObjectOptJSONObject = (jSONObject = new JSONObject(str2)).optJSONObject("extra_params")) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("video_cover_url");
                    JSONObject jSONObjectLJ = C1027390cjW.LJ(str);
                    if (jSONObjectLJ != null) {
                        jSONObjectLJ.putOpt("video_cover_url", strOptString);
                        map.put("video_guide_mall", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
                    }
                }
                Result.m1866constructorimpl(jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ent.h.MallRecommendInfoHelper$Companion", "insertCoverToVideoGuideMall", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
