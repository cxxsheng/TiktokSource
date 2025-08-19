package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0FaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C396680FaB {
    public static void LIZIZ(SharePackage sharePackage, int i) {
        String strLJIIJ = CommonExtKt.LJIIJ(sharePackage.getItemType());
        if (TextUtils.isEmpty(strLJIIJ)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("message_category", strLJIIJ);
        map.put("contact_number", String.valueOf(i));
        map.put("action_type", "share");
        C1866710yZG.LJFF("multi_send_message", map);
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5, Map map, boolean z) {
        String str6;
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            map2.putAll(map);
        }
        map2.put("enter_method", str4);
        if (TextUtils.isEmpty(str5)) {
            map2.put("enter_from", "chat_setting");
        } else {
            map2.put("enter_from", str5);
        }
        if (z) {
            str6 = ProfileManager.VERSION;
        } else {
            str6 = "0";
        }
        map2.put("is_host", str6);
        map2.put("add_cnt", str2);
        map2.put("conversation_id", str);
        map2.put("group_create_type", C1838840xqJ.LIZIZ.LIZJ().LIZJ(str));
        map2.put("group_type", str3);
        map2.put("previous_page", "chat");
        C1866710yZG.LJFF("group_add_complete_click", map2);
    }
}
