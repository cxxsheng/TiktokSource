package X;

import java.util.LinkedHashMap;

/* renamed from: X.0yLG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858030yLG {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static void LIZ(int i, int i2) {
        String str;
        if (C1858710yMM.LIZ(i)) {
            if (LIZ) {
                return;
            }
            LIZ = true;
            str = "audience";
        } else {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            str = "manager";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from_merge", "message_tab");
        linkedHashMap.put("enter_method", "message_live_im");
        linkedHashMap.put("entrance_from", "message_live_im_service");
        linkedHashMap.put("user_role", str);
        linkedHashMap.put("message_num", String.valueOf(i2));
        C1866710yZG.LJFF("livesdk_im_entrance_bubble_show", linkedHashMap);
    }
}
