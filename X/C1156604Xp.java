package X;

import O.O;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.04Xp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1156604Xp {
    public static final String LIZ;
    public static final List<String> LIZIZ;

    static {
        String value = new SSettingKey<String>() { // from class: X.04Xq
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value;
        LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"to_user_id", "from_user_id"});
    }

    public static void LIZ(String str, Map map, ILiveLogFilter iLiveLogFilter) {
        String str2;
        int i;
        if ((iLiveLogFilter instanceof C921690Zz2) && ((C921690Zz2) iLiveLogFilter).LJIIIZ && str != null && map != null) {
            try {
                for (String str3 : LIZIZ) {
                    new StringBuilder();
                    String str4 = LIZ;
                    if (map.containsKey(O.C(str4, str3))) {
                        new StringBuilder();
                        Object obj = map.get(O.C(str4, str3));
                        if ((obj instanceof String) && (str2 = (String) obj) != null && str2.length() != 71) {
                            int length = str2.length();
                            if (length < 50) {
                                i = 1;
                            } else if (length <= 70) {
                                i = 2;
                            } else {
                                i = 3;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("webcast_id_length", i);
                            LiveTracingMonitor.LJ("ttlive_privacy_room_uid_report", LiveTracingMonitor.EventModule.common, jSONObject, new JSONObject(), new JSONObject());
                            return;
                        }
                    }
                    if (new SSettingKey<Boolean>() { // from class: X.04Xo
                        {
                            Boolean bool = Boolean.FALSE;
                            Boolean bool2 = Boolean.TRUE;
                        }
                    }.getValue().booleanValue() && map.containsKey(str3)) {
                        new StringBuilder();
                        if (!map.containsKey(O.C(str4, str3))) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("event_type", str);
                            jSONObject2.put("event_param_name", str3);
                            LiveTracingMonitor.LJ("ttlive_privacy_room_uid_report", LiveTracingMonitor.EventModule.common, jSONObject2, new JSONObject(), new JSONObject());
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.apm.pri48", "or", "java/lang/Throwable", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(th, (String) null);
            }
        }
    }
}
