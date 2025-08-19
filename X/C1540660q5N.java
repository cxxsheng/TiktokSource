package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540660q5N {
    static {
        new C1540660q5N();
    }

    @JvmStatic
    public static final String LIZ(Context context) {
        try {
            String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            Intrinsics.checkExpressionValueIsNotNull(str, "packInfo.versionName");
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gec5.ut.app93", "gve", "java/lang/Exception", ProfileManager.VERSION);
            GeckoLogger.LJII("getVersion:", e);
            return "null";
        }
    }
}
