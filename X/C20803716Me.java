package X;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Me, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20803716Me {
    public static void LIZ(String action, C20538015Hz c20538015Hz) {
        String str;
        String str2;
        String str3;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(action, "action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20804016Mh c20804016MhLIZ = C273960Ahj.LIZ();
        String str4 = "";
        if (c20804016MhLIZ == null || (str = c20804016MhLIZ.b) == null) {
            str = "";
        }
        linkedHashMap.put("enter_from_merge", str);
        C20804016Mh c20804016MhLIZ2 = C273960Ahj.LIZ();
        if (c20804016MhLIZ2 == null || (str2 = c20804016MhLIZ2.c) == null) {
            str2 = "";
        }
        linkedHashMap.put("enter_method", str2);
        C20804016Mh c20804016MhLIZ3 = C273960Ahj.LIZ();
        if (c20804016MhLIZ3 == null || (str3 = c20804016MhLIZ3.d) == null) {
            str3 = "";
        }
        linkedHashMap.put("action_type", str3);
        if (c20538015Hz != null && (numValueOf = Integer.valueOf(c20538015Hz.LIZJ)) != null) {
            if (numValueOf.intValue() == 2) {
                str4 = "auto";
            } else if (numValueOf.intValue() == 3) {
                str4 = "stop";
            } else if (numValueOf.intValue() == 4) {
                str4 = "rest";
            } else if (numValueOf.intValue() == 5) {
                str4 = "sleep";
            }
        }
        linkedHashMap.put("notice_type", str4);
        linkedHashMap.put("action", action);
        C2359291HGy.LIZLLL().sendLog("livesdk_anti_addiction_notice_click", linkedHashMap, new Object[0]);
    }
}
