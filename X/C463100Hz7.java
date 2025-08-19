package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463100Hz7 {
    public static final C463100Hz7 LIZ = new C463100Hz7();

    public final Map<String, String> LIZ() {
        HashMap map = new HashMap();
        C463110Hz8 c463110Hz8 = C463110Hz8.LIZ;
        if (C463110Hz8.LIZJ == null) {
            c463110Hz8.LJI();
            C463140HzB c463140HzB = C463110Hz8.LJ;
            if (c463140HzB != null) {
                C463110Hz8.LIZJ = c463140HzB;
            }
        }
        C463140HzB c463140HzB2 = C463110Hz8.LIZJ;
        if (c463140HzB2 != null) {
            map.put("device_id", c463140HzB2.LIZ);
            map.put("iid", c463140HzB2.LIZJ);
            map.put("cid", c463140HzB2.LIZIZ);
        }
        map.put("aid", String.valueOf(C463110Hz8.LIZ().LIZ));
        String str = C463110Hz8.LIZ().LJFF;
        Intrinsics.checkNotNullExpressionValue(str, "CommonAbility.getAppInfo().appName");
        map.put("app_name", str);
        map.put("version_code", String.valueOf(C463110Hz8.LIZ().LIZJ()));
        String strLIZLLL = C463110Hz8.LIZ().LIZLLL();
        Intrinsics.checkNotNullExpressionValue(strLIZLLL, "CommonAbility.getAppInfo().versionName");
        map.put("version_name", strLIZLLL);
        map.put("update_version_code", String.valueOf(C463110Hz8.LIZ().LIZIZ()));
        map.put("sdk_version_name", "0.3.4-alpha.39");
        map.put("sdk_version_code", "304");
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        map.put("device_type", MODEL);
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        map.put("device_brand", BRAND);
        int i = Build.VERSION.SDK_INT;
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        map.put("device_manufacturer", MANUFACTURER);
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getDefault().language");
        map.put("language", language);
        map.put("os_api", String.valueOf(i));
        try {
            String ov = Build.VERSION.RELEASE;
            if (ov != null && ov.length() > 10) {
                ov = ov.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(ov, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Intrinsics.checkNotNullExpressionValue(ov, "ov");
            map.put("os_version", ov);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.abi.RequestCommonParamAbility", "getHttpCommonParams", "java/lang/Throwable", ProfileManager.VERSION);
        }
        int dpi = UIUtils.getDpi(C463110Hz8.LIZIZ());
        if (dpi > 0) {
            map.put("dpi", String.valueOf(dpi));
        }
        String strLJIILL = ToolUtils.LJIILL();
        Intrinsics.checkNotNullExpressionValue(strLJIILL, "getRomInfo()");
        map.put("rom", strLJIILL);
        String str2 = "android";
        map.put("os", "android");
        String packageName = C463110Hz8.LIZIZ().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "CommonAbility.getContext().packageName");
        map.put("package", packageName);
        C0HBG.LIZ().getClass();
        map.put("is_foreground", String.valueOf(!C0HBG.LIZLLL()));
        map.put("client_time", String.valueOf(System.currentTimeMillis()));
        String str3 = C0HI4.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str3, "getParameter()");
        map.put("rom_version", str3);
        if (C0HI4.LJIIIIZZ()) {
            str2 = "harmony";
        }
        map.put("os_detail_type", str2);
        String harmonyOsVersion = C0HI4.LIZ();
        if (!TextUtils.isEmpty(harmonyOsVersion)) {
            Intrinsics.checkNotNullExpressionValue(harmonyOsVersion, "harmonyOsVersion");
            map.put("extra_rom_version", harmonyOsVersion);
        }
        return map;
    }
}
