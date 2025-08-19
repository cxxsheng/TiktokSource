package X;

import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;

/* renamed from: X.0aaD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944740aaD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, long j, String str) {
        if (ActivityMonitor.enableTEAReport()) {
            HashMap map = new HashMap();
            if (str == null) {
                str = "";
            }
            map.put("url", str);
            map.put("status_code", String.valueOf(i));
            map.put("tti", String.valueOf(j));
            MiddlewareLiveLogger.inst().sendLog("banner_icon_show", map, IRoom.class, C274780Aj3.class);
        }
    }
}
