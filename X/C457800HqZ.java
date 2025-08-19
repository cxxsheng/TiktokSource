package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.hook.proxy.AbsObjectProxy;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Method;
import java.util.HashMap;

/* renamed from: X.0HqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457800HqZ extends AbsObjectProxy {
    public static Object f;

    @Override // X.InterfaceC457710HqQ
    public final void onHookInstall() {
        try {
            Object objLIZIZ = C457750HqU.LIZIZ();
            Object objLIZIZ2 = C02TL.LIZIZ(objLIZIZ, "sPackageManager");
            if (objLIZIZ2 != null) {
                this.b = true;
                this.c = objLIZIZ2;
                Object objLIZ = C02O0.LIZ(objLIZIZ2, this);
                f = objLIZ;
                C02TL.LJ(objLIZIZ, "sPackageManager", objLIZ);
                C02TL.LJ(Mira.LIZ.getPackageManager(), "mPM", f);
                MiraLogger.LJ("mira/init", "MiraPackageManagerProxy.hook");
            }
        } catch (Exception e) {
            MiraLogger.LIZIZ("mira/init", "MiraPackageManagerProxy hook failed.", e);
        }
    }

    static {
        HashMap<String, AbstractC457690HqO> map = AbsObjectProxy.d;
        final int i = 0;
        map.put("getPackageInfo", new AbstractC457690HqO(i) { // from class: X.0Hqf
            /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r6, java.lang.Object[] r7, java.lang.Object r8) {
                /*
                    r5 = this;
                    if (r8 != 0) goto L55
                    if (r7 == 0) goto L55
                    int r0 = r7.length
                    r2 = 0
                    r4 = 0
                    if (r0 <= 0) goto L29
                    r3 = r7[r2]
                    boolean r0 = r3 instanceof java.lang.String
                    if (r0 == 0) goto L29
                    java.lang.String r3 = (java.lang.String) r3
                L11:
                    int r1 = r7.length
                    r0 = 1
                    if (r1 <= r0) goto L21
                    r1 = r7[r0]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r2 = r1.intValue()
                L21:
                    if (r3 == 0) goto L55
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r2
                    if (r0 != 0) goto L55
                    goto L2b
                L29:
                    r3 = r4
                    goto L11
                L2b:
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L34
                    android.content.pm.PackageInfo r4 = r0.LJLLJ(r3, r2)     // Catch: java.lang.Exception -> L34
                    goto L3c
                L34:
                    r2 = move-exception
                    java.lang.String r1 = "mira/ppm"
                    java.lang.String r0 = "PluginPackageManager getPackageInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r1, r0, r2)
                L3c:
                    if (r4 != 0) goto L4b
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r3)
                    if (r0 == 0) goto L4b
                    android.content.pm.PackageInfo r4 = new android.content.pm.PackageInfo
                    r4.<init>()
                    r4.packageName = r3
                L4b:
                    if (r4 == 0) goto L54
                    android.content.pm.ApplicationInfo r0 = r4.applicationInfo
                    X.C457910Hqk.LIZ(r0)
                    r4.applicationInfo = r0
                L54:
                    return r4
                L55:
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457860Hqf.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("getApplicationInfo", new AbstractC457690HqO(i) { // from class: X.0Hqd
            /* JADX WARN: Removed duplicated region for block: B:14:0x0023 A[PHI: r3
              0x0023: PHI (r3v1 int) = (r3v0 int), (r3v0 int), (r3v2 int) binds: [B:9:0x0010, B:11:0x0016, B:13:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r5, java.lang.Object[] r6, java.lang.Object r7) {
                /*
                    r4 = this;
                    if (r6 == 0) goto L92
                    int r0 = r6.length
                    r3 = 0
                    if (r0 <= 0) goto L9e
                    r2 = r6[r3]
                    boolean r0 = r2 instanceof java.lang.String
                    if (r0 == 0) goto L9e
                    java.lang.String r2 = (java.lang.String) r2
                Le:
                    int r1 = r6.length
                    r0 = 1
                    if (r1 <= r0) goto L23
                    r1 = r6[r0]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L23
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r3 = r1.intValue()
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r3
                    if (r0 != 0) goto L92
                L23:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r5.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "packageName = "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = ", flags = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r0, r1)
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ
                    java.lang.String r0 = r0.getPackageName()
                    boolean r0 = android.text.TextUtils.equals(r2, r0)
                    if (r0 == 0) goto L93
                    r0 = r3 & 128(0x80, float:1.794E-43)
                    if (r0 == 0) goto L92
                    android.content.pm.ApplicationInfo r2 = X.C457880Hqh.LJ(r2, r3)
                    if (r2 == 0) goto L92
                    android.os.Bundle r0 = r2.metaData
                    if (r0 == 0) goto L92
                    int r0 = r0.size()
                    if (r0 <= 0) goto L92
                    r1 = r7
                    android.content.pm.ApplicationInfo r1 = (android.content.pm.ApplicationInfo) r1
                    android.os.Bundle r0 = r1.metaData
                    if (r0 != 0) goto L8b
                    android.os.Bundle r0 = new android.os.Bundle
                    r0.<init>()
                    r1.metaData = r0
                L8b:
                    android.os.Bundle r1 = r1.metaData
                    android.os.Bundle r0 = r2.metaData
                    r1.putAll(r0)
                L92:
                    return r7
                L93:
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r2)
                    if (r0 == 0) goto L92
                    android.content.pm.ApplicationInfo r0 = X.C457880Hqh.LJ(r2, r3)
                    return r0
                L9e:
                    r2 = 0
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457840Hqd.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        final int i2 = 1;
        map.put("getActivityInfo", new AbstractC457690HqO(i2) { // from class: X.0Hqc
            public final int LIZ;

            {
                this.LIZ = i2;
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r8, java.lang.Object[] r9, java.lang.Object r10) {
                /*
                    r7 = this;
                    if (r10 != 0) goto Lea
                    if (r9 == 0) goto Lea
                    int r0 = r9.length
                    r5 = 0
                    r2 = 0
                    if (r0 <= 0) goto L6a
                    r3 = r9[r5]
                    boolean r0 = r3 instanceof android.content.ComponentName
                    if (r0 == 0) goto L6a
                    android.content.ComponentName r3 = (android.content.ComponentName) r3
                L11:
                    int r0 = r9.length
                    r6 = 1
                    if (r0 <= r6) goto L21
                    r1 = r9[r6]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r5 = r1.intValue()
                L21:
                    if (r3 == 0) goto Lea
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r5
                    if (r0 != 0) goto Lea
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "componentName = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", flag = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r4 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r4, r0)
                    int r1 = r7.LIZ
                    if (r1 != r6) goto L6c
                    android.content.pm.ActivityInfo r0 = X.C457880Hqh.LIZLLL(r3, r5)
                    return r0
                L6a:
                    r3 = r2
                    goto L11
                L6c:
                    r0 = 2
                    if (r1 != r0) goto L96
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L78
                    android.content.pm.ServiceInfo r2 = r0.LJLJL(r3, r5)     // Catch: java.lang.Exception -> L78
                    goto L7e
                L78:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getServiceInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                L7e:
                    if (r2 != 0) goto L95
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto L95
                    android.content.pm.ServiceInfo r2 = new android.content.pm.ServiceInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                L95:
                    return r2
                L96:
                    r0 = 3
                    if (r1 != r0) goto Lc0
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> La2
                    android.content.pm.ActivityInfo r2 = r0.LJZ(r3, r5)     // Catch: java.lang.Exception -> La2
                    goto La8
                La2:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getReceiverInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                La8:
                    if (r2 != 0) goto Lbf
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Lbf
                    android.content.pm.ActivityInfo r2 = new android.content.pm.ActivityInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Lbf:
                    return r2
                Lc0:
                    r0 = 4
                    if (r1 != r0) goto Lea
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lcc
                    android.content.pm.ProviderInfo r2 = r0.LJJLJLI(r3, r5)     // Catch: java.lang.Exception -> Lcc
                    goto Ld2
                Lcc:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getProviderInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                Ld2:
                    if (r2 != 0) goto Le9
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Le9
                    android.content.pm.ProviderInfo r2 = new android.content.pm.ProviderInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Le9:
                    return r2
                Lea:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457830Hqc.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        final int i3 = 2;
        map.put("getServiceInfo", new AbstractC457690HqO(i3) { // from class: X.0Hqc
            public final int LIZ;

            {
                this.LIZ = i3;
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method v, Object[] v2, Object v3) {
                /*
                    this = this;
                    if (r10 != 0) goto Lea
                    if (r9 == 0) goto Lea
                    int r0 = r9.length
                    r5 = 0
                    r2 = 0
                    if (r0 <= 0) goto L6a
                    r3 = r9[r5]
                    boolean r0 = r3 instanceof android.content.ComponentName
                    if (r0 == 0) goto L6a
                    android.content.ComponentName r3 = (android.content.ComponentName) r3
                L11:
                    int r0 = r9.length
                    r6 = 1
                    if (r0 <= r6) goto L21
                    r1 = r9[r6]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r5 = r1.intValue()
                L21:
                    if (r3 == 0) goto Lea
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r5
                    if (r0 != 0) goto Lea
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "componentName = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", flag = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r4 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r4, r0)
                    int r1 = r7.LIZ
                    if (r1 != r6) goto L6c
                    android.content.pm.ActivityInfo r0 = X.C457880Hqh.LIZLLL(r3, r5)
                    return r0
                L6a:
                    r3 = r2
                    goto L11
                L6c:
                    r0 = 2
                    if (r1 != r0) goto L96
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L78
                    android.content.pm.ServiceInfo r2 = r0.LJLJL(r3, r5)     // Catch: java.lang.Exception -> L78
                    goto L7e
                L78:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getServiceInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                L7e:
                    if (r2 != 0) goto L95
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto L95
                    android.content.pm.ServiceInfo r2 = new android.content.pm.ServiceInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                L95:
                    return r2
                L96:
                    r0 = 3
                    if (r1 != r0) goto Lc0
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> La2
                    android.content.pm.ActivityInfo r2 = r0.LJZ(r3, r5)     // Catch: java.lang.Exception -> La2
                    goto La8
                La2:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getReceiverInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                La8:
                    if (r2 != 0) goto Lbf
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Lbf
                    android.content.pm.ActivityInfo r2 = new android.content.pm.ActivityInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Lbf:
                    return r2
                Lc0:
                    r0 = 4
                    if (r1 != r0) goto Lea
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lcc
                    android.content.pm.ProviderInfo r2 = r0.LJJLJLI(r3, r5)     // Catch: java.lang.Exception -> Lcc
                    goto Ld2
                Lcc:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getProviderInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                Ld2:
                    if (r2 != 0) goto Le9
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Le9
                    android.content.pm.ProviderInfo r2 = new android.content.pm.ProviderInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Le9:
                    return r2
                Lea:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457830Hqc.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        final int i4 = 3;
        map.put("getReceiverInfo", new AbstractC457690HqO(i4) { // from class: X.0Hqc
            public final int LIZ;

            {
                this.LIZ = i4;
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method v, Object[] v2, Object v3) {
                /*
                    this = this;
                    if (r10 != 0) goto Lea
                    if (r9 == 0) goto Lea
                    int r0 = r9.length
                    r5 = 0
                    r2 = 0
                    if (r0 <= 0) goto L6a
                    r3 = r9[r5]
                    boolean r0 = r3 instanceof android.content.ComponentName
                    if (r0 == 0) goto L6a
                    android.content.ComponentName r3 = (android.content.ComponentName) r3
                L11:
                    int r0 = r9.length
                    r6 = 1
                    if (r0 <= r6) goto L21
                    r1 = r9[r6]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r5 = r1.intValue()
                L21:
                    if (r3 == 0) goto Lea
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r5
                    if (r0 != 0) goto Lea
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "componentName = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", flag = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r4 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r4, r0)
                    int r1 = r7.LIZ
                    if (r1 != r6) goto L6c
                    android.content.pm.ActivityInfo r0 = X.C457880Hqh.LIZLLL(r3, r5)
                    return r0
                L6a:
                    r3 = r2
                    goto L11
                L6c:
                    r0 = 2
                    if (r1 != r0) goto L96
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L78
                    android.content.pm.ServiceInfo r2 = r0.LJLJL(r3, r5)     // Catch: java.lang.Exception -> L78
                    goto L7e
                L78:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getServiceInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                L7e:
                    if (r2 != 0) goto L95
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto L95
                    android.content.pm.ServiceInfo r2 = new android.content.pm.ServiceInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                L95:
                    return r2
                L96:
                    r0 = 3
                    if (r1 != r0) goto Lc0
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> La2
                    android.content.pm.ActivityInfo r2 = r0.LJZ(r3, r5)     // Catch: java.lang.Exception -> La2
                    goto La8
                La2:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getReceiverInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                La8:
                    if (r2 != 0) goto Lbf
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Lbf
                    android.content.pm.ActivityInfo r2 = new android.content.pm.ActivityInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Lbf:
                    return r2
                Lc0:
                    r0 = 4
                    if (r1 != r0) goto Lea
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lcc
                    android.content.pm.ProviderInfo r2 = r0.LJJLJLI(r3, r5)     // Catch: java.lang.Exception -> Lcc
                    goto Ld2
                Lcc:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getProviderInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                Ld2:
                    if (r2 != 0) goto Le9
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Le9
                    android.content.pm.ProviderInfo r2 = new android.content.pm.ProviderInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Le9:
                    return r2
                Lea:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457830Hqc.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        final int i5 = 4;
        map.put("getProviderInfo", new AbstractC457690HqO(i5) { // from class: X.0Hqc
            public final int LIZ;

            {
                this.LIZ = i5;
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method v, Object[] v2, Object v3) {
                /*
                    this = this;
                    if (r10 != 0) goto Lea
                    if (r9 == 0) goto Lea
                    int r0 = r9.length
                    r5 = 0
                    r2 = 0
                    if (r0 <= 0) goto L6a
                    r3 = r9[r5]
                    boolean r0 = r3 instanceof android.content.ComponentName
                    if (r0 == 0) goto L6a
                    android.content.ComponentName r3 = (android.content.ComponentName) r3
                L11:
                    int r0 = r9.length
                    r6 = 1
                    if (r0 <= r6) goto L21
                    r1 = r9[r6]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L21
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r5 = r1.intValue()
                L21:
                    if (r3 == 0) goto Lea
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r0 = r0 & r5
                    if (r0 != 0) goto Lea
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "componentName = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", flag = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r4 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r4, r0)
                    int r1 = r7.LIZ
                    if (r1 != r6) goto L6c
                    android.content.pm.ActivityInfo r0 = X.C457880Hqh.LIZLLL(r3, r5)
                    return r0
                L6a:
                    r3 = r2
                    goto L11
                L6c:
                    r0 = 2
                    if (r1 != r0) goto L96
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L78
                    android.content.pm.ServiceInfo r2 = r0.LJLJL(r3, r5)     // Catch: java.lang.Exception -> L78
                    goto L7e
                L78:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getServiceInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                L7e:
                    if (r2 != 0) goto L95
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto L95
                    android.content.pm.ServiceInfo r2 = new android.content.pm.ServiceInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                L95:
                    return r2
                L96:
                    r0 = 3
                    if (r1 != r0) goto Lc0
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> La2
                    android.content.pm.ActivityInfo r2 = r0.LJZ(r3, r5)     // Catch: java.lang.Exception -> La2
                    goto La8
                La2:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getReceiverInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                La8:
                    if (r2 != 0) goto Lbf
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Lbf
                    android.content.pm.ActivityInfo r2 = new android.content.pm.ActivityInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Lbf:
                    return r2
                Lc0:
                    r0 = 4
                    if (r1 != r0) goto Lea
                    X.0Hqi r0 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lcc
                    android.content.pm.ProviderInfo r2 = r0.LJJLJLI(r3, r5)     // Catch: java.lang.Exception -> Lcc
                    goto Ld2
                Lcc:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager getProviderInfo failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r4, r0, r1)
                Ld2:
                    if (r2 != 0) goto Le9
                    java.lang.String r0 = r3.getPackageName()
                    boolean r0 = X.C457880Hqh.LJIIIIZZ(r0)
                    if (r0 == 0) goto Le9
                    android.content.pm.ProviderInfo r2 = new android.content.pm.ProviderInfo
                    r2.<init>()
                    java.lang.String r0 = r3.getPackageName()
                    r2.packageName = r0
                Le9:
                    return r2
                Lea:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457830Hqc.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("queryIntentActivities", new AbstractC457690HqO(i2) { // from class: X.0HqX
            public final int LIZ;

            {
                this.LIZ = i2;
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r12, java.lang.Object[] r13, java.lang.Object r14) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457780HqX.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("queryIntentServices", new AbstractC457690HqO(i3) { // from class: X.0HqX
            public final int LIZ;

            {
                this.LIZ = i3;
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method v, Object[] v2, Object v3) throws NoSuchMethodException, SecurityException {
                /*
                    Method dump skipped, instructions count: 283
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457780HqX.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("resolveIntent", new AbstractC457690HqO(i2) { // from class: X.0Hqb
            public final int LIZ;

            {
                this.LIZ = i2;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r8, java.lang.Object[] r9, java.lang.Object r10) {
                /*
                    r7 = this;
                    if (r10 != 0) goto Lb3
                    if (r9 == 0) goto Lb3
                    int r0 = r9.length
                    r1 = 0
                    r6 = 0
                    if (r0 <= 0) goto L77
                    r4 = r9[r1]
                    boolean r0 = r4 instanceof android.content.Intent
                    if (r0 == 0) goto L77
                    android.content.Intent r4 = (android.content.Intent) r4
                L11:
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
                    int r0 = r9.length
                    r2 = 2
                    if (r0 <= r2) goto L29
                    r1 = r9[r2]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L29
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r0 = r1.intValue()
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                L29:
                    if (r4 == 0) goto Lb3
                    int r1 = r5.intValue()
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r1 = r1 & r0
                    if (r1 != 0) goto Lb3
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "intent = "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = ", flags = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r3 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r3, r0)
                    int r1 = r7.LIZ
                    r0 = 1
                    if (r1 != r0) goto L93
                    int r2 = r5.intValue()
                    goto L79
                L77:
                    r4 = r6
                    goto L11
                L79:
                    X.0Hqi r1 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L8c
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: java.lang.Exception -> L8c
                    android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> L8c
                    java.lang.String r0 = r4.resolveTypeIfNeeded(r0)     // Catch: java.lang.Exception -> L8c
                    android.content.pm.ResolveInfo r6 = r1.LJJJI(r2, r0, r4)     // Catch: java.lang.Exception -> L8c
                    return r6
                L8c:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager resolveIntent failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r3, r0, r1)
                    return r6
                L93:
                    if (r1 != r2) goto Lb3
                    int r2 = r5.intValue()
                    X.0Hqi r1 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lac
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: java.lang.Exception -> Lac
                    android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> Lac
                    java.lang.String r0 = r4.resolveTypeIfNeeded(r0)     // Catch: java.lang.Exception -> Lac
                    android.content.pm.ResolveInfo r6 = r1.LJLJLLL(r2, r0, r4)     // Catch: java.lang.Exception -> Lac
                    return r6
                Lac:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager resolveService failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r3, r0, r1)
                    return r6
                Lb3:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457820Hqb.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("resolveService", new AbstractC457690HqO(i3) { // from class: X.0Hqb
            public final int LIZ;

            {
                this.LIZ = i3;
            }

            @Override // X.AbstractC457690HqO
            public final Object LIZ(Method v, Object[] v2, Object v3) {
                /*
                    this = this;
                    if (r10 != 0) goto Lb3
                    if (r9 == 0) goto Lb3
                    int r0 = r9.length
                    r1 = 0
                    r6 = 0
                    if (r0 <= 0) goto L77
                    r4 = r9[r1]
                    boolean r0 = r4 instanceof android.content.Intent
                    if (r0 == 0) goto L77
                    android.content.Intent r4 = (android.content.Intent) r4
                L11:
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
                    int r0 = r9.length
                    r2 = 2
                    if (r0 <= r2) goto L29
                    r1 = r9[r2]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L29
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r0 = r1.intValue()
                    java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
                L29:
                    if (r4 == 0) goto Lb3
                    int r1 = r5.intValue()
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r1 = r1 & r0
                    if (r1 != 0) goto Lb3
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r8.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "intent = "
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = ", flags = "
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r3 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r3, r0)
                    int r1 = r7.LIZ
                    r0 = 1
                    if (r1 != r0) goto L93
                    int r2 = r5.intValue()
                    goto L79
                L77:
                    r4 = r6
                    goto L11
                L79:
                    X.0Hqi r1 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> L8c
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: java.lang.Exception -> L8c
                    android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> L8c
                    java.lang.String r0 = r4.resolveTypeIfNeeded(r0)     // Catch: java.lang.Exception -> L8c
                    android.content.pm.ResolveInfo r6 = r1.LJJJI(r2, r0, r4)     // Catch: java.lang.Exception -> L8c
                    return r6
                L8c:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager resolveIntent failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r3, r0, r1)
                    return r6
                L93:
                    if (r1 != r2) goto Lb3
                    int r2 = r5.intValue()
                    X.0Hqi r1 = X.C457880Hqh.LJI()     // Catch: java.lang.Exception -> Lac
                    android.content.Context r0 = com.bytedance.mira.Mira.LIZ     // Catch: java.lang.Exception -> Lac
                    android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Exception -> Lac
                    java.lang.String r0 = r4.resolveTypeIfNeeded(r0)     // Catch: java.lang.Exception -> Lac
                    android.content.pm.ResolveInfo r6 = r1.LJLJLLL(r2, r0, r4)     // Catch: java.lang.Exception -> Lac
                    return r6
                Lac:
                    r1 = move-exception
                    java.lang.String r0 = "PluginPackageManager resolveService failed."
                    com.bytedance.mira.log.MiraLogger.LIZIZ(r3, r0, r1)
                    return r6
                Lb3:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457820Hqb.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("resolveContentProvider", new AbstractC457690HqO(i) { // from class: X.0Hqe
            /* JADX WARN: Removed duplicated region for block: B:19:0x0075  */
            @Override // X.AbstractC457690HqO
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(java.lang.reflect.Method r5, java.lang.Object[] r6, java.lang.Object r7) {
                /*
                    r4 = this;
                    if (r7 != 0) goto L77
                    if (r6 == 0) goto L77
                    int r0 = r6.length
                    r1 = 0
                    if (r0 <= 0) goto L75
                    r2 = r6[r1]
                    boolean r0 = r2 instanceof java.lang.String
                    if (r0 == 0) goto L75
                    java.lang.String r2 = (java.lang.String) r2
                L10:
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
                    int r1 = r6.length
                    r0 = 1
                    if (r1 <= r0) goto L28
                    r1 = r6[r0]
                    boolean r0 = r1 instanceof java.lang.Number
                    if (r0 == 0) goto L28
                    java.lang.Number r1 = (java.lang.Number) r1
                    int r0 = r1.intValue()
                    java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                L28:
                    if (r2 == 0) goto L77
                    int r1 = r3.intValue()
                    r0 = 16777216(0x1000000, float:2.3509887E-38)
                    r1 = r1 & r0
                    if (r1 != 0) goto L77
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "MiraPackageManagerProxy >> "
                    r1.append(r0)
                    java.lang.String r0 = r5.getName()
                    r1.append(r0)
                    java.lang.String r0 = ", "
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    java.lang.String r0 = "name = "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = ", flags = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "mira/ppm"
                    com.bytedance.mira.log.MiraLogger.LIZJ(r0, r1)
                    int r0 = r3.intValue()
                    android.content.pm.ProviderInfo r0 = X.C457880Hqh.LJIIL(r0, r2)
                    return r0
                L75:
                    r2 = 0
                    goto L10
                L77:
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C457850Hqe.LIZ(java.lang.reflect.Method, java.lang.Object[], java.lang.Object):java.lang.Object");
            }
        });
        map.put("getInstallerPackageName", new AbstractC457690HqO(i) { // from class: X.0HqY
            @Override // X.AbstractC457690HqO
            public final void LIZIZ(Object obj, Method method, Object[] objArr) {
                if (objArr != null && objArr.length > 0 && (objArr[0] instanceof String)) {
                    String packageName = Mira.LIZ.getPackageName();
                    String str = (String) objArr[0];
                    if (C457880Hqh.LJIIIIZZ(str)) {
                        objArr[0] = packageName;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MiraPackageManagerProxy << ");
                        sb.append(method.getName());
                        sb.append(", ");
                        sb.append(String.format(" replace pluginPkgName[%s] >>> hostPkgName[%s]", str, packageName));
                        MiraLogger.LJ("mira/ppm", StringBuilderCache.release(sb));
                    }
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab A[PHI: r10
      0x00ab: PHI (r10v2 int) = (r10v1 int), (r10v7 int), (r10v7 int) binds: [B:51:0x00aa, B:23:0x0049, B:24:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b7 A[PHI: r2 r9 r10 r11
      0x00b7: PHI (r2v7 java.lang.Long) = (r2v5 java.lang.Long), (r2v8 java.lang.Long) binds: [B:84:0x011f, B:55:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r9v6 java.lang.String) = (r9v3 java.lang.String), (r9v7 java.lang.String) binds: [B:84:0x011f, B:55:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r10v5 int) = (r10v4 int), (r10v6 int) binds: [B:84:0x011f, B:55:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v3 java.lang.String) binds: [B:84:0x011f, B:55:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0107  */
    @Override // com.bytedance.mira.hook.proxy.AbsObjectProxy, java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.reflect.Method r14, java.lang.Object[] r15) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457800HqZ.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}
