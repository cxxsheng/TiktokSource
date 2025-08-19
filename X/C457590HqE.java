package X;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.compat.p.HackHelper;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.stub.MiraDefaultProvider;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0HqE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C457590HqE extends AbsObjectProxy {
    @Override // X.InterfaceC457710HqQ
    public void onHookInstall() {
        Object objLIZLLL;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i > 25 || (i == 25 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
                objLIZLLL = C02TL.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManager"), "IActivityManagerSingleton");
            } else {
                objLIZLLL = C02TL.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityManagerNative"), "gDefault");
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.Singleton").isInstance(objLIZLLL)) {
                Object objLIZIZ = C02TL.LIZIZ(objLIZLLL, "mInstance");
                if (objLIZIZ != null || (objLIZIZ = C02TI.LIZLLL(objLIZLLL, FetchV3Method.METHOD_GET, new Object[0])) != null) {
                    this.b = true;
                    this.c = objLIZIZ;
                    C02TL.LJ(objLIZLLL, "mInstance", C02O0.LIZ(objLIZIZ, this));
                    MiraLogger.LJ("mira/init", "MiraActivityManagerProxy.hook");
                }
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraActivityManagerProxy hook failed.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        final int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        AbstractC457690HqO abstractC457690HqO = new AbstractC457690HqO(i) { // from class: X.0HqI
            /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
            
                r9 = 0;
             */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.Object r15, java.lang.reflect.Method r16, java.lang.Object[] r17) {
                /*
                    Method dump skipped, instructions count: 451
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457630HqI.LIZIZ(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):void");
            }
        };
        HashMap<String, AbstractC457690HqO> map = AbsObjectProxy.d;
        map.put("startActivity", abstractC457690HqO);
        map.put("startActivityAsUser", abstractC457690HqO);
        map.put("startActivityAsCaller", abstractC457690HqO);
        map.put("startActivityAndWait", abstractC457690HqO);
        map.put("startActivityWithConfig", abstractC457690HqO);
        final Object[] objArr3 = 0 == true ? 1 : 0;
        map.put("overridePendingTransition", new AbstractC457690HqO(objArr3) { // from class: X.0HqL
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr4) {
                if (objArr4 != null) {
                    for (int i2 = 0; i2 < objArr4.length; i2++) {
                        Object obj2 = objArr4[i2];
                        if (obj2 != null && (obj2 instanceof String)) {
                            objArr4[i2] = Mira.LIZ.getPackageName();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("MiraActivityManagerProxy <<");
                            sb.append(method.getName());
                            sb.append(", ");
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append("set pkgName as hostPkgName");
                            MiraLogger.LIZJ("mira/activity", StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                }
            }
        });
        final Object[] objArr4 = 0 == true ? 1 : 0;
        map.put("getIntentSender", new AbstractC457690HqO(objArr4) { // from class: X.0HqJ
            /* JADX WARN: Removed duplicated region for block: B:50:0x00a9  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.lang.Object r10, java.lang.reflect.Method r11, java.lang.Object[] r12) {
                /*
                    r9 = this;
                    r5 = 0
                    if (r12 == 0) goto L78
                    int r0 = r12.length
                    if (r0 <= 0) goto La9
                    r1 = r12[r5]
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto La9
                    java.lang.Integer r1 = (java.lang.Integer) r1
                    int r8 = r1.intValue()
                L12:
                    r7 = 1
                    if (r12 == 0) goto L78
                    int r0 = r12.length
                    if (r0 <= r7) goto L2e
                    r1 = r12[r7]
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L2e
                    java.lang.String r1 = (java.lang.String) r1
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r1)
                    if (r0 == 0) goto L2e
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ
                    java.lang.String r0 = r0.getPackageName()
                    r12[r7] = r0
                L2e:
                    r2 = 2
                    r4 = 2
                L30:
                    if (r12 == 0) goto L78
                    int r0 = r12.length
                    if (r4 >= r0) goto L78
                    r1 = r12[r4]
                    if (r1 == 0) goto La6
                    boolean r0 = r1 instanceof android.content.Intent[]
                    if (r0 == 0) goto La6
                    android.content.Intent[] r1 = (android.content.Intent[]) r1
                    if (r1 == 0) goto L78
                    int r0 = r1.length
                    if (r0 <= 0) goto L78
                    r6 = r1[r5]
                    if (r6 == 0) goto L78
                    if (r4 < 0) goto L78
                    java.lang.String r3 = "target_intent"
                    if (r8 != r2) goto L79
                    java.util.List r0 = X.C457880Hqh.LJIIIZ(r6, r5)
                    if (r0 == 0) goto L78
                    int r0 = r0.size()
                    if (r0 <= 0) goto L78
                    android.content.Intent r2 = new android.content.Intent
                    r2.<init>(r6)
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ
                    java.lang.String r1 = r0.getPackageName()
                    java.lang.Class<com.bytedance.mira.stub.RedirectActivity> r0 = com.bytedance.mira.stub.RedirectActivity.class
                    java.lang.String r0 = r0.getName()
                    r2.setClassName(r1, r0)
                    r2.putExtra(r3, r6)
                    android.content.Intent[] r0 = new android.content.Intent[r7]
                    r0[r5] = r2
                    r12[r4] = r0
                L78:
                    return
                L79:
                    r0 = 4
                    if (r8 != r0) goto L78
                    java.util.List r0 = X.C457880Hqh.LJIIJ(r5, r6)
                    if (r0 == 0) goto L78
                    int r0 = r0.size()
                    if (r0 <= 0) goto L78
                    android.content.Intent r2 = new android.content.Intent
                    r2.<init>(r6)
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ
                    java.lang.String r1 = r0.getPackageName()
                    java.lang.Class<com.bytedance.mira.stub.RedirectService> r0 = com.bytedance.mira.stub.RedirectService.class
                    java.lang.String r0 = r0.getName()
                    r2.setClassName(r1, r0)
                    r2.putExtra(r3, r6)
                    android.content.Intent[] r0 = new android.content.Intent[r7]
                    r0[r5] = r2
                    r12[r4] = r0
                    return
                La6:
                    int r4 = r4 + 1
                    goto L30
                La9:
                    r8 = 0
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457640HqJ.LIZIZ(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):void");
            }
        });
        final boolean z = true;
        map.put("startService", new AbstractC457690HqO(z) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr5) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr5 != null && objArr5.length > 0) {
                    for (Object obj2 : objArr5) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        final Object[] objArr5 = 0 == true ? 1 : 0;
        map.put("stopService", new AbstractC457690HqO(objArr5) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = objArr5;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr52) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr52 != null && objArr52.length > 0) {
                    for (Object obj2 : objArr52) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        map.put("bindService", new AbstractC457690HqO(z) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr52) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr52 != null && objArr52.length > 0) {
                    for (Object obj2 : objArr52) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        map.put("bindIsolatedService", new AbstractC457690HqO(z) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr52) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr52 != null && objArr52.length > 0) {
                    for (Object obj2 : objArr52) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        map.put("bindServiceInstance", new AbstractC457690HqO(z) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = z;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr52) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr52 != null && objArr52.length > 0) {
                    for (Object obj2 : objArr52) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        final Object[] objArr6 = 0 == true ? 1 : 0;
        map.put("unbindService", new AbstractC457690HqO(objArr6) { // from class: X.0HqA
            public final boolean LIZ;

            {
                this.LIZ = objArr6;
            }

            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr52) {
                Intent intent;
                String packageName;
                Plugin pluginLIZJ;
                List<ResolveInfo> listQueryIntentServices;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                if (objArr52 != null && objArr52.length > 0) {
                    for (Object obj2 : objArr52) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("intent=");
                sb2.append(intent);
                MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb2));
                if (this.LIZ && (listQueryIntentServices = Mira.LIZ.getPackageManager().queryIntentServices(intent, R.attr.theme)) != null && listQueryIntentServices.size() > 0) {
                    Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
                    while (it.hasNext()) {
                        ServiceInfo serviceInfo = it.next().serviceInfo;
                        if (serviceInfo == null || C438630H1u.LIZ(serviceInfo.name)) {
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    sb3.append("service declare in host Manifest, ");
                    sb3.append(intent);
                    MiraLogger.LIZJ("mira/service", StringBuilderCache.release(sb3));
                    return;
                }
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    if (intent.getComponent() != null) {
                        packageName = intent.getComponent().getPackageName();
                    } else {
                        packageName = null;
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        packageName = intent.getPackage();
                    }
                    if (TextUtils.isEmpty(packageName)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strRelease);
                        sb4.append("service component pkgName null");
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb4));
                        return;
                    }
                    if (C457880Hqh.LJIIIIZZ(packageName) && ((pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(packageName)) == null || pluginLIZJ.n != 8)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append("then loadPlugin ");
                        sb5.append(packageName);
                        sb5.append(", ");
                        sb5.append(intent.getComponent());
                        MiraLogger.LJ("mira/service", StringBuilderCache.release(sb5));
                        if (!C458010Hqu.LIZIZ().LJIIIIZZ(packageName)) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(strRelease);
                            sb6.append("loadPlugin failed, cannot start plugin service, ");
                            sb6.append(intent.getComponent());
                            MiraLogger.LJ("mira/service", StringBuilderCache.release(sb6));
                            return;
                        }
                        if (intent.getComponent() != null) {
                            intent.setPackage(Mira.LIZ.getPackageName());
                            intent.setClassName(Mira.LIZ.getPackageName(), intent.getComponent().getClassName());
                        }
                    }
                    List listLJIIJ = C457880Hqh.LJIIJ(0, intent);
                    if (listLJIIJ != null && listLJIIJ.size() > 0) {
                        if (listLJIIJ.size() == 1 && ((ResolveInfo) listLJIIJ.get(0)).serviceInfo != null) {
                            ServiceInfo serviceInfo2 = ((ResolveInfo) listLJIIJ.get(0)).serviceInfo;
                            try {
                                ServiceInfo serviceInfoLJJLIIIJLJLI = C457450Hq0.LIZIZ().LJJLIIIJLJLI(serviceInfo2);
                                if (serviceInfoLJJLIIIJLJLI != null) {
                                    if (this.LIZ) {
                                        try {
                                            C457450Hq0.LIZIZ().LJIJ(serviceInfoLJJLIIIJLJLI, serviceInfo2);
                                        } catch (Exception e) {
                                            MiraLogger.LIZIZ("mira/pam", "PluginActivityManager serviceCreated failed.", e);
                                        }
                                    }
                                    intent.setClassName(serviceInfoLJJLIIIJLJLI.packageName, serviceInfoLJJLIIIJLJLI.name);
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(strRelease);
                                    sb7.append(String.format("Target[%s] >>> Stub[%s]", serviceInfo2.name, serviceInfoLJJLIIIJLJLI.name));
                                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb7));
                                    return;
                                }
                            } catch (Exception e2) {
                                MiraLogger.LIZIZ("mira/pam", "PluginActivityManager selectStubService failed.", e2);
                            }
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append(strRelease);
                            sb8.append("there is no other stub services to use.");
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb8), null);
                            return;
                        }
                        if (listLJIIJ.size() > 1) {
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append(strRelease);
                            sb9.append("there are more than one Services registered in Manifest: ");
                            sb9.append(intent.getComponent());
                            MiraLogger.LIZIZ("mira/service", StringBuilderCache.release(sb9), null);
                            return;
                        }
                        return;
                    }
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease);
                    sb10.append("queryIntentServices empty, ");
                    sb10.append(intent.getComponent());
                    MiraLogger.LJ("mira/service", StringBuilderCache.release(sb10));
                }
            }
        });
        final Object[] objArr7 = 0 == true ? 1 : 0;
        AbstractC457690HqO abstractC457690HqO2 = new AbstractC457690HqO(objArr7) { // from class: X.0HqH
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr8) {
                String string;
                if (objArr8 != null && objArr8.length > 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MiraActivityManagerProxy << ");
                    sb.append(method.getName());
                    sb.append(", ");
                    String strRelease = StringBuilderCache.release(sb);
                    if (objArr8.length > 0) {
                        for (Object obj2 : objArr8) {
                            if (obj2 instanceof IntentFilter) {
                                IntentFilter intentFilter = (IntentFilter) obj2;
                                StringBuilder sb2 = new StringBuilder("IntentFilter{");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("priority = ");
                                sb3.append(intentFilter.getPriority());
                                sb2.append(StringBuilderCache.release(sb3));
                                Iterator<String> itActionsIterator = intentFilter.actionsIterator();
                                if (itActionsIterator != null) {
                                    sb2.append(", actions = [");
                                    while (itActionsIterator.hasNext()) {
                                        sb2.append(itActionsIterator.next());
                                    }
                                    sb2.append("]");
                                }
                                Iterator<String> itTypesIterator = intentFilter.typesIterator();
                                if (itTypesIterator != null) {
                                    sb2.append(", dataTypes = [");
                                    while (itTypesIterator.hasNext()) {
                                        sb2.append(itTypesIterator.next());
                                    }
                                    sb2.append("]");
                                }
                                Iterator<String> itSchemesIterator = intentFilter.schemesIterator();
                                if (itSchemesIterator != null) {
                                    sb2.append(", schemes = [");
                                    while (itSchemesIterator.hasNext()) {
                                        sb2.append(itSchemesIterator.next());
                                    }
                                    sb2.append("]");
                                }
                                sb2.append("}");
                                string = sb2.toString();
                            }
                        }
                        string = null;
                    } else {
                        string = null;
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease);
                    sb4.append(string);
                    MiraLogger.LIZ("mira/receiver", StringBuilderCache.release(sb4));
                    List<InterfaceC457680HqN> list = C457700HqP.LIZ().LJFF;
                    if (list != null && !list.isEmpty()) {
                        C457590HqE.LIZIZ(strRelease, objArr8);
                        if (objArr8.length > 0) {
                            int length = objArr8.length;
                            for (int i2 = 0; i2 < length && !(objArr8[i2] instanceof IntentFilter); i2++) {
                            }
                        }
                        for (InterfaceC457680HqN interfaceC457680HqN : list) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease);
                            sb5.append("sendCallback.onRegisterReceiver");
                            MiraLogger.LIZJ("mira/receiver", StringBuilderCache.release(sb5));
                            interfaceC457680HqN.LIZIZ();
                        }
                    }
                    for (int i3 = 0; i3 < objArr8.length; i3++) {
                        Object obj3 = objArr8[i3];
                        if (obj3 != null && (obj3 instanceof String)) {
                            String packageName = Mira.LIZ.getPackageName();
                            String str = (String) objArr8[i3];
                            if (C457880Hqh.LJIIIIZZ(str)) {
                                objArr8[i3] = packageName;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append(strRelease);
                                sb6.append(String.format("replace pkgName[%s]=host, ", str));
                                sb6.append(string);
                                MiraLogger.LJ("mira/receiver", StringBuilderCache.release(sb6));
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        };
        map.put("registerReceiver", abstractC457690HqO2);
        if (C457930Hqm.LIZLLL()) {
            map.put("registerReceiverWithFeature", abstractC457690HqO2);
        }
        final Object[] objArr8 = objArr2 == true ? 1 : 0;
        AbstractC457690HqO abstractC457690HqO3 = new AbstractC457690HqO(objArr8) { // from class: X.0HqD
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr9) {
                Intent intent;
                if (objArr9 != null && objArr9.length > 0) {
                    for (Object obj2 : objArr9) {
                        if (obj2 instanceof Intent) {
                            intent = (Intent) obj2;
                            break;
                        }
                    }
                    intent = null;
                } else {
                    intent = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(intent);
                MiraLogger.LIZ("mira/receiver", StringBuilderCache.release(sb2));
                if (intent != null && !intent.getBooleanExtra("start_only_for_android", false)) {
                    String packageName = Mira.LIZ.getPackageName();
                    String str = intent.getPackage();
                    if (C457880Hqh.LJIIIIZZ(str)) {
                        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(str);
                        if (pluginLIZJ == null || pluginLIZJ.n != 8) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strRelease);
                            sb3.append("then loadPlugin : ");
                            sb3.append(str);
                            MiraLogger.LJ("mira/receiver", StringBuilderCache.release(sb3));
                            if (!C458010Hqu.LIZIZ().LJIIIIZZ(str)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(strRelease);
                                sb4.append("loadPlugin failed, cannot send plugin Broadcast");
                                MiraLogger.LJ("mira/receiver", StringBuilderCache.release(sb4));
                                return;
                            }
                        }
                        intent.setPackage(packageName);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease);
                        sb5.append(String.format("replace intent.pkgName[%s]=host, ", str));
                        sb5.append(intent);
                        MiraLogger.LJ("mira/receiver", StringBuilderCache.release(sb5));
                    }
                }
            }
        };
        map.put("broadcastIntent", abstractC457690HqO3);
        if (C457930Hqm.LIZLLL()) {
            map.put("broadcastIntentWithFeature", abstractC457690HqO3);
        }
        final Object[] objArr9 = objArr == true ? 1 : 0;
        map.put("unregisterReceiver", new AbstractC457690HqO(objArr9) { // from class: X.0HqG
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr10) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                String strRelease = StringBuilderCache.release(sb);
                MiraLogger.LIZ("mira/receiver", strRelease);
                List<InterfaceC457680HqN> list = C457700HqP.LIZ().LJFF;
                if (list != null && !list.isEmpty()) {
                    C457590HqE.LIZIZ(strRelease, objArr10);
                    for (InterfaceC457680HqN interfaceC457680HqN : list) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append(", sendCallback.onUnregisterReceiver");
                        MiraLogger.LIZJ("mira/receiver", StringBuilderCache.release(sb2));
                        interfaceC457680HqN.LIZ();
                    }
                }
            }
        });
        map.put("getContentProvider", new AbstractC457690HqO() { // from class: X.0Hq9
            public static final List<String> LIZJ;
            public final ThreadLocal<Pair<String, String>> LIZ = new ThreadLocal<>();
            public final ThreadLocal<Boolean> LIZIZ = new ThreadLocal<>();

            static {
                String packageName;
                String[] strArr = new String[2];
                Object[] objArr10 = new Object[1];
                Context context = Mira.LIZ;
                String packageName2 = "";
                if (context == null) {
                    packageName = "";
                } else {
                    packageName = context.getPackageName();
                }
                objArr10[0] = packageName;
                strArr[0] = String.format("%s.pm.PPMP", objArr10);
                Object[] objArr11 = new Object[1];
                Context context2 = Mira.LIZ;
                if (context2 != null) {
                    packageName2 = context2.getPackageName();
                }
                objArr11[0] = packageName2;
                strArr[1] = String.format("%s.am.PAMP", objArr11);
                LIZJ = Arrays.asList(strArr);
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method method, Object[] objArr10, Object obj) {
                if (obj == null) {
                    return obj;
                }
                new C457570HqC(obj, this.LIZ.get()).onHookInstall();
                if (this.LIZIZ.get().booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MiraActivityManagerProxy >> ");
                    sb.append(method.getName());
                    sb.append(", ");
                    String strRelease = StringBuilderCache.release(sb);
                    try {
                        ProviderInfo providerInfo = (ProviderInfo) C02TL.LIZIZ(obj, "info");
                        if (providerInfo != null) {
                            providerInfo.name = MiraDefaultProvider.class.getName();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append("ClassNotFound in host use ");
                            sb2.append(providerInfo);
                            MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb2));
                            return obj;
                        }
                    } catch (Exception e) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append("reflect invokeResult.info failed.");
                        MiraLogger.LIZIZ("mira/provider", StringBuilderCache.release(sb3), e);
                    }
                }
                return obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r4v5, types: [android.content.pm.ProviderInfo] */
            /* JADX WARN: Type inference failed for: r4v7, types: [android.content.pm.ProviderInfo] */
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr10) {
                int i2;
                String str;
                boolean z2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiraActivityManagerProxy << ");
                sb.append(method.getName());
                sb.append(", ");
                String strRelease = StringBuilderCache.release(sb);
                this.LIZ.set(null);
                this.LIZIZ.set(Boolean.FALSE);
                if (objArr10 != null && objArr10.length > 0) {
                    if (C457930Hqm.LIZJ()) {
                        i2 = 2;
                    } else {
                        i2 = 0;
                        while (i2 < objArr10.length) {
                            Object obj2 = objArr10[i2];
                            if (obj2 != null && (obj2 instanceof String) && ((String) obj2).length() > 0) {
                                break;
                            } else {
                                i2++;
                            }
                        }
                        i2 = -1;
                    }
                } else {
                    i2 = -1;
                }
                if (i2 >= 0 && i2 < objArr10.length) {
                    int length = objArr10.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            Object obj3 = objArr10[i3];
                            if (obj3 instanceof String) {
                                str = (String) obj3;
                                if (LIZJ.contains(str)) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            str = null;
                            break;
                        }
                    }
                    if (str != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                        str = (String) objArr10[i2];
                    }
                    ProviderInfo providerInfoResolveContentProvider = Mira.LIZ.getPackageManager().resolveContentProvider(str, ViewCompat.MEASURED_STATE_TOO_SMALL);
                    if (z2) {
                        return;
                    }
                    String strLLJILJIL = "mira/pam";
                    if (providerInfoResolveContentProvider != null) {
                        if (!TextUtils.equals(providerInfoResolveContentProvider.packageName, Mira.LIZ.getPackageName())) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(strRelease);
                            sb2.append(" providerInfo.packageName[");
                            sb2.append(providerInfoResolveContentProvider.packageName);
                            sb2.append("] invalid");
                            MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb2));
                            return;
                        }
                        if (C438630H1u.LIZ(providerInfoResolveContentProvider.name)) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(" providerInfo.name[");
                        sb3.append(providerInfoResolveContentProvider.name);
                        sb3.append("] ClassNotFound in host");
                        MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb3));
                        if (!TextUtils.equals(C440040H7f.LIZIZ(Mira.LIZ), providerInfoResolveContentProvider.processName)) {
                            try {
                                strLLJILJIL = C457450Hq0.LIZIZ().LLJILJIL(providerInfoResolveContentProvider);
                                if (strLLJILJIL != 0) {
                                    objArr10[i2] = ((ProviderInfo) strLLJILJIL).authority;
                                    this.LIZ.set(new Pair<>(str, ((ProviderInfo) strLLJILJIL).authority));
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strRelease);
                                    sb4.append("provider run in host other process, ");
                                    sb4.append(String.format("Target[%s] >>> Stub[%s]", str, ((ProviderInfo) strLLJILJIL).authority));
                                    MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb4));
                                    return;
                                }
                            } catch (Exception e) {
                                MiraLogger.LIZIZ(strLLJILJIL, "PluginActivityManager selectStubProvider failed.", e);
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(strRelease);
                            sb5.append("selectStubProvider null");
                            MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb5));
                            return;
                        }
                        this.LIZIZ.set(Boolean.TRUE);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease);
                        sb6.append("provider run in main process");
                        MiraLogger.LIZJ("mira/provider", StringBuilderCache.release(sb6));
                        return;
                    }
                    ProviderInfo providerInfoLJIIL = C457880Hqh.LJIIL(0, str);
                    if (providerInfoLJIIL != null) {
                        try {
                            strLLJILJIL = C457450Hq0.LIZIZ().LLJILJIL(providerInfoLJIIL);
                            if (strLLJILJIL != 0) {
                                objArr10[i2] = ((ProviderInfo) strLLJILJIL).authority;
                                this.LIZ.set(new Pair<>(str, ((ProviderInfo) strLLJILJIL).authority));
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(strRelease);
                                sb7.append(String.format("Target[%s] >>> Stub[%s]", str, ((ProviderInfo) strLLJILJIL).authority));
                                MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb7));
                                return;
                            }
                        } catch (Exception e2) {
                            MiraLogger.LIZIZ(strLLJILJIL, "PluginActivityManager selectStubProvider failed.", e2);
                        }
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(strRelease);
                        sb8.append("selectStubProvider null, auth = ");
                        sb8.append(str);
                        MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb8));
                        return;
                    }
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(strRelease);
                    sb9.append("resolveContentProvider null, auth = ");
                    sb9.append(str);
                    MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb9));
                    return;
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(strRelease);
                sb10.append(" authIndex invalid");
                MiraLogger.LJ("mira/provider", StringBuilderCache.release(sb10));
            }
        });
    }

    @Override // com.bytedance.mira.hook.proxy.AbsObjectProxy
    public final boolean LIZ(Method method) {
        if (method != null && "startActivity".equals(method.getName())) {
            return false;
        }
        return true;
    }

    public static BroadcastReceiver LIZIZ(String str, Object[] objArr) {
        WeakReference weakReference;
        Object obj;
        if (objArr != null && objArr.length > 0) {
            for (Object obj2 : objArr) {
                if (obj2 != null && "android.app.LoadedApk$ReceiverDispatcher$InnerReceiver".equals(obj2.getClass().getName())) {
                    try {
                        Field field = HackHelper.getField(obj2.getClass(), "mDispatcher");
                        if (field != null && (weakReference = (WeakReference) field.get(obj2)) != null && (obj = weakReference.get()) != null) {
                            return (BroadcastReceiver) C02TL.LIZIZ(obj, "mReceiver");
                        }
                        return null;
                    } catch (Exception e) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(e.getMessage());
                        MiraLogger.LJ("mira/receiver", StringBuilderCache.release(sb));
                        return null;
                    }
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.mira.hook.proxy.AbsObjectProxy, java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        return super.invoke(obj, method, objArr);
    }
}
