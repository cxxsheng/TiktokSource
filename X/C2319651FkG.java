package X;

import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.iac.iacGen.api.IaC;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319651FkG {
    public static volatile boolean LIZ;
    public static long LIZIZ;

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-1137602356);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static boolean LIZJ() {
        if (!FileCacheManagerServiceImpl.LJIIJ().isDeepCleanDowngrade() && !FileCacheManagerServiceImpl.LJIIJ().ultraLowAvailStorage()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final List<String> LIZIZ() {
        Long lValueOf;
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = C459580HtR.LIZ;
        List<Plugin> listLIZJ = Mira.LIZJ();
        HashMap map = new HashMap();
        Map<String, ?> all = C459580HtR.LIZ.getAll();
        if (listLIZJ != null) {
            for (Plugin plugin : listLIZJ) {
                if (all != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LOAD_TIMESTAMP_");
                    sb.append(plugin.a);
                    Object obj = all.get(StringBuilderCache.release(sb));
                    if (obj instanceof Long) {
                        map.put(plugin.a, obj);
                    }
                }
                map.put(plugin.a, -1L);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (((Number) entry.getValue()).longValue() > 0) {
                lValueOf = (Long) entry.getValue();
            } else {
                if (LIZIZ == 0) {
                    try {
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(appContextManager.getApplicationContext().getPackageManager(), appContextManager.getApplicationContext().getPackageName(), 0);
                        if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                            LIZIZ = LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.v2.uti.PluginUtils", "gfirins2timil1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                lValueOf = Long.valueOf(LIZIZ);
            }
            Intrinsics.checkNotNull(lValueOf);
            if (jCurrentTimeMillis - lValueOf.longValue() > 604800000) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                arrayList.add(key);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final List<String> LJI(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return C2213251Bd2.LIZJ(packageName);
    }

    @JvmStatic
    public static final boolean LJ(String pkgName) {
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        return !C2214051BeK.LIZ(IaC.INSTANCE).LIZ().contains(pkgName);
    }

    @JvmStatic
    public static final boolean LJFF(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!LJ(packageName)) {
            if (C2319841FkZ.LJ()) {
                List<String> listLJI = LJI(packageName);
                if (!(listLJI instanceof Collection) || !listLJI.isEmpty()) {
                    Iterator<T> it = listLJI.iterator();
                    while (it.hasNext()) {
                        if (!Mira.LIZIZ((String) it.next())) {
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

    @JvmStatic
    public static final boolean LIZLLL(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        if (!LJ(pluginPackageName)) {
            if (C2319841FkZ.LJ() || (C01RL.LIZ() && ABManager.getInstance().getBooleanValue(true, "plugin_is_install_framework_init_controller", 31744, true))) {
                List listLIZJ = C2213251Bd2.LIZJ(pluginPackageName);
                if (!(listLIZJ instanceof Collection) || !listLIZJ.isEmpty()) {
                    Iterator it = listLIZJ.iterator();
                    while (it.hasNext()) {
                        if (!C457880Hqh.LIZ((String) it.next())) {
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

    @JvmStatic
    public static final boolean LJII(String packageName) {
        C2320001Fkp c2320001Fkp;
        int i;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (LJ(packageName)) {
            return false;
        }
        if (C2319901Fkf.LIZLLL) {
            C2319901Fkf.LIZ.getClass();
            c2320001Fkp = (C2320001Fkp) ((HashMap) C2320021Fkr.LIZ().LIZJ).get(packageName);
        } else {
            c2320001Fkp = null;
        }
        if (c2320001Fkp == null) {
            return true;
        }
        C2319531Fk4.LIZ().getClass();
        C2319521Fk3 c2319521Fk3 = (C2319521Fk3) ((ConcurrentHashMap) C2319531Fk4.LIZLLL).get(packageName);
        if (c2319521Fk3 != null) {
            i = c2319521Fk3.LIZIZ;
        } else {
            i = -1;
        }
        if (i <= c2320001Fkp.LIZIZ && c2320001Fkp.LIZJ == 5) {
            return false;
        }
        return true;
    }
}
