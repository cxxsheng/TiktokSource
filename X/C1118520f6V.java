package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118520f6V {
    public static void LIZ(Map map, String str, String str2, String str3, String str4, int i, String str5, String str6, String str7, Map extras, String str8, String str9, String str10, C1118540f6X c1118540f6X, int i2) {
        String strLIZ;
        String strLIZIZ;
        String string;
        String str11 = str8;
        String str12 = str10;
        String str13 = str9;
        String jSONString = "";
        if ((i2 & 512) != 0) {
            str11 = "";
        }
        if ((i2 & 1024) != 0) {
            str13 = "";
        }
        if ((i2 & 2048) != 0) {
            str12 = "";
        }
        if ((i2 & 4096) != 0) {
            c1118540f6X = null;
        }
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(extras, "extras");
        map.put("keyword", str);
        map.put("enter_from", "search_widget");
        map.put("launch_method", "search_widget");
        map.put("search_from", str3);
        map.put("enter_method", str3);
        map.put("widget_search_penetrate", str4);
        map.put("widget_type", extras.get("widget_type"));
        map.put("add_widget_type", extras.get("add_widget_type"));
        map.put("widget_tool_type", extras.get("widget_tool_type"));
        map.put("widget_click_type", str5);
        map.put("words_content", str2);
        map.put("words_position", str6);
        map.put("group_id", str11);
        map.put("widget_id", String.valueOf(i));
        Object obj = extras.get("add_widget_type");
        Object obj2 = extras.get("widget_type");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("key_word", str);
            linkedHashMap.put("layout_id", str7);
            linkedHashMap.put("widget_click_type", str5);
            linkedHashMap.put("group_id", str11);
            linkedHashMap.put("words_content", str);
            linkedHashMap.put("words_source", "widget_search_box");
            linkedHashMap.put("request_id", str13);
            linkedHashMap.put("words_position", str6);
            if (c1118540f6X != null) {
                strLIZ = c1118540f6X.LIZ();
            } else {
                strLIZ = null;
            }
            linkedHashMap.put("search_widget_bind_alasrc", strLIZ);
            if (c1118540f6X != null) {
                strLIZIZ = c1118540f6X.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            linkedHashMap.put("search_widget_bind_keyword", strLIZIZ);
            linkedHashMap.put("add_widget_type", obj);
            linkedHashMap.put("add_widget_from_token_type", str12);
            linkedHashMap.put("widget_type", obj2);
            linkedHashMap.put("widget_id", String.valueOf(i));
            if (c1118540f6X != null) {
                string = c1118540f6X.toString();
            } else {
                string = null;
            }
            linkedHashMap.put("search_widget_info", string);
            for (Map.Entry entry : extras.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            jSONString = FormatExtensionKtKt.toJSONString(linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.sea274", "gseawidext6ma", "java/lang/Exception", ProfileManager.VERSION);
            C1181130gjU.LIZIZ("SearchWidgetIntent", O.C("getSearchWidgetExtrasMap: widget extras error: ", e.getMessage()), e);
        }
        map.put("search_widget_extras", jSONString);
    }
}
