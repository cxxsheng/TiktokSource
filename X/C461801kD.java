package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import org.json.JSONArray;

/* renamed from: X.01kD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C461801kD {
    public static final Boolean LIZ = new SSettingKey<Boolean>() { // from class: X.01kE
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final Map<Long, JSONArray> LIZIZ = new ConcurrentHashMap();

    @JvmStatic
    public static final JSONArray LIZ(long j) {
        if (LIZ.booleanValue()) {
            JSONArray jSONArray = (JSONArray) ((ConcurrentHashMap) LIZIZ).get(Long.valueOf(j));
            if (jSONArray == null) {
                return new JSONArray();
            }
            return jSONArray;
        }
        return new JSONArray();
    }

    @JvmStatic
    public static final void LIZIZ(Map<Long, C361801Lx> map) {
        if (LIZ.booleanValue() && map != null) {
            try {
                if (!map.isEmpty()) {
                    for (Map.Entry<Long, C361801Lx> entry : map.entrySet()) {
                        List<C01M0> listLIZ = entry.getValue().LIZ();
                        if (listLIZ != null && (!listLIZ.isEmpty())) {
                            ((ConcurrentHashMap) LIZIZ).put(entry.getKey(), new JSONArray(GsonHelper.get().toJson(listLIZ)));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.r.rer.liv666", "urotag1", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("RoomTagsManager", th);
            }
        }
    }
}
