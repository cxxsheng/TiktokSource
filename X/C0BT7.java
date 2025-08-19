package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BT7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BT7 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Room room, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (room != null && room.linkMap != null) {
            if (room.linkMap.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                ((HashMap) logMap).put("function_type", "ktv");
                return;
            }
            if (room.linkMap.containsKey("8")) {
                ((HashMap) logMap).put("function_type", "radio");
                return;
            }
            if (room.linkMap.containsKey("12")) {
                ((HashMap) logMap).put("function_type", "party");
                return;
            }
            if (room.linkMap.containsKey("5")) {
                if (room.linkInitResult == null) {
                    ((HashMap) logMap).put("function_type", "live");
                    return;
                } else {
                    ((HashMap) logMap).put("function_type", "radio");
                    return;
                }
            }
            if (!room.linkMap.containsKey("0")) {
                return;
            }
            ((HashMap) logMap).put("function_type", "live");
        }
    }
}
