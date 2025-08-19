package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0j5o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1271850j5o {
    public static String LIZJ() {
        return C1BXN.LIZIZ.LIZJ();
    }

    public static String LIZIZ(String str) {
        try {
            return LIZ(Integer.valueOf(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.TabName", "getPushTab", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public static String LIZ(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "HOME";
            case 1:
            case 5:
                return "FOLLOW";
            case 2:
                return "PUBLISH";
            case 3:
                return "NOTIFICATION";
            case 4:
                return "USER";
            case 6:
                return "NEARBY";
            case 7:
                return "FAMILIAR";
            case 8:
                return LIZJ();
            default:
                return "";
        }
    }
}
