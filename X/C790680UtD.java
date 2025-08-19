package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790680UtD {
    public static final Map<String, String[]> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("top_tab_switch_click", new String[]{"key_down", "click", "before_former_page_stop", "after_former_page_stop", "attach_business", "switched"});
        linkedHashMap.put("bottom_tab_switch_click", new String[]{"key_down", "click", "attach_business", "switched"});
        linkedHashMap.put("tab_switch_scroll", new String[]{"start", "start_loading_offset", "attach_business", "switched", "end"});
    }

    public static boolean LIZ(String seriesName, String state) {
        String str;
        Intrinsics.checkNotNullParameter(seriesName, "seriesName");
        Intrinsics.checkNotNullParameter(state, "state");
        String[] strArr = (String[]) ((LinkedHashMap) LIZ).get(seriesName);
        if (strArr != null) {
            str = strArr[0];
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, state);
    }
}
