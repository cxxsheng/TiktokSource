package X;

import android.text.TextUtils;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.utility.SharedPrefHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274370AiO {
    public static boolean LIZ() {
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if ((filter instanceof C274770Aj2) && (str = ((C274770Aj2) filter).LIZJ) != null && TextUtils.equals(str, "true")) {
            Boolean value = C274380AiP.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return value.booleanValue();
        }
        return false;
    }

    public static void LIZJ(int i, InterfaceC274360AiN interfaceC274360AiN) {
        String str;
        if (C274380AiP.LIZ.getValue().booleanValue() && interfaceC274360AiN != null) {
            if (i == 0) {
                str = "live.pref.SHOW_CHAT_AUTO_JOIN_TIPS";
            } else if (i == 1) {
                str = "live.pref.SHOW_SCROLL_CHAT_AUTO_JOIN_TIPS";
            } else {
                str = null;
            }
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
            if (!sharedPrefHelperLIZIZ.LJ(str, true)) {
                interfaceC274360AiN.LIZ(i, false);
                return;
            }
            sharedPrefHelperLIZIZ.LJIIIZ(Boolean.FALSE, str);
            sharedPrefHelperLIZIZ.LIZ();
            interfaceC274360AiN.LIZ(i, true);
        }
    }

    public static void LIZIZ(Room room, int i) {
        Map<String, Long> map;
        HashMap map2 = new HashMap();
        C16027069e.LIZIZ(map2);
        if (room != null && (map = room.linkMap) != null) {
            if (map.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                map2.put("function_type", "ktv");
            } else {
                map2.put("function_type", "radio");
            }
        }
        if (i == 0) {
            map2.put("request_page", "click");
        } else {
            map2.put("request_page", "draw");
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_match_toast_show", map2, C274780Aj3.class, Room.class);
    }
}
