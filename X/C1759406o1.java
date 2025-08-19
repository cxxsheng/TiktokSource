package X;

import com.bytedance.android.livesdk.chatroom.replay.element.manager.ReplayBackPressedManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1759406o1 {
    public static ReplayBackPressedManager LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Map<DataCenter, ReplayBackPressedManager> map = ReplayBackPressedManager.LIZJ;
        if (map.containsKey(dataCenter)) {
            Object obj = ((LinkedHashMap) map).get(dataCenter);
            Intrinsics.checkNotNull(obj);
            return (ReplayBackPressedManager) obj;
        }
        ReplayBackPressedManager replayBackPressedManager = new ReplayBackPressedManager(dataCenter);
        map.put(dataCenter, replayBackPressedManager);
        return replayBackPressedManager;
    }
}
