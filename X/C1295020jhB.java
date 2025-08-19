package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.ServerPortraitCollections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jhB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295020jhB {
    public static final void LIZIZ(Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        JsonObject portraitMap = ServerPortraitCollections.createIServerPortraitServicebyMonsterPlugin(false).getPortraitMap();
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SolariaParams portraitMap: ");
        sb.append(portraitMap);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (portraitMap != null) {
            LIZ(portraitMap, params, "publish_wifi_speed_avg", Float.valueOf(0.0f));
            LIZ(portraitMap, params, "publish_mobile_speed_avg", Float.valueOf(0.0f));
            LIZ(portraitMap, params, "publish_finish_cnt", Float.valueOf(0.0f));
            LIZ(portraitMap, params, "publish_success_rate", Float.valueOf(0.0f));
        }
    }

    public static final void LIZ(JsonObject jsonObject, Map<String, Object> map, String str, Object obj) {
        map.put(str, obj);
        if (jsonObject.has(str)) {
            try {
                map.put(str, Float.valueOf(jsonObject.get(str).getAsFloat()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cli2.com.sol6", "ajsamkflpar", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
