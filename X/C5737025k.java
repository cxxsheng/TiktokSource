package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.025k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5737025k {
    public static String LIZ;
    public static String LIZIZ;
    public static Long LIZJ;
    public static Long LIZLLL;
    public static Long LJ;
    public static List<String> LJFF;
    public static Long LJI;

    public static List<String> LIZ() {
        if (LIZIZ == null) {
            String stringValue = ABManager.getInstance().getStringValue(true, "power_session_report_scene", 31744, "");
            LIZIZ = stringValue;
            if (stringValue == null) {
                LIZIZ = "";
            } else {
                String[] strArrSplit = stringValue.split("#");
                if (strArrSplit != null && strArrSplit.length != 0) {
                    if (LJFF == null) {
                        LJFF = new ArrayList();
                    }
                    for (String str : strArrSplit) {
                        if (str != null && !str.isEmpty()) {
                            ((ArrayList) LJFF).add(str);
                        }
                    }
                }
            }
        }
        return LJFF;
    }

    public static void LIZIZ() throws NumberFormatException {
        if (LIZ == null) {
            String stringValue = ABManager.getInstance().getStringValue(true, "power_session_report_policy", 31744, "");
            LIZ = stringValue;
            if (stringValue != null && !stringValue.isEmpty()) {
                String[] strArrSplit = LIZ.split("#");
                if (strArrSplit != null && strArrSplit.length >= 3) {
                    try {
                        LIZJ = Long.valueOf(Long.parseLong(strArrSplit[0]));
                        LIZLLL = Long.valueOf(Long.parseLong(strArrSplit[1]));
                        LJ = Long.valueOf(Long.parseLong(strArrSplit[2]));
                        if (strArrSplit.length == 5) {
                            LJI = Long.valueOf(Long.parseLong(strArrSplit[3]));
                            Long.parseLong(strArrSplit[4]);
                            return;
                        }
                        return;
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.ab.pow8", "papol", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        return;
                    }
                }
                return;
            }
            LIZ = "";
        }
    }
}
