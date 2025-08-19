package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518730pW0 {
    public static final Map<String, InterfaceC1518640pVr> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("meizu", new C1518380pVR() { // from class: X.0pVB
        @Override // X.C1518380pVR, X.InterfaceC1518640pVr
        public final Intent LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", context.getPackageName());
            return intent;
        }

        @Override // X.C1518380pVR, X.InterfaceC1518640pVr
        public final Intent LIZJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("com.meizu.connectivitysettings.CONNECTIVITY_SETTINGS");
            intent.addFlags(268435456);
            intent.putExtra(":settings:show_fragment", "com.meizu.settings.location.MzLocationSettings");
            return intent;
        }

        @Override // X.C1518380pVR, X.InterfaceC1518640pVr
        public final Intent LIZIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ComponentName componentName = new ComponentName("com.android.settings", "com.android.settings.applications.InstalledAppDetails");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            return intent;
        }
    }));
    public static LinkedHashSet<String> LIZIZ;
    public static ArrayList<String> LIZJ;
    public static ArrayList<String> LIZLLL;
    public static ArrayList<String> LJ;
    public static ArrayList<String> LJFF;

    public static List LIZLLL() {
        if (Build.VERSION.SDK_INT >= 33) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"});
        }
        return CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
    }

    public static List LJFF() {
        if (Build.VERSION.SDK_INT >= 29) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_EXTERNAL_STORAGE");
    }

    public static List LIZJ() {
        int i = Build.VERSION.SDK_INT;
        boolean z = true;
        if (i >= 33) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"});
        }
        if (i < 29) {
            z = false;
        }
        if (z) {
            return CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"});
    }

    public static boolean LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return NotificationManagerCompat.from(context).areNotificationsEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.per.PermissionUtil", "hasNotificationPermission", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJII(int[] grantResults) {
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        for (int i : grantResults) {
            if (i < 0) {
                return false;
            }
        }
        return true;
    }

    public static Intent LIZIZ(Context context) {
        Intent intentLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String brand = Build.MANUFACTURER;
        Map<String, InterfaceC1518640pVr> map = LIZ;
        Intrinsics.checkNotNullExpressionValue(brand, "brand");
        String lowerCase = brand.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        InterfaceC1518640pVr interfaceC1518640pVr = map.get(lowerCase);
        if (interfaceC1518640pVr == null || (intentLIZIZ = interfaceC1518640pVr.LIZIZ(context)) == null) {
            return C1518380pVR.LIZLLL(context);
        }
        return intentLIZIZ;
    }

    public static boolean LJIIIIZZ(Context context) {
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
            CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.per.PermissionUtil", "isloc1serena2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LIZ(Context context, String permName) {
        Intrinsics.checkNotNullParameter(permName, "permName");
        if (context == null || ContextCompat.checkSelfPermission(context, permName) == -1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair LJ(android.content.Context r18, java.lang.String... r19) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1518730pW0.LJ(android.content.Context, java.lang.String[]):android.util.Pair");
    }
}
