package com.bytedance.android.ec.core.utils;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* loaded from: classes3.dex */
public final class ECLocationHelper {
    public static final ECLocationHelper INSTANCE = new ECLocationHelper();

    private final List<String> getPermissions() {
        return CollectionsKt__CollectionsKt.mutableListOf("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
    }

    private final boolean isLocationPermissionsGranted(Context context) {
        if (context != null) {
            return checkPermissions(context, getPermissions());
        }
        return false;
    }

    public final boolean isLocationEnabled(Context context) {
        if (isLocationServiceEnabled(context) && isLocationPermissionsGranted(context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isLocationServiceEnabled(Context context) {
        LocationManager locationManager;
        if (context == null) {
            return false;
        }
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
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecl31", "isloc1serena2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    private final boolean checkPermissions(Context context, List<String> list) {
        if (getDeniedPermissions(context, list) == null || !(!r0.isEmpty())) {
            return true;
        }
        return false;
    }

    private final List<String> getDeniedPermissions(Context context, List<String> list) {
        if (context == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (ContextCompat.checkSelfPermission(context, str) == -1) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
