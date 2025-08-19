package X;

import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0H7K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(String str) {
        try {
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.ut.nav5", "isappins3", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(AppContextManager.INSTANCE.getApplicationContext().getPackageManager(), str, 0) == null) {
            return false;
        }
        return true;
    }

    public static String LIZ(String str) {
        PackageManager packageManager = AppContextManager.INSTANCE.getApplicationContext().getPackageManager();
        try {
            return packageManager.getApplicationLabel(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, str, 128)).toString();
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.ut.nav5", "gapp2nabpacna", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return "";
        }
    }
}
