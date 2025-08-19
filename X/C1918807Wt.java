package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1918807Wt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.e("panel_show", msg);
    }

    @JvmStatic
    public static final void LIZIZ(String tabKey, String str, String enterFromType) {
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(enterFromType, "enterFromType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_key", tabKey);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("tab_type", str);
        linkedHashMap.put("enter_from_type", enterFromType);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_tab_show", linkedHashMap, new C274780Aj3(), Room.class);
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("suggest_id", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("tab_key", str2);
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_status_panel_suggest_show", linkedHashMap, new C274780Aj3(), Room.class);
    }
}
