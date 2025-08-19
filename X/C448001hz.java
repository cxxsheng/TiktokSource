package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.01hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C448001hz {
    public static float LIZ = -1.0f;
    public static long LIZIZ = -1;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;
    public static long LJ = -1;
    public static String LJFF;

    public static void LIZ() {
        String[] strArrSplit;
        String stringValue = ABManager.getInstance().getStringValue(true, "thermal_surge_enable_v2", 31744, "2.0#120#2#0#300");
        LJFF = stringValue;
        if (stringValue != null && (strArrSplit = stringValue.trim().split("#")) != null && strArrSplit.length == 5) {
            try {
                LIZ = Float.parseFloat(strArrSplit[0]);
                LIZIZ = Long.parseLong(strArrSplit[1]);
                LIZJ = Integer.parseInt(strArrSplit[2]);
                LIZLLL = Integer.parseInt(strArrSplit[3]);
                LJ = Long.parseLong(strArrSplit[4]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.ab.the10", "pacon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
