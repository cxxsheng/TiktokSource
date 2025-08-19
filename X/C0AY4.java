package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.feed.LiveFeedAdParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AY4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY4 {
    public static final Map<String, Long> LIZ = new LinkedHashMap();

    public static void LIZIZ(Room room) {
        String creativeId;
        long jLongValue;
        if (room != null && (!TextUtils.isEmpty(room.adRawString))) {
            try {
                LiveFeedAdParams liveFeedAdParams = (LiveFeedAdParams) GsonProtectorUtils.fromJson(new Gson(), room.adRawString, LiveFeedAdParams.class);
                if (liveFeedAdParams != null && (creativeId = liveFeedAdParams.getCreativeId()) != null && creativeId.length() != 0) {
                    Map<String, Long> map = LIZ;
                    String creativeId2 = liveFeedAdParams.getCreativeId();
                    Intrinsics.checkNotNull(creativeId2);
                    Long l = (Long) ((LinkedHashMap) map).get(creativeId2);
                    if (l != null) {
                        jLongValue = l.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    String creativeId3 = liveFeedAdParams.getCreativeId();
                    Intrinsics.checkNotNull(creativeId3);
                    map.put(creativeId3, Long.valueOf(jLongValue + 0));
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pre2.LiveAdHelper", "recordAdLiveRoom", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                ALogger.e("LiveAdHelper", "recordAdLiveRoom error", e);
            }
        }
    }

    public static boolean LIZ(String str, HashMap map) {
        if (TextUtils.isEmpty(str)) {
            ALogger.i("LiveAdHelper", "configAdLiveSdkInfoExtra: liveSDKInfoExtra is empty");
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("is_other_channel", "");
            String strOptString2 = jSONObject.optString("log_extra", "");
            String strOptString3 = jSONObject.optString("value", "");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
                return true;
            }
            ALogger.i("LiveAdHelper", "configAdLiveSdkInfoExtra: check liveSDKInfoExtra");
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pre2.LiveAdHelper", "configAdLiveSdkInfoExtra", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveAdHelper", O.C("configAdLiveSdkInfoExtra - crash - ", e.getMessage()));
            return false;
        }
    }
}
