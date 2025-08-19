package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0Hqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class BinderC458060Hqz extends AbstractBinderC458050Hqy {
    @Override // X.InterfaceC457890Hqi
    public final List<Plugin> LJJJJJ() {
        List<Plugin> listLJII = C458010Hqu.LIZIZ().LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getPluginList, ");
        sb.append(listLJII);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return listLJII;
    }

    @Override // X.InterfaceC457890Hqi
    public final List<String> getInstalledPackageNames() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) C458010Hqu.LIZIZ().LJII()).iterator();
        while (it.hasNext()) {
            Plugin plugin = (Plugin) it.next();
            if (plugin != null && plugin.n >= 4) {
                arrayList.add(plugin.a);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getInstalledPackageNames, ");
        sb.append(arrayList);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return arrayList;
    }

    @Override // X.InterfaceC457890Hqi
    public final String LJJJJJL(String str) {
        String packageName = Mira.LIZ.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder generateContextPackageName, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(packageName);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return packageName;
    }

    @Override // X.InterfaceC457890Hqi
    public final boolean LJJJLZIJ(String str) {
        boolean zLJFF = C458010Hqu.LIZIZ().LJFF(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder isPluginPackage, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(zLJFF);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return zLJFF;
    }

    @Override // X.InterfaceC457890Hqi
    public final int LJJLIIIJLLLLLLLZ(String str) {
        int i;
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ != null && pluginLIZJ.n >= 4) {
            i = pluginLIZJ.c;
        } else {
            i = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getInstalledPluginVersion, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(i);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return i;
    }

    @Override // X.InterfaceC457890Hqi
    public final Plugin LLIIL(String str) {
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getPlugin, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(pluginLIZJ);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return pluginLIZJ;
    }

    @Override // X.InterfaceC457890Hqi
    public final boolean LLILLJJLI(String str) {
        boolean z;
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ != null) {
            z = pluginLIZJ.e;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder shareResources, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(z);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC457890Hqi
    public final int getPluginStatus(String str) {
        int i;
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        if (pluginLIZJ != null) {
            i = pluginLIZJ.n;
        } else {
            i = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getPluginStatus, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(i);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return i;
    }

    @Override // X.InterfaceC457890Hqi
    public final boolean checkPluginInstalled(String str) {
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
        boolean z = false;
        if (pluginLIZJ != null) {
            if (pluginLIZJ.n >= 4) {
                if (!new File(C458640Hrv.LJIIL(pluginLIZJ.c, pluginLIZJ.a)).exists()) {
                    LLILZIL(0, pluginLIZJ.a);
                }
            }
            if (pluginLIZJ.LJIILL()) {
                z = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder checkPluginInstalled, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(z);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return z;
    }

    @Override // X.InterfaceC457890Hqi
    public final boolean LLIIJLIL(Plugin plugin) {
        PackageParser.Package packageLIZ;
        PackageParser.Package packageLJIIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder resolve, ");
        sb.append(plugin.a);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        C458110Hr4 c458110Hr4 = C458110Hr4.LJII;
        c458110Hr4.getClass();
        try {
            long jNanoTime = System.nanoTime();
            c458110Hr4.LJIILL(plugin.a);
            String strLJIIL = C458640Hrv.LJIIL(plugin.c, plugin.a);
            if (!TextUtils.isEmpty(strLJIIL) && new File(strLJIIL).exists()) {
                String strLJFF = C458640Hrv.LJFF(plugin.c, plugin.a);
                String strLJI = C458640Hrv.LJI(plugin.c, plugin.a);
                if (c458110Hr4.LJFF && c458110Hr4.LJI && C458080Hr1.LIZ().LIZIZ) {
                    packageLIZ = C458100Hr3.LIZ(strLJFF);
                } else {
                    packageLIZ = null;
                }
                if (C458110Hr4.LIZIZ(packageLIZ)) {
                    packageLJIIL = C458110Hr4.LJIIL(strLJIIL);
                    if (c458110Hr4.LJFF && c458110Hr4.LJI && C458080Hr1.LIZ().LIZIZ) {
                        if (packageLIZ != null) {
                            C458080Hr1 c458080Hr1LIZ = C458080Hr1.LIZ();
                            if (c458080Hr1LIZ.LIZIZ) {
                                synchronized (c458080Hr1LIZ.LIZJ) {
                                    if (c458080Hr1LIZ.LIZIZ) {
                                        c458080Hr1LIZ.LIZIZ = false;
                                        c458080Hr1LIZ.LIZ.edit().putBoolean("device_support_key", false).apply();
                                    }
                                }
                            }
                        } else {
                            C21714919rs.LIZ(new File(strLJFF));
                            C458100Hr3.LIZIZ(packageLJIIL, strLJI);
                            if (!new File(strLJI).renameTo(new File(strLJFF))) {
                                try {
                                    C444690HPc.LIZJ(strLJI, strLJFF);
                                } catch (Throwable unused) {
                                }
                            }
                            C21714919rs.LIZ(new File(strLJI));
                        }
                    }
                } else {
                    packageLJIIL = packageLIZ;
                }
                if (packageLJIIL != null) {
                    plugin.b = C458110Hr4.LJIIJ(C458110Hr4.LIZJ(packageLJIIL), plugin);
                    c458110Hr4.LIZ(packageLJIIL);
                }
            }
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            final C458090Hr2 c458090Hr2 = new C458090Hr2();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(plugin.a);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(plugin.c);
            String strRelease = StringBuilderCache.release(sb2);
            Long lValueOf = Long.valueOf(jNanoTime2);
            if (c458090Hr2.LIZ == null) {
                c458090Hr2.LIZ = new JSONObject();
            }
            try {
                c458090Hr2.LIZ.put(strRelease, lValueOf);
            } catch (Throwable unused2) {
            }
            C457380Hpt.LIZ.execute(new Runnable() { // from class: X.0Hr0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        c458090Hr2.getClass();
                        ApmAgent.monitorEvent("mira_ppm_resolve", null, c458090Hr2.LIZ, null);
                    } catch (Throwable th) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
            return true;
        } catch (Exception e) {
            c458110Hr4.LJIILL(plugin.a);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("PluginComponentResolver resolve plugin apk failed: ");
            sb3.append(plugin.a);
            MiraLogger.LIZIZ("mira/ppm", StringBuilderCache.release(sb3), e);
            return false;
        }
    }

    @Override // X.InterfaceC457890Hqi
    public final List LJJJIL(int i, String str) {
        List listLJIIIZ = C458110Hr4.LJII.LJIIIZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getReceivers, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(listLJIIIZ);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return listLJIIIZ;
    }

    @Override // X.InterfaceC457890Hqi
    public final ProviderInfo LJJLJLI(ComponentName componentName, int i) {
        ProviderInfo providerInfoLJI = C458110Hr4.LJII.LJI(componentName, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getProviderInfo, ");
        sb.append(componentName);
        sb.append(" = ");
        sb.append(providerInfoLJI);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return providerInfoLJI;
    }

    @Override // X.InterfaceC457890Hqi
    public final ServiceInfo LJLJL(ComponentName componentName, int i) {
        ServiceInfo serviceInfoLJIIJJI = C458110Hr4.LJII.LJIIJJI(componentName, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getServiceInfo, ");
        sb.append(componentName);
        sb.append(" = ");
        sb.append(serviceInfoLJIIJJI);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return serviceInfoLJIIJJI;
    }

    @Override // X.InterfaceC457890Hqi
    public final PackageInfo LJLLJ(String str, int i) {
        PackageInfo packageInfoLJFF = C458110Hr4.LJII.LJFF(str, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getPackageInfo, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(packageInfoLJFF);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return packageInfoLJFF;
    }

    @Override // X.InterfaceC457890Hqi
    public final ActivityInfo LJZ(ComponentName componentName, int i) {
        ActivityInfo activityInfoLJIIIIZZ = C458110Hr4.LJII.LJIIIIZZ(componentName, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getReceiverInfo, ");
        sb.append(componentName);
        sb.append(" = ");
        sb.append(activityInfoLJIIIIZZ);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return activityInfoLJIIIIZZ;
    }

    @Override // X.InterfaceC457890Hqi
    public final ProviderInfo LJZL(int i, String str) {
        ProviderInfo providerInfoLJIILLIIL = C458110Hr4.LJII.LJIILLIIL(i, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder resolveContentProvider, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(providerInfoLJIILLIIL);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return providerInfoLJIILLIIL;
    }

    @Override // X.InterfaceC457890Hqi
    public final ActivityInfo LLILIL(ComponentName componentName, int i) {
        ActivityInfo activityInfoLIZLLL = C458110Hr4.LJII.LIZLLL(componentName, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getActivityInfo, ");
        sb.append(componentName);
        sb.append(" = ");
        sb.append(activityInfoLIZLLL);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return activityInfoLIZLLL;
    }

    @Override // X.InterfaceC457890Hqi
    public final int LLILZIL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder deletePackage, ");
        sb.append(str);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        if (C458010Hqu.LIZIZ().LIZJ(str) != null) {
            C458990HsU.LIZJ().LJIIIIZZ(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("PluginManager mark deleted : ");
            sb2.append(str);
            MiraLogger.LJ("mira/install", StringBuilderCache.release(sb2));
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC457890Hqi
    public final ApplicationInfo getApplicationInfo(String str, int i) {
        ApplicationInfo applicationInfoLJ = C458110Hr4.LJII.LJ(str, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getApplicationInfo, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(applicationInfoLJ);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return applicationInfoLJ;
    }

    @Override // X.InterfaceC457890Hqi
    public final List LJIILLIIL(int i, String str, String str2) {
        List listLJII = C458110Hr4.LJII.LJII(i, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder getProviders, ");
        sb.append(str);
        sb.append(" = ");
        sb.append(listLJII);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return listLJII;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // X.InterfaceC457890Hqi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.pm.ResolveInfo LJJJI(int r4, java.lang.String r5, android.content.Intent r6) {
        /*
            r3 = this;
            X.0Hr4 r0 = X.C458110Hr4.LJII
            java.util.List r1 = r0.LJIILIIL(r4, r5, r6)
            if (r1 == 0) goto L35
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            if (r0 <= 0) goto L35
            r0 = 0
            java.lang.Object r2 = r1.get(r0)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
        L17:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PluginPMBinder resolveIntent, "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "mira/ppm"
            com.bytedance.mira.log.MiraLogger.LIZ(r0, r1)
            return r2
        L35:
            r2 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.BinderC458060Hqz.LJJJI(int, java.lang.String, android.content.Intent):android.content.pm.ResolveInfo");
    }

    @Override // X.InterfaceC457890Hqi
    public final List LJJLIIIIJ(int i, String str, Intent intent) {
        List listLJIILJJIL = C458110Hr4.LJII.LJIILJJIL(i, str, intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder queryIntentServices, ");
        sb.append(intent);
        sb.append(" = ");
        sb.append(listLJIILJJIL);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return listLJIILJJIL;
    }

    @Override // X.InterfaceC457890Hqi
    public final int LJLJI(int i, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder installPackage, ");
        sb.append(str);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        C458010Hqu.LIZIZ().LIZ(new File(str));
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    @Override // X.InterfaceC457890Hqi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.pm.ResolveInfo LJLJLLL(int r4, java.lang.String r5, android.content.Intent r6) {
        /*
            r3 = this;
            X.0Hr4 r0 = X.C458110Hr4.LJII
            java.util.List r1 = r0.LJIILJJIL(r4, r5, r6)
            if (r1 == 0) goto L35
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            if (r0 <= 0) goto L35
            r0 = 0
            java.lang.Object r2 = r1.get(r0)
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
        L17:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PluginPMBinder resolveService, "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = " = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "mira/ppm"
            com.bytedance.mira.log.MiraLogger.LIZ(r0, r1)
            return r2
        L35:
            r2 = 0
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: X.BinderC458060Hqz.LJLJLLL(int, java.lang.String, android.content.Intent):android.content.pm.ResolveInfo");
    }

    @Override // X.InterfaceC457890Hqi
    public final List LJLLILLLL(int i, String str, Intent intent) {
        List listLJIILIIL = C458110Hr4.LJII.LJIILIIL(i, str, intent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginPMBinder queryIntentActivities, ");
        sb.append(intent);
        sb.append(" = ");
        sb.append(listLJIILIIL);
        MiraLogger.LIZ("mira/ppm", StringBuilderCache.release(sb));
        return listLJIILIIL;
    }
}
