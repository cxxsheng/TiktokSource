package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459930Hu0 {
    @JvmStatic
    public static final boolean LIZ() {
        if (RomUtils.isMeizuRom()) {
            if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation != 2) {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null) {
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity) != 0) {
                        Activity currentActivity2 = appMonitor.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity2);
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity2) != 6) {
                            Activity currentActivity3 = appMonitor.getCurrentActivity();
                            Intrinsics.checkNotNull(currentActivity3);
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(currentActivity3) != 8) {
                                return false;
                            }
                        }
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }
}
