package X;

import O.O;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;

/* renamed from: X.0LxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563950LxO {
    public static WeakReference<InterfaceC563990LxS> LIZ;

    public static void LIZ(String str, String[] strArr) {
        LinkedHashMap linkedHashMap;
        InterfaceC563990LxS interfaceC563990LxS;
        try {
            AccessibilityCommonToolExtKt.LJ("accessibilityLib report >>> key = ".concat(str));
            int iHashCode = str.hashCode();
            if (iHashCode != 1053335745) {
                if (iHashCode != 1925597436) {
                    if (iHashCode == 1935400686 && str.equals("accessibilityLib_config_success") && strArr != null && strArr.length != 0) {
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("config_type", strArr[0]);
                    }
                } else if (str.equals("accessibilityLib_configNum")) {
                    if (strArr == null && strArr.length >= 2) {
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("config_type", strArr[0]);
                        linkedHashMap.put("config_num", strArr[1]);
                    }
                }
                linkedHashMap = null;
            } else {
                if (str.equals("accessibilityLib_config_download_success")) {
                    if (strArr == null) {
                    }
                }
                linkedHashMap = null;
            }
            WeakReference<InterfaceC563990LxS> weakReference = LIZ;
            if (weakReference != null && (interfaceC563990LxS = weakReference.get()) != null) {
                interfaceC563990LxS.report(str, linkedHashMap);
            } else {
                AccessibilityCommonToolExtKt.LJ("report impl is null, don't report");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.rep1.acc21", "r", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ(O.C("Try exception occur ", e.getMessage()));
        }
    }
}
