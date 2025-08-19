package X;

import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.059F, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C059F {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(HashMap map) {
        HashMap map2 = new HashMap();
        map2.putAll(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_popup_click", map2, Room.class, C274780Aj3.class);
    }

    public static void LIZ(boolean z) {
        HashMap map = new HashMap();
        map.put("click_result", C279740Ar3.LIZIZ(z));
        C2359291HGy.LIZLLL().sendLog("livesdk_mini_window_popup_autoset_click", map, Room.class, C274780Aj3.class);
    }

    public static void LIZJ(String state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        map.put("click_result", state);
        iLiveLoggerLIZLLL.sendLog("livesdk_part_mini_window_set_click", map, new C274780Aj3(), Room.class);
    }
}
