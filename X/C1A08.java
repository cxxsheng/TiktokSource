package X;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.AwemeLocationException;
import com.ss.android.ugc.aweme.location.ExceptionFrom;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1A08, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A08 {
    @JvmStatic
    public static String[] LIZ() {
        return new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    }

    @JvmStatic
    public static boolean LIZLLL(Context context) {
        if (context != null) {
            return AwemePermissionUtils.LIZ(context, LIZ());
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZIZ(Context context) {
        if (LJ(context, Boolean.FALSE) && LIZLLL(context)) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(Boolean bool, String str) throws AwemeLocationException {
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new AwemeLocationException(new LocationException("103", null, str, ExceptionFrom.AWEME_LOCATION));
    }

    @JvmStatic
    public static boolean LIZJ(Context context, boolean z) {
        if (!LJ(context, Boolean.FALSE) || context == null) {
            return false;
        }
        String[] strArrLIZ = LIZ();
        if (z) {
            for (String str : strArrLIZ) {
                if (ContextCompat.checkSelfPermission(context, str) != 0) {
                }
            }
            return false;
        }
        if (!AwemePermissionUtils.LIZ(context, strArrLIZ)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static boolean LJ(Context context, Boolean bool) {
        if (context == null) {
            return LJFF(bool, "检查定位服务状态失败: context is null");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Object systemService = context.getSystemService("location");
                if (systemService instanceof LocationManager) {
                    LocationManager locationManager = (LocationManager) systemService;
                    if (locationManager != null) {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled(locationManager);
                    }
                }
                return LJFF(bool, "检查定位服务状态失败: locManager is null");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.loc46", "isloc1serena2inn", "java/lang/Exception", ProfileManager.VERSION);
                return LJFF(bool, "检查定位服务状态失败: >= Build.VERSION_CODES.P");
            }
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") != 0) {
                return true;
            }
            return false;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.loc2.loc46", "isloc1serena2inn", "java/lang/Exception", ProfileManager.VERSION);
            return LJFF(bool, "检查定位服务状态失败: >= Build.VERSION_CODES.KITKAT");
        }
    }
}
