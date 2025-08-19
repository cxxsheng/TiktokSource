package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452680HiJ {
    public static Map<String, String> LIZ(Context context) {
        int dimensionPixelSize;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        String str;
        HashMap map = new HashMap();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        map.put("density", String.valueOf(displayMetrics.density));
        map.put("screen_dpi", String.valueOf(displayMetrics.densityDpi));
        map.put("window_w", String.valueOf(displayMetrics.widthPixels));
        map.put("window_h", String.valueOf(displayMetrics.heightPixels));
        map.put("scaled_density", String.valueOf(displayMetrics.scaledDensity));
        Rect rectLIZ = C446330HVk.LIZ(context);
        if (rectLIZ != null) {
            map.put("real_window_w", String.valueOf(rectLIZ.right - rectLIZ.left));
            map.put("real_window_h", String.valueOf(rectLIZ.bottom - rectLIZ.top));
        } else {
            map.put("real_window_w", String.valueOf(-1));
            map.put("real_window_h", String.valueOf(-1));
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        map.put("status_bar_height_px", String.valueOf(dimensionPixelSize));
        map.put("rom_version", C0HI4.LIZJ);
        try {
            map.put("sys_permission_enable", C0HI4.LIZLLL("persist.sys.permission.enable"));
            Resources resources = context.createPackageContext("com.android.settings", 2).getResources();
            map.put("font_scale", String.valueOf(resources.getConfiguration().fontScale));
            map.put("sys_font_size", String.valueOf(resources.getConfiguration().fontScale * displayMetrics.scaledDensity));
            Paint paint = new Paint();
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            try {
                paint.getTextBounds("抖", 0, 1, new Rect());
                map.put("font_height", String.valueOf((int) (fontMetrics.bottom - fontMetrics.top)));
                map.put("sys_font_size_by_new_obj", String.valueOf(new TextView(context).getTextSize()));
                map.put("action_bar_title_size", String.valueOf(LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_title_text_size", "dimen", "com.android.settings"), resources)));
                map.put("action_bar_height", String.valueOf(LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "miuix_appcompat_action_bar_default_height", "dimen", "com.android.settings"), resources)));
                try {
                    applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), "com.android.cts.verifier", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.mes.uti.ToolUtils", "getTargetApplicationInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
                }
                if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                    str = "true";
                } else {
                    str = "false";
                }
                map.put("is_install_cts", str);
            } catch (Throwable th2) {
                th = th2;
                CatcherTrace.reportThrowable(th, "c.b.pus.ut.UiAdaptationUtils", "buildUiAdaptationParams", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exception when build androidSettingsContext:");
                sb.append(th.getLocalizedMessage());
                C0HZA.LJ("UiAdaptationUtils", StringBuilderCache.release(sb));
                Resources resources2 = context.createPackageContext("android", 2).getResources();
                map.put("tool_bar_title_size", String.valueOf(LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "text_size_title_material_toolbar", "dimen", "android"), resources2)));
                return map;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            Resources resources22 = context.createPackageContext("android", 2).getResources();
            map.put("tool_bar_title_size", String.valueOf(LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources22, "text_size_title_material_toolbar", "dimen", "android"), resources22)));
            return map;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.pus.ut.UiAdaptationUtils", "buildUiAdaptationParams", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception when build androidContext:");
            sb2.append(th4.getLocalizedMessage());
            C0HZA.LJ("UiAdaptationUtils", StringBuilderCache.release(sb2));
            return map;
        }
    }

    public static float LIZIZ(int i, Resources resources) {
        try {
            return resources.getDimension(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.UiAdaptationUtils", "getDimen", "java/lang/Throwable", ProfileManager.VERSION);
            return -1.0f;
        }
    }
}
