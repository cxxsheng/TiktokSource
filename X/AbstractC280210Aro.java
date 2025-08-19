package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Aro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC280210Aro {
    public abstract void LIZ(long j);

    public abstract void LIZJ(int i, long j);

    public abstract void LIZLLL(Pair<String, String> pair, Room room, Bundle bundle, long j);

    public abstract void LJ(Bundle bundle, Room room, Pair pair);

    public abstract void LJFF(Bundle bundle, Room room, Pair pair);

    public abstract void LJI(Bundle bundle, Room room, Pair pair);

    public abstract void LJII(Bundle bundle, Room room, Pair pair);

    public static void LIZIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value != null) {
                jSONObject.put((String) entry.getKey(), value);
            }
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, jSONObject, "com.bytedance.android.livelite.event.AbstractLiveLiteEvent", "com.bytedance.android.livelite.event.AbstractLiveLiteEvent", "logEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
