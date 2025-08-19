package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;

/* renamed from: X.0Atl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281420Atl {
    public static void LIZ(String str) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("history_comment_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_history_comment_click", map, new C274780Aj3(), IRoom.class);
    }
}
