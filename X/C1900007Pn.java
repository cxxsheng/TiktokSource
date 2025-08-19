package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Pn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1900007Pn {
    public static int LIZ;
    public static String LIZIZ = "unknown";
    public static DataCenter LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZ(Map<String, String> map) {
        Object obj;
        Object obj2;
        String str;
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put("source", String.valueOf(LIZ));
        map.put("vs_scene_source", LIZIZ);
        DataCenter dataCenter = LIZJ;
        if (dataCenter == null || (obj = dataCenter.get("VSEventPage")) == null) {
            obj = "";
        }
        map.put("vs_event_page", obj);
        DataCenter dataCenter2 = LIZJ;
        if (dataCenter2 == null || (obj2 = dataCenter2.get("VSReplyClickPosition")) == null) {
            obj2 = "";
        }
        map.put("vs_reply_click_position", obj2);
        map.put("to_comment_id", "");
        if (TextUtils.isEmpty(null)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("vs_is_comment_reply", str);
    }

    public static void LIZIZ(DataCenter dataCenter, String tabName, String enterType) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("vs_tab_name", tabName);
        linkedHashMap.put("vs_enter_tab_type", enterType);
        LIZ(linkedHashMap);
        if (dataCenter != null) {
            C1721806hx.LIZ(dataCenter).LJ("input_comment_emoji_sub_panel_show", linkedHashMap, new Object[0]);
        }
    }
}
