package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0q27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538640q27 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ() {
        if (C1539540q3Z.LJ().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Activity activity) {
        if (activity != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 0 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 8 || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) == 6)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(int i) {
        if (C1482800oa3.LIZIZ().LIZIZ.LIZJ) {
            if (C1539540q3Z.LJ().getConfiguration().orientation != 2) {
                return false;
            }
            return true;
        }
        if (i != 0 && i != 6 && i != 8) {
            return false;
        }
        return true;
    }
}
