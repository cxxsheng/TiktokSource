package X;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131504Ny {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C04O1 c04o1) {
        String str;
        C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
        if (c04o2LIZLLL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Intrinsics.areEqual(c04o1.LIZ, Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_start_success", str);
            String str2 = c04o1.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            String str4 = c04o1.LIZJ;
            if (str4 != null) {
                str3 = str4;
            }
            linkedHashMap.put("enter_from_merge", str3);
            c04o2LIZLLL.logV3("livesdk_enter_room_monitor_framework_start", linkedHashMap);
        }
    }

    public static void LIZ(C04O0 c04o0) {
        boolean zAreEqual;
        Object obj;
        String str;
        String str2;
        C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
        if (c04o2LIZLLL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c04o0 != null) {
                zAreEqual = Intrinsics.areEqual(c04o0.LIZ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            String str3 = ProfileManager.VERSION;
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_on_create_success", obj);
            if (c04o0 == null || !Intrinsics.areEqual(c04o0.LIZIZ, Boolean.TRUE)) {
                str3 = "0";
            }
            linkedHashMap.put("is_exc_room_fragment_success", str3);
            String str4 = "";
            if (c04o0 == null || (str = c04o0.LIZJ) == null) {
                str = "";
            }
            linkedHashMap.put("enter_method", str);
            if (c04o0 != null && (str2 = c04o0.LIZLLL) != null) {
                str4 = str2;
            }
            linkedHashMap.put("enter_from_merge", str4);
            c04o2LIZLLL.logV3("livesdk_enter_room_monitor_framework_activity", linkedHashMap);
        }
    }

    public static void LIZLLL(C1131604Nz c1131604Nz) {
        boolean zAreEqual;
        Object obj;
        Object obj2;
        String str;
        String str2;
        String str3;
        C04O2 c04o2LIZLLL = C936980aNh.LIZLLL();
        if (c04o2LIZLLL != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (c1131604Nz != null) {
                zAreEqual = Intrinsics.areEqual(c1131604Nz.LIZ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            String str4 = ProfileManager.VERSION;
            if (!zAreEqual) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_new_instance_success", obj);
            if (c1131604Nz == null || !Intrinsics.areEqual(c1131604Nz.LIZIZ, Boolean.TRUE)) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_on_create_success", obj2);
            if (c1131604Nz == null || !Intrinsics.areEqual(c1131604Nz.LIZJ, Boolean.TRUE)) {
                str4 = "0";
            }
            linkedHashMap.put("first_start_room_success", str4);
            String str5 = "";
            if (c1131604Nz == null || (str = c1131604Nz.LIZLLL) == null) {
                str = "";
            }
            linkedHashMap.put("first_start_room_failure_rec", str);
            if (c1131604Nz == null || (str2 = c1131604Nz.LJ) == null) {
                str2 = "";
            }
            linkedHashMap.put("enter_method", str2);
            if (c1131604Nz != null && (str3 = c1131604Nz.LJFF) != null) {
                str5 = str3;
            }
            linkedHashMap.put("enter_from_merge", str5);
            c04o2LIZLLL.logV3("livesdk_enter_room_monitor_framework_session", linkedHashMap);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C1116604If r11) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1131504Ny.LIZJ(X.04If):void");
    }
}
