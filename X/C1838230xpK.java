package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* renamed from: X.0xpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838230xpK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        HashMap map = new HashMap();
        map.put("qos_type", "direct_method");
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_method", str2);
        C1726030uuM.LIZIZ.getClass();
        C1866710yZG.LJFF("im_group_qos_create_group_start", map);
    }

    public static void LIZIZ(String str, String str2, boolean z) {
        String str3;
        HashMap map = new HashMap();
        map.put("qos_type", "create_group_panel");
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("enter_method", str2);
        if (z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        map.put("is_new_panel", str3);
        C1726030uuM.LIZIZ.getClass();
        C1866710yZG.LJFF("im_group_qos_create_group_start", map);
    }
}
