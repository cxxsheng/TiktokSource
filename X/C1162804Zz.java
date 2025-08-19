package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1162804Zz {
    @JvmStatic
    public static final Map<String, String> LIZ(DataCenter dataCenter, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (map == null) {
            map = new HashMap<>();
        }
        if (!DataCenterExtensionsKt.isBroadcastVideo(dataCenter)) {
            return map;
        }
        map.put("live_type", "media");
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (roomContextLIZ == null) {
            return map;
        }
        if (roomContextLIZ.cm1().getValue().intValue() >= 5) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("live_status", str);
        return map;
    }
}
