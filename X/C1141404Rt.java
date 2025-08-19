package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04Rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1141404Rt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, String> LIZ(String str) {
        String string;
        if (str == null) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                map.put(next, string);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.one.ut.fas3", "con1tma", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("FastStartLiveUtil", "convertToMap");
        }
        return map;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static LiveMode LIZIZ(String str) {
        LiveMode liveMode = LiveMode.VIDEO;
        if (str == null) {
            return liveMode;
        }
        switch (str.hashCode()) {
            case -1618089424:
                str.equals("video_live");
                return liveMode;
            case -1515096103:
                if (str.equals("voice_live")) {
                    return LiveMode.AUDIO;
                }
                return liveMode;
            case -411550205:
                if (str.equals("acquaintance")) {
                    return LiveMode.ACQUAINTANCE;
                }
                return liveMode;
            case 3165170:
                if (str.equals("game")) {
                    return LiveMode.SCREEN_RECORD;
                }
                return liveMode;
            case 439491086:
                if (str.equals("third_party")) {
                    return LiveMode.THIRD_PARTY;
                }
                return liveMode;
            default:
                return liveMode;
        }
    }
}
