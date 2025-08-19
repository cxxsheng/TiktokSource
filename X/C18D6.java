package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.18D6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18D6 {
    public static int LIZJ(int i, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sc.h.par6", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
            C937270aOA.LIZJ("ParsingUriParamHelper", th);
            return i;
        }
    }

    public static boolean LIZ(String str, Map map) {
        if (map != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return ((HashMap) map).containsKey(str);
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sc.h.par6", "isexi1par", "java/lang/Throwable", ProfileManager.VERSION);
                C937270aOA.LIZJ("ParsingUriParamHelper", th);
                return false;
            }
        }
        return false;
    }

    public static String LIZIZ(String str, Map map) {
        if (map != null && !TextUtils.isEmpty(str)) {
            try {
                return (String) ((HashMap) map).get(str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sc.h.par6", "safgqpar", "java/lang/Throwable", ProfileManager.VERSION);
                C937270aOA.LIZJ("ParsingUriParamHelper", th);
                return null;
            }
        }
        return null;
    }
}
