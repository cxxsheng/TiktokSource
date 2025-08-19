package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376980lpN {
    public static long LIZ;
    public static boolean LIZIZ = true;
    public static String LIZJ;
    public static Integer LIZLLL;
    public static String LJ;

    public static void LIZIZ() {
        LIZIZ = true;
        LIZJ = null;
        LIZLLL = null;
        LJ = null;
    }

    public static void LIZ(boolean z, boolean z2, String enterFrom, String enterMethod, boolean z3, boolean z4, List selectedUids, int i, boolean z5, int i2, Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(selectedUids, "selectedUids");
        if (LIZ <= 0) {
            return;
        }
        HashMap map2 = new HashMap();
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("is_new_panel", obj);
        if (!z2 || z3) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map2.put("manually_exit", obj2);
        map2.put("enter_from", enterFrom);
        map2.put("enter_method", enterMethod);
        if (!z4) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map2.put("has_click_public_group", obj3);
        map2.put("duration", String.valueOf(System.currentTimeMillis() - LIZ));
        map2.put("has_created_group", String.valueOf(z3));
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        for (Object obj4 : selectedUids) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str2 = (String) obj4;
            if (i3 < selectedUids.size() - 1) {
                sb.append(str2);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            } else {
                sb.append(str2);
            }
            i3 = i4;
        }
        map2.put("select_user_ids", sb.toString());
        map2.put("select_count", String.valueOf(selectedUids.size()));
        map2.put("default_select_count", String.valueOf(i));
        map2.put("item_display_count", String.valueOf(i2));
        map2.put("has_cancelled_default_selection", String.valueOf(z5));
        if (!LIZIZ) {
            str = "0";
        }
        map2.put("is_success", str);
        String str3 = LIZJ;
        if (str3 != null) {
            map2.put("domain", str3);
        }
        Integer num = LIZLLL;
        if (num != null) {
            map2.put("status_code", String.valueOf(num.intValue()));
        }
        String str4 = LJ;
        if (str4 != null) {
            map2.put("status_message", str4);
        }
        if (map != null) {
            map2.putAll(map);
        }
        C1726030uuM.LIZIZ.getClass();
        C1866710yZG.LJFF("im_group_monitor_create_panel_dismiss", map2);
        LIZ = 0L;
        LIZIZ();
    }
}
