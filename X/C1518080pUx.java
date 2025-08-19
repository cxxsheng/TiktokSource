package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518080pUx {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ() {
        return ArraysKt___ArraysKt.toList(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    }

    public static boolean LJI() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        return false;
    }

    public static boolean LJIILLIIL() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return true;
        }
        return false;
    }

    public static String[] LIZIZ() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    }

    public static String[] LIZJ() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static String[] LIZLLL() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static String[] LJ() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static String[] LJFF() {
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null && Build.VERSION.SDK_INT >= 33 && application.getApplicationInfo().targetSdkVersion >= 33) {
            return new String[]{"android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static boolean LJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
            return LJIILIIL(context, LIZ());
        }
        return LJIIL(context, LIZ());
    }

    public static boolean LJIIJ(Context context) {
        LocationManager locationManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 28) {
            Object systemService = context.getSystemService("location");
            if (!(systemService instanceof LocationManager) || (locationManager = (LocationManager) systemService) == null) {
                return false;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_LocationManagerLancet_isLocationEnabled(locationManager);
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "location_mode") == 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.ut.xbr10", "isloc1serena2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJIIIIZZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdk version : ");
        int i = Build.VERSION.SDK_INT;
        sb.append(i);
        XBridge.LIZ(StringBuilderCache.release(sb));
        if (i >= 33 && context.getApplicationInfo().targetSdkVersion >= 33) {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1 || ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) {
                return true;
            }
            return false;
        }
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != -1) {
            return true;
        }
        return false;
    }

    public static boolean LJIIJJI(Context context, String str) {
        if (ContextCompat.checkSelfPermission(context, str) == 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIIL(Context context, List permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Activity activity = (Activity) context;
        Iterator it = permissions.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && !ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIILIIL(Context context, List permissions) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null) {
            return false;
        }
        Iterator it = permissions.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean LJIILJJIL(Context context, String accessLevel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessLevel, "accessLevel");
        int iHashCode = accessLevel.hashCode();
        if (iHashCode != -1406475221) {
            if (iHashCode != -1120887831) {
                if (iHashCode == -867683742 && accessLevel.equals("readOnly")) {
                    if (LJIILLIIL()) {
                        if (LJIIJJI(context, "android.permission.READ_MEDIA_IMAGES") && LJIIJJI(context, "android.permission.READ_MEDIA_VIDEO")) {
                            return true;
                        }
                        if (Build.VERSION.SDK_INT < 34 || !LJIIJJI(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                            return false;
                        }
                        return true;
                    }
                    if (LJI()) {
                        return LJIIJJI(context, "android.permission.READ_EXTERNAL_STORAGE");
                    }
                    return LJIIJJI(context, "android.permission.READ_EXTERNAL_STORAGE");
                }
            } else if (accessLevel.equals("readWrite")) {
                if (LJIILLIIL()) {
                    if (LJIIJJI(context, "android.permission.READ_MEDIA_IMAGES") && LJIIJJI(context, "android.permission.READ_MEDIA_VIDEO")) {
                        return true;
                    }
                    if (Build.VERSION.SDK_INT < 34 || !LJIIJJI(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                        return false;
                    }
                    return true;
                }
                if (LJI()) {
                    return LJIIJJI(context, "android.permission.READ_EXTERNAL_STORAGE");
                }
                if (!LJIIJJI(context, "android.permission.READ_EXTERNAL_STORAGE") || !LJIIJJI(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    return false;
                }
                return true;
            }
        } else if (accessLevel.equals("writeOnly")) {
            if (LJIILLIIL() || LJI()) {
                return true;
            }
            return LJIIJJI(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return false;
    }

    public static boolean LJIILL(Context context, String accessLevel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(accessLevel, "accessLevel");
        int iHashCode = accessLevel.hashCode();
        if (iHashCode != -1406475221) {
            if (iHashCode != -1120887831) {
                if (iHashCode == -867683742 && accessLevel.equals("readOnly")) {
                    if (LJIILLIIL()) {
                        if (LJIIL(context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}))) {
                            return true;
                        }
                        if (Build.VERSION.SDK_INT < 34 || !LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
                            return false;
                        }
                        return true;
                    }
                    if (LJI()) {
                        return LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE"));
                    }
                    return LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE"));
                }
            } else if (accessLevel.equals("readWrite")) {
                if (LJIILLIIL()) {
                    if (LJIIL(context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}))) {
                        return true;
                    }
                    if (Build.VERSION.SDK_INT < 34 || !LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_MEDIA_VISUAL_USER_SELECTED"))) {
                        return false;
                    }
                    return true;
                }
                if (LJI()) {
                    return LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE"));
                }
                return LJIIL(context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}));
            }
        } else if (accessLevel.equals("writeOnly")) {
            if (LJIILLIIL() || LJI()) {
                return false;
            }
            return LJIIL(context, CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE"));
        }
        return true;
    }
}
