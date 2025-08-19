package X;

import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0W6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822170W6y {
    public static boolean LIZ;
    public static volatile Method LIZIZ;
    public static volatile boolean LIZJ;
    public static final Map<String, C822180W6z> LIZLLL = new HashMap();

    public static C0W6Z LIZ(String str, String str2) {
        C822180W6z c822180W6z;
        if (!LIZJ || (c822180W6z = (C822180W6z) ((HashMap) LIZLLL).get(str2)) == null) {
            return null;
        }
        return (C0W6Z) ((HashMap) c822180W6z.LIZ).get(str);
    }

    public static int LIZIZ(AssetManager assetManager, String str, String str2, String str3) {
        char cCharAt;
        if (!str.isEmpty() && str.length() <= 10 && (cCharAt = str.charAt(0)) >= '0' && cCharAt <= '9') {
            try {
                return Integer.parseInt(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.res13.fas10", "gide", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return LIZJ(assetManager, str, str2, str3);
    }

    public static int LIZJ(AssetManager assetManager, String str, String str2, String str3) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = LIZIZ;
        if (declaredMethod == null) {
            try {
                declaredMethod = AssetManager.class.getDeclaredMethod("getResourceIdentifier", String.class, String.class, String.class);
                declaredMethod.setAccessible(true);
                LIZIZ = declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.res13.fas10", "ref1ide", "java/lang/Exception", ProfileManager.VERSION);
                LIZ = false;
                return 0;
            }
        }
        return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, assetManager, new Object[]{str, str2, str3})).intValue();
    }
}
