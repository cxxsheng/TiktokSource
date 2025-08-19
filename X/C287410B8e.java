package X;

import com.bytedance.android.live.base.model.push.LiveCommonPushMessage;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287410B8e {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LiveCommonPushMessage pushMessage, String actType) {
        Intrinsics.checkNotNullParameter(pushMessage, "pushMessage");
        Intrinsics.checkNotNullParameter(actType, "actType");
        HashMap map = new HashMap();
        String str = pushMessage.l;
        if (str == null) {
            str = "";
        }
        map.put("business_scene", str);
        map.put("action_type", actType);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_common_inner_push", map, C274780Aj3.class, Room.class);
    }
}
