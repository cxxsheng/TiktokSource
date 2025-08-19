package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;

/* renamed from: X.07Yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1923507Yo {
    public static void LIZ(String str, String str2, boolean z, int i) {
        String str3;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("result", str3);
        if (str != null) {
            linkedHashMap.put("jump_url", str);
        }
        if (str2 != null) {
            linkedHashMap.put("fail_reason", str2);
        }
        C2359291HGy.LIZLLL().sendLog("groupbuy_icon_click_jump_result", linkedHashMap, new Object[0]);
    }
}
