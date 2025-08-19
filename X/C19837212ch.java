package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19837212ch {
    public static int LIZ = -1;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;

    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static boolean LIZ() {
        ?? r5;
        int i = LIZ;
        boolean zBooleanValue = false;
        if (i != -1) {
            if (i == 1) {
                return true;
            }
            return false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.FtFeature");
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("isFeatureSupport", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{32})).booleanValue();
            r5 = zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.con17", "isvivcon19scr", "java/lang/Exception", ProfileManager.VERSION);
            r5 = zBooleanValue;
        }
        LIZ = r5;
        return r5;
    }
}
