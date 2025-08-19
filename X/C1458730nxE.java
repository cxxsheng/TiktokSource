package X;

import Y.AComparatorS72S0000000_19;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nxE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1458730nxE {
    public static C1458740nxF LIZIZ;
    public static boolean LIZJ;
    public static final C281770AuK LIZ = new SettingKey<C281770AuK>() { // from class: X.0AuL
        {
            new C281770AuK(false, new ArrayList(), new ArrayList());
            new C281770AuK(false, new ArrayList(), new ArrayList());
        }
    }.getValue();
    public static String LIZLLL = "";
    public static String LJ = "";
    public static int LJFF = -1;

    @JvmStatic
    public static final int LIZIZ() {
        if (!LIZJ) {
            LJI(0L);
        }
        C1458740nxF c1458740nxF = LIZIZ;
        if (c1458740nxF != null) {
            return c1458740nxF.LIZLLL();
        }
        return -1;
    }

    @JvmStatic
    public static final String LIZJ() {
        String strLJ;
        if (!LIZJ) {
            LJI(0L);
        }
        C1458740nxF c1458740nxF = LIZIZ;
        if (c1458740nxF == null || (strLJ = c1458740nxF.LJ()) == null) {
            return "";
        }
        return strLJ;
    }

    public static String LJ() {
        if (LJ.length() == 0) {
            LIZ();
            return LJ;
        }
        return LJ;
    }

    public static String LJFF() {
        if (LIZLLL.length() == 0) {
            LIZ();
            return LIZLLL;
        }
        return LIZLLL;
    }

    public static void LIZ() {
        if (!TextUtils.isEmpty(LIZLLL("ro.miui.ui.version.name"))) {
            LIZLLL = LIZLLL("ro.miui.ui.version.name");
            LJ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZLLL("ro.build.version.emui"))) {
            LIZLLL = LIZLLL("ro.build.version.emui");
            LJ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZLLL("ro.build.version.oplusrom"))) {
            LIZLLL = LIZLLL("ro.build.version.oplusrom");
            LJ = "OPLUS";
        } else if (!TextUtils.isEmpty(LIZLLL("ro.build.version.opporom"))) {
            LIZLLL = LIZLLL("ro.build.version.opporom");
            LJ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZLLL("ro.vivo.os.version"))) {
            LIZLLL = LIZLLL("ro.vivo.os.version");
            LJ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZLLL("ro.build.version.magic"))) {
            LIZLLL = LIZLLL("ro.build.version.magic");
            LJ = "HONOR";
        } else {
            Iterator<T> it = LIZ.LIZLLL().iterator();
            while (true) {
                if (it.hasNext()) {
                    C961100b0b c961100b0b = (C961100b0b) it.next();
                    if (c961100b0b.LIZJ().length() > 0 && c961100b0b.LIZIZ().length() > 0 && LIZLLL(c961100b0b.LIZJ()).length() > 0) {
                        LIZLLL = LIZLLL(c961100b0b.LIZJ());
                        LJ = c961100b0b.LIZIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkRomConfig success romKey is:");
                        sb.append(c961100b0b.LIZJ());
                        sb.append(" rom is ");
                        sb.append(c961100b0b.LIZIZ());
                        ALogger.i("GameWindowConfig", StringBuilderCache.release(sb));
                        LJFF = Build.VERSION.SDK_INT;
                        break;
                    }
                } else {
                    String DISPLAY = Build.DISPLAY;
                    Intrinsics.checkNotNullExpressionValue(DISPLAY, "DISPLAY");
                    LIZLLL = DISPLAY;
                    String upperCase = DISPLAY.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    if (StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "FLYME", false, 2, (Object) null)) {
                        LJ = "FLYME";
                    } else {
                        String BRAND = Build.BRAND;
                        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
                        String upperCase2 = BRAND.toUpperCase();
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) upperCase2, (CharSequence) "ONEPLUS", false, 2, (Object) null)) {
                            LIZLLL = DISPLAY;
                            LJ = "ONEPLUS";
                        } else {
                            LIZLLL = "unknown";
                            String MANUFACTURER = Build.MANUFACTURER;
                            Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                            String upperCase3 = MANUFACTURER.toUpperCase();
                            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                            LJ = upperCase3;
                        }
                    }
                }
            }
        }
        LJFF = Build.VERSION.SDK_INT;
    }

    public static String LIZLLL(String str) {
        String str2;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            str2 = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            e = e;
            str2 = "";
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key is:");
            sb.append(str);
            sb.append(" prop is: ");
            sb.append(str2);
            ALogger.d("GameWindowConfig", StringBuilderCache.release(sb));
            return str2;
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.blo.gam168", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GameWindowConfig", "read the content of build.prop exception.", e);
            return str2;
        }
    }

    @JvmStatic
    public static final void LJI(Long l) {
        boolean z;
        List<C1458740nxF> listLIZIZ = LIZ.LIZIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZIZ) {
            C1458740nxF c1458740nxF = (C1458740nxF) obj;
            if (LIZ.LIZ() && c1458740nxF.LIZJ() && Intrinsics.areEqual(c1458740nxF.LJI(), LJ()) && (c1458740nxF.LJII().length() == 0 || Intrinsics.areEqual(c1458740nxF.LJII(), LJFF()))) {
                if (c1458740nxF.LIZ() != -1) {
                    int iLIZ = c1458740nxF.LIZ();
                    int i = LJFF;
                    if (i == -1) {
                        LIZ();
                        i = LJFF;
                    }
                    if (iLIZ == i) {
                    }
                }
                arrayList.add(obj);
            }
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS72S0000000_19(81));
        if (!listSortedWith.isEmpty()) {
            LIZIZ = (C1458740nxF) listSortedWith.get(0);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("romConfig:");
        sb.append(LIZIZ);
        sb.append(" sysRomConfig ");
        sb.append(LIZ.LIZLLL());
        sb.append(", rom :");
        sb.append(LJ());
        sb.append(" getRomVersion:");
        sb.append(LJFF());
        sb.append(" getBuildVersion:");
        int i2 = LJFF;
        if (i2 == -1) {
            LIZ();
            i2 = LJFF;
        }
        sb.append(i2);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        ALogger.i("GameWindowConfig", strRelease);
        FloatWindowTrace.LJII(0, "game_float_window_window_capture_filter", strRelease);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("action_name", "filter_float_window");
        pairArr[1] = TuplesKt.to("rom", LJ());
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(l));
        pairArr[3] = TuplesKt.to("rom_version", LJFF());
        if (LIZIZ != null) {
            z = true;
        } else {
            z = false;
        }
        pairArr[4] = TuplesKt.to("has_rom_config", String.valueOf(z));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_screenshot_events", MapsKt__MapsKt.hashMapOf(pairArr), new Object[0]);
        LIZJ = true;
    }
}
