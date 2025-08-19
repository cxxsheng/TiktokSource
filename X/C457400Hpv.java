package X;

import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: X.0Hpv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457400Hpv {
    public int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public C457430Hpy LJ;
    public final List<String> LJFF = new ArrayList();
    public final List<String> LJI = new ArrayList();
    public final TreeMap<String, ActivityInfo> LJII = new TreeMap<>();
    public final TreeMap<String, ServiceInfo> LJIIIIZZ = new TreeMap<>();
    public final TreeMap<String, ActivityInfo> LJIIIZ = new TreeMap<>();
    public final TreeMap<String, ProviderInfo> LJIIJ = new TreeMap<>();
    public final HashMap<String, ActivityInfo> LJIIJJI = new HashMap<>();
    public final HashMap<String, ArrayList<ServiceInfo>> LJIIL = new HashMap<>();
    public final HashMap<String, ArrayList<ActivityInfo>> LJIILIIL = new HashMap<>();
    public final HashMap<String, ArrayList<ProviderInfo>> LJIILJJIL = new HashMap<>();
    public final Map<String, ServiceInfo> LJIILL = new HashMap();

    public final synchronized void LJIIL() {
        this.LIZ = 0;
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJI).clear();
        this.LJIIJJI.clear();
        this.LJIIL.clear();
        this.LJIILJJIL.clear();
        this.LJIILIIL.clear();
        this.LJ = null;
    }

    public final synchronized void LJIIIZ(ActivityInfo activityInfo) {
        if (this.LJIIJJI.get(activityInfo.name) != null) {
            this.LJIIJJI.remove(activityInfo.name);
        }
    }

    public final synchronized boolean LJI(ActivityInfo activityInfo) {
        HashMap<String, ActivityInfo> map = this.LJIIJJI;
        if (map == null) {
            return false;
        }
        for (ActivityInfo activityInfo2 : map.values()) {
            if (activityInfo2 != null && TextUtils.equals(activityInfo2.packageName, activityInfo.packageName) && TextUtils.equals(activityInfo2.name, activityInfo.name)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized boolean LJII(ServiceInfo serviceInfo) {
        HashMap<String, ArrayList<ServiceInfo>> map = this.LJIIL;
        if (map == null) {
            return false;
        }
        for (ArrayList<ServiceInfo> arrayList : map.values()) {
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ServiceInfo serviceInfo2 = arrayList.get(i);
                    if (serviceInfo2 != null && TextUtils.equals(serviceInfo2.packageName, serviceInfo.packageName) && TextUtils.equals(serviceInfo2.name, serviceInfo.name)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public C457400Hpv(String str) {
        this.LIZIZ = str;
        this.LIZLLL = TextUtils.equals(str, Mira.LIZ.getApplicationInfo().processName);
        if (str.matches(".+:plugin[0-9]+")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("p");
            sb.append(str.substring(str.lastIndexOf(":plugin") + 7));
            this.LIZJ = StringBuilderCache.release(sb);
            return;
        }
        this.LIZJ = "p0";
    }

    public final synchronized ProviderInfo LJIILJJIL(ProviderInfo providerInfo) {
        if (providerInfo != null) {
            if (!TextUtils.isEmpty(providerInfo.packageName) && !TextUtils.isEmpty(providerInfo.name)) {
                ProviderInfo providerInfo2 = this.LJIIJ.get(providerInfo.name);
                if (providerInfo2 != null) {
                    LIZIZ(providerInfo2, providerInfo);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessRecord selectStubProvider from self mStubProviders, ");
                    sb.append(providerInfo);
                    sb.append(" <<< ");
                    sb.append(providerInfo2);
                    MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb));
                    return providerInfo2;
                }
                for (ProviderInfo providerInfo3 : this.LJIIJ.values()) {
                    if (providerInfo3.name.matches("com.bytedance.mira.stub.[_a-zA-Z0-9]+.StubContentProvider")) {
                        LIZIZ(providerInfo3, providerInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ProcessRecord selectStubProvider from match mStubProviders, ");
                        sb2.append(providerInfo);
                        sb2.append(" <<< ");
                        sb2.append(providerInfo3);
                        MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb2));
                        return providerInfo3;
                    }
                }
                MiraLogger.LJ("mira/pam", "ProcessRecord selectStubProvider null");
                return null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ProcessRecord selectStubProvider, targetInfo illegal, ");
        sb3.append(providerInfo);
        MiraLogger.LJ("mira/pam", StringBuilderCache.release(sb3));
        return null;
    }

    public final synchronized ActivityInfo LJIILL(ActivityInfo activityInfo) {
        if (activityInfo != null) {
            if (!TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                ActivityInfo activityInfo2 = this.LJIIIZ.get(activityInfo.name);
                if (activityInfo2 != null) {
                    LIZJ(activityInfo2, activityInfo);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessRecord selectStubReceiver from self mStubReceivers, ");
                    sb.append(activityInfo);
                    sb.append(" <<< ");
                    sb.append(activityInfo2);
                    MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb));
                    return activityInfo2;
                }
                for (ActivityInfo activityInfo3 : this.LJII.values()) {
                    if (activityInfo3.name.matches("com.bytedance.mira.stub.[_a-zA-Z0-9]+.StubReceiver")) {
                        LIZJ(activityInfo3, activityInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ProcessRecord selectStubReceiver from match mStubReceivers, ");
                        sb2.append(activityInfo);
                        sb2.append(" <<< ");
                        sb2.append(activityInfo3);
                        MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb2));
                        return activityInfo3;
                    }
                }
                MiraLogger.LJ("mira/pam", "ProcessRecord selectStubReceiver null");
                return null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ProcessRecord selectStubReceiver, targetInfo illegal, ");
        sb3.append(activityInfo);
        MiraLogger.LJ("mira/pam", StringBuilderCache.release(sb3));
        return null;
    }

    public final synchronized ServiceInfo LJIILLIIL(ServiceInfo serviceInfo) {
        if (serviceInfo != null) {
            if (!TextUtils.isEmpty(serviceInfo.packageName) && !TextUtils.isEmpty(serviceInfo.name)) {
                if (((HashMap) this.LJIILL).containsKey(serviceInfo.name)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessRecord selectStubReceiver from mUsedServices, ");
                    sb.append(serviceInfo);
                    sb.append(" <<< ");
                    sb.append(((HashMap) this.LJIILL).get(serviceInfo.name));
                    MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb));
                    return (ServiceInfo) ((HashMap) this.LJIILL).get(serviceInfo.name);
                }
                for (ServiceInfo serviceInfo2 : this.LJIIIIZZ.values()) {
                    if (!this.LJIIL.containsKey(serviceInfo2.name)) {
                        LIZLLL(serviceInfo2, serviceInfo);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ProcessRecord selectStubReceiver from match mStubReceivers, ");
                        sb2.append(serviceInfo);
                        sb2.append(" <<< ");
                        sb2.append(serviceInfo2);
                        MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb2));
                        return serviceInfo2;
                    }
                }
                MiraLogger.LJ("mira/pam", "ProcessRecord selectStubReceiver null");
                return null;
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ProcessRecord selectStubService, targetInfo illegal, ");
        sb3.append(serviceInfo);
        MiraLogger.LJ("mira/pam", StringBuilderCache.release(sb3));
        return null;
    }

    public final synchronized ActivityInfo LJIILIIL(ActivityInfo activityInfo) {
        ActivityInfo activityInfo2;
        if (activityInfo != null) {
            if (!TextUtils.isEmpty(activityInfo.packageName) && !TextUtils.isEmpty(activityInfo.name)) {
                if (this.LJII.size() == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ProcessRecordreFill empty mStubActivities, process = ");
                    sb.append(this.LIZIZ);
                    MiraLogger.LJ("mira/pam", StringBuilderCache.release(sb));
                    LJIIIIZZ(this.LJII, this.LIZIZ);
                }
                ActivityInfo activityInfo3 = this.LJII.get(activityInfo.name);
                if (activityInfo3 != null) {
                    LIZ(activityInfo3, activityInfo);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ProcessRecord selectStubActivity from self mStubActivities, ");
                    sb2.append(activityInfo);
                    sb2.append(" <<< ");
                    sb2.append(activityInfo3);
                    MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb2));
                    return activityInfo3;
                }
                for (Map.Entry<String, ActivityInfo> entry : this.LJIIJJI.entrySet()) {
                    if (entry != null) {
                        ActivityInfo value = entry.getValue();
                        if (TextUtils.equals(value.packageName, activityInfo.packageName) && TextUtils.equals(value.name, activityInfo.name)) {
                            ActivityInfo activityInfo4 = this.LJII.get(entry.getKey());
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("ProcessRecord selectStubActivity from mRunningActivities, ");
                            sb3.append(activityInfo);
                            sb3.append(" <<< ");
                            sb3.append(activityInfo4);
                            MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb3));
                            return activityInfo4;
                        }
                    }
                }
                if (C458540Hrl.LIZLLL(activityInfo) && (activityInfo2 = this.LJII.get(String.format("com.bytedance.mira.stub.%s.StubTranslucentActivity", this.LIZJ))) != null) {
                    LIZ(activityInfo2, activityInfo);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ProcessRecord selectStubActivity from translucent, ");
                    sb4.append(activityInfo);
                    sb4.append(" <<< ");
                    sb4.append(activityInfo2);
                    MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb4));
                    return activityInfo2;
                }
                for (ActivityInfo activityInfo5 : this.LJII.values()) {
                    if (activityInfo5.name.matches("com.bytedance.mira.stub.[_a-zA-Z0-9]+.Stub[a-zA-Z]+Activity[0-9]+") && activityInfo5.launchMode == activityInfo.launchMode && LJFF(activityInfo5, activityInfo)) {
                        LIZ(activityInfo5, activityInfo);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("ProcessRecord selectStubActivity from match mStubActivities, ");
                        sb5.append(activityInfo);
                        sb5.append(" <<< ");
                        sb5.append(activityInfo5);
                        MiraLogger.LIZJ("mira/pam", StringBuilderCache.release(sb5));
                        return activityInfo5;
                    }
                }
                MiraLogger.LJ("mira/pam", "ProcessRecord selectStubActivity null");
                return null;
            }
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ProcessRecord selectStubActivity, targetInfo illegal, ");
        sb6.append(activityInfo);
        MiraLogger.LJ("mira/pam", StringBuilderCache.release(sb6));
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        if (android.text.TextUtils.equals(r2.name, r5.name) == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean LJFF(android.content.pm.ActivityInfo r4, android.content.pm.ActivityInfo r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.util.HashMap<java.lang.String, android.content.pm.ActivityInfo> r1 = r3.LJIIJJI     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = r4.name     // Catch: java.lang.Throwable -> L27
            java.lang.Object r2 = r1.get(r0)     // Catch: java.lang.Throwable -> L27
            android.content.pm.ActivityInfo r2 = (android.content.pm.ActivityInfo) r2     // Catch: java.lang.Throwable -> L27
            if (r2 == 0) goto L24
            java.lang.String r1 = r2.packageName     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = r5.packageName     // Catch: java.lang.Throwable -> L27
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L21
            java.lang.String r1 = r2.name     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = r5.name     // Catch: java.lang.Throwable -> L27
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L27
            if (r0 != 0) goto L24
        L21:
            monitor-exit(r3)
            r0 = 0
            return r0
        L24:
            monitor-exit(r3)
            r0 = 1
            return r0
        L27:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457400Hpv.LJFF(android.content.pm.ActivityInfo, android.content.pm.ActivityInfo):boolean");
    }

    public static void LJIIIIZZ(TreeMap treeMap, String str) {
        Intent intent = new Intent();
        intent.setAction("com.intent.action.ACTION_STUB_PLUGIN");
        intent.addCategory("com.intent.category.PLUGIN_DEFAULT");
        intent.setPackage(Mira.LIZ.getPackageName());
        List<ResolveInfo> listQueryIntentActivities = Mira.LIZ.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities != null && listQueryIntentActivities.size() > 0) {
            Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo.processName.equals(str)) {
                    treeMap.put(activityInfo.name, activityInfo);
                }
            }
        }
    }

    public final synchronized void LIZ(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        if (!((ArrayList) this.LJI).contains(activityInfo2.packageName)) {
            ((ArrayList) this.LJI).add(activityInfo2.packageName);
        }
        if (!((ArrayList) this.LJFF).contains(activityInfo2.processName)) {
            ((ArrayList) this.LJFF).add(activityInfo2.processName);
        }
        if (this.LJIIJJI.get(activityInfo.name) == null) {
            this.LJIIJJI.put(activityInfo.name, activityInfo2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r4.add(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZIZ(android.content.pm.ProviderInfo r6, android.content.pm.ProviderInfo r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L16
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            r1.add(r0)     // Catch: java.lang.Throwable -> L6d
        L16:
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L2b
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            r1.add(r0)     // Catch: java.lang.Throwable -> L6d
        L2b:
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ProviderInfo>> r1 = r5.LJIILJJIL     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = r1.get(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Throwable -> L6d
            if (r4 != 0) goto L43
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6d
            r4.<init>()     // Catch: java.lang.Throwable -> L6d
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ProviderInfo>> r1 = r5.LJIILJJIL     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r6.name     // Catch: java.lang.Throwable -> L6d
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L6d
        L43:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L6d
        L47:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L68
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L6d
            android.content.pm.ProviderInfo r2 = (android.content.pm.ProviderInfo) r2     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = r2.packageName     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L47
            java.lang.String r1 = r2.name     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L6d
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L47
            goto L6b
        L68:
            r4.add(r7)     // Catch: java.lang.Throwable -> L6d
        L6b:
            monitor-exit(r5)
            return
        L6d:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457400Hpv.LIZIZ(android.content.pm.ProviderInfo, android.content.pm.ProviderInfo):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r4.add(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(android.content.pm.ActivityInfo r6, android.content.pm.ActivityInfo r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L16
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            r1.add(r0)     // Catch: java.lang.Throwable -> L6d
        L16:
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L2b
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L6d
            r1.add(r0)     // Catch: java.lang.Throwable -> L6d
        L2b:
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ActivityInfo>> r1 = r5.LJIILIIL     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r6.name     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r4 = r1.get(r0)     // Catch: java.lang.Throwable -> L6d
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Throwable -> L6d
            if (r4 != 0) goto L43
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6d
            r4.<init>()     // Catch: java.lang.Throwable -> L6d
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ActivityInfo>> r1 = r5.LJIILIIL     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r6.name     // Catch: java.lang.Throwable -> L6d
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L6d
        L43:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L6d
        L47:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L68
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L6d
            android.content.pm.ActivityInfo r2 = (android.content.pm.ActivityInfo) r2     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = r2.packageName     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L6d
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L47
            java.lang.String r1 = r2.name     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L6d
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L47
            goto L6b
        L68:
            r4.add(r7)     // Catch: java.lang.Throwable -> L6d
        L6b:
            monitor-exit(r5)
            return
        L6d:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457400Hpv.LIZJ(android.content.pm.ActivityInfo, android.content.pm.ActivityInfo):void");
    }

    public final synchronized boolean LJ(ComponentInfo componentInfo, C457390Hpu c457390Hpu) {
        if (componentInfo != null) {
            if (!TextUtils.isEmpty(componentInfo.processName) && c457390Hpu != null) {
                if (((ArrayList) this.LJI).isEmpty() && ((ArrayList) this.LJFF).isEmpty()) {
                    if (!this.LIZLLL) {
                        return true;
                    }
                    return c457390Hpu.LIZJ(this.LIZIZ, componentInfo.processName);
                }
                if (((ArrayList) this.LJI).contains(componentInfo.packageName) && ((ArrayList) this.LJFF).contains(componentInfo.processName)) {
                    return true;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(componentInfo.processName);
                arrayList.addAll(this.LJFF);
                if (!c457390Hpu.LIZIZ(arrayList)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final synchronized void LJIIJ(ActivityInfo activityInfo, ActivityInfo activityInfo2) {
        ArrayList<ActivityInfo> arrayList = this.LJIILIIL.get(activityInfo.name);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Iterator<ActivityInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    ActivityInfo next = it.next();
                    if (TextUtils.equals(next.packageName, activityInfo2.packageName) && TextUtils.equals(next.name, activityInfo2.name)) {
                        it.remove();
                    }
                }
            }
            if (arrayList.size() == 0) {
                this.LJIILIIL.remove(activityInfo.name);
            }
        }
    }

    public final synchronized void LJIIJJI(ServiceInfo serviceInfo, ServiceInfo serviceInfo2) {
        ArrayList<ServiceInfo> arrayList = this.LJIIL.get(serviceInfo.name);
        if (arrayList != null) {
            if (arrayList.size() > 0) {
                Iterator<ServiceInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    ServiceInfo next = it.next();
                    if (TextUtils.equals(next.packageName, serviceInfo2.packageName) && TextUtils.equals(next.name, serviceInfo2.name)) {
                        it.remove();
                    }
                }
            }
            if (arrayList.size() == 0) {
                this.LJIIL.remove(serviceInfo.name);
            }
        }
        if (((HashMap) this.LJIILL).containsKey(serviceInfo2.name)) {
            ((HashMap) this.LJIILL).remove(serviceInfo2.name);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        r4.add(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(android.content.pm.ServiceInfo r6, android.content.pm.ServiceInfo r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L82
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L16
            java.util.List<java.lang.String> r1 = r5.LJI     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L82
            r1.add(r0)     // Catch: java.lang.Throwable -> L82
        L16:
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L82
            boolean r0 = r1.contains(r0)     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L2b
            java.util.List<java.lang.String> r1 = r5.LJFF     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.processName     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r1 = (java.util.ArrayList) r1     // Catch: java.lang.Throwable -> L82
            r1.add(r0)     // Catch: java.lang.Throwable -> L82
        L2b:
            java.util.Map<java.lang.String, android.content.pm.ServiceInfo> r1 = r5.LJIILL     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L82
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L82
            boolean r0 = r1.containsKey(r0)     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L40
            java.util.Map<java.lang.String, android.content.pm.ServiceInfo> r1 = r5.LJIILL     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L82
            java.util.HashMap r1 = (java.util.HashMap) r1     // Catch: java.lang.Throwable -> L82
            r1.put(r0, r6)     // Catch: java.lang.Throwable -> L82
        L40:
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ServiceInfo>> r1 = r5.LJIIL     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r6.name     // Catch: java.lang.Throwable -> L82
            java.lang.Object r4 = r1.get(r0)     // Catch: java.lang.Throwable -> L82
            java.util.ArrayList r4 = (java.util.ArrayList) r4     // Catch: java.lang.Throwable -> L82
            if (r4 != 0) goto L58
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L82
            r4.<init>()     // Catch: java.lang.Throwable -> L82
            java.util.HashMap<java.lang.String, java.util.ArrayList<android.content.pm.ServiceInfo>> r1 = r5.LJIIL     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r6.name     // Catch: java.lang.Throwable -> L82
            r1.put(r0, r4)     // Catch: java.lang.Throwable -> L82
        L58:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L82
        L5c:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L7d
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L82
            android.content.pm.ServiceInfo r2 = (android.content.pm.ServiceInfo) r2     // Catch: java.lang.Throwable -> L82
            java.lang.String r1 = r2.packageName     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.packageName     // Catch: java.lang.Throwable -> L82
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L5c
            java.lang.String r1 = r2.name     // Catch: java.lang.Throwable -> L82
            java.lang.String r0 = r7.name     // Catch: java.lang.Throwable -> L82
            boolean r0 = android.text.TextUtils.equals(r1, r0)     // Catch: java.lang.Throwable -> L82
            if (r0 == 0) goto L5c
            goto L80
        L7d:
            r4.add(r7)     // Catch: java.lang.Throwable -> L82
        L80:
            monitor-exit(r5)
            return
        L82:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457400Hpv.LIZLLL(android.content.pm.ServiceInfo, android.content.pm.ServiceInfo):void");
    }
}
