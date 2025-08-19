package X;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.mira.pm.ReceiverInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0Hr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458110Hr4 {
    public static final C458110Hr4 LJII = new C458110Hr4();
    public final HashMap LIZ = new HashMap();
    public final C458130Hr6 LIZIZ = new AbstractC458140Hr7() { // from class: X.0Hr6
        public static PackageParser.ActivityIntentInfo[] LJIL(int i) {
            return new PackageParser.ActivityIntentInfo[i];
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ IntentFilter[] LJ(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ PackageParser.IntentInfo[] LJIILIIL(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentName LJIILJJIL(PackageParser.Component component) {
            return LJJ((PackageParser.Activity) component);
        }

        public static ComponentName LJJ(PackageParser.Activity activity) {
            return new ComponentName(activity.info.packageName, activity.info.name);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZIZ(IntentFilter intentFilter, List list) {
            return LJIJI((PackageParser.ActivityIntentInfo) intentFilter, list);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZLLL(String str, IntentFilter intentFilter) {
            return LJIJJLI(str, (PackageParser.ActivityIntentInfo) intentFilter);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentInfo LJIIJ(ResolveInfo resolveInfo, PackageParser.IntentInfo intentInfo) {
            return LJIJJ(resolveInfo, (PackageParser.ActivityIntentInfo) intentInfo);
        }

        public static ComponentInfo LJIJJ(ResolveInfo resolveInfo, PackageParser.ActivityIntentInfo activityIntentInfo) {
            ActivityInfo activityInfoLIZIZ = C458120Hr5.LIZIZ(activityIntentInfo.activity, 0);
            resolveInfo.activityInfo = activityInfoLIZIZ;
            return activityInfoLIZIZ;
        }

        public static boolean LJIJJLI(String str, PackageParser.ActivityIntentInfo activityIntentInfo) {
            return TextUtils.equals(str, activityIntentInfo.activity.info.packageName);
        }

        public static boolean LJIJI(PackageParser.ActivityIntentInfo activityIntentInfo, List list) {
            ArrayList arrayList = (ArrayList) list;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ActivityInfo activityInfo = ((ResolveInfo) arrayList.get(size)).activityInfo;
                if (activityInfo.name == activityIntentInfo.activity.info.name && activityInfo.packageName == activityIntentInfo.activity.info.packageName) {
                    return false;
                }
            }
            return true;
        }
    };
    public final C458200HrD LIZJ = new AbstractC458140Hr7() { // from class: X.0HrD
        public static PackageParser.ServiceIntentInfo[] LJIL(int i) {
            return new PackageParser.ServiceIntentInfo[i];
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ IntentFilter[] LJ(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ PackageParser.IntentInfo[] LJIILIIL(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentName LJIILJJIL(PackageParser.Component component) {
            return LJJ((PackageParser.Service) component);
        }

        public static ComponentName LJJ(PackageParser.Service service) {
            return new ComponentName(service.info.packageName, service.info.name);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZIZ(IntentFilter intentFilter, List list) {
            return LJIJI((PackageParser.ServiceIntentInfo) intentFilter, list);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZLLL(String str, IntentFilter intentFilter) {
            return LJIJJLI(str, (PackageParser.ServiceIntentInfo) intentFilter);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentInfo LJIIJ(ResolveInfo resolveInfo, PackageParser.IntentInfo intentInfo) {
            return LJIJJ(resolveInfo, (PackageParser.ServiceIntentInfo) intentInfo);
        }

        public static ComponentInfo LJIJJ(ResolveInfo resolveInfo, PackageParser.ServiceIntentInfo serviceIntentInfo) {
            ServiceInfo serviceInfoLJI = C458120Hr5.LJI(serviceIntentInfo.service, 0);
            resolveInfo.serviceInfo = serviceInfoLJI;
            return serviceInfoLJI;
        }

        public static boolean LJIJJLI(String str, PackageParser.ServiceIntentInfo serviceIntentInfo) {
            return TextUtils.equals(str, serviceIntentInfo.service.info.packageName);
        }

        public static boolean LJIJI(PackageParser.ServiceIntentInfo serviceIntentInfo, List list) {
            ArrayList arrayList = (ArrayList) list;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ServiceInfo serviceInfo = ((ResolveInfo) arrayList.get(size)).serviceInfo;
                if (serviceInfo.name == serviceIntentInfo.service.info.name && serviceInfo.packageName == serviceIntentInfo.service.info.packageName) {
                    return false;
                }
            }
            return true;
        }
    };
    public final C458130Hr6 LIZLLL = new AbstractC458140Hr7() { // from class: X.0Hr6
        public static PackageParser.ActivityIntentInfo[] LJIL(int i) {
            return new PackageParser.ActivityIntentInfo[i];
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ IntentFilter[] LJ(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ PackageParser.IntentInfo[] LJIILIIL(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentName LJIILJJIL(PackageParser.Component component) {
            return LJJ((PackageParser.Activity) component);
        }

        public static ComponentName LJJ(PackageParser.Activity activity) {
            return new ComponentName(activity.info.packageName, activity.info.name);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZIZ(IntentFilter intentFilter, List list) {
            return LJIJI((PackageParser.ActivityIntentInfo) intentFilter, list);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZLLL(String str, IntentFilter intentFilter) {
            return LJIJJLI(str, (PackageParser.ActivityIntentInfo) intentFilter);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentInfo LJIIJ(ResolveInfo resolveInfo, PackageParser.IntentInfo intentInfo) {
            return LJIJJ(resolveInfo, (PackageParser.ActivityIntentInfo) intentInfo);
        }

        public static ComponentInfo LJIJJ(ResolveInfo resolveInfo, PackageParser.ActivityIntentInfo activityIntentInfo) {
            ActivityInfo activityInfoLIZIZ = C458120Hr5.LIZIZ(activityIntentInfo.activity, 0);
            resolveInfo.activityInfo = activityInfoLIZIZ;
            return activityInfoLIZIZ;
        }

        public static boolean LJIJJLI(String str, PackageParser.ActivityIntentInfo activityIntentInfo) {
            return TextUtils.equals(str, activityIntentInfo.activity.info.packageName);
        }

        public static boolean LJIJI(PackageParser.ActivityIntentInfo activityIntentInfo, List list) {
            ArrayList arrayList = (ArrayList) list;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ActivityInfo activityInfo = ((ResolveInfo) arrayList.get(size)).activityInfo;
                if (activityInfo.name == activityIntentInfo.activity.info.name && activityInfo.packageName == activityIntentInfo.activity.info.packageName) {
                    return false;
                }
            }
            return true;
        }
    };
    public final C458210HrE LJ = new AbstractC458140Hr7() { // from class: X.0HrE
        public static PackageParser.ProviderIntentInfo[] LJIL(int i) {
            return new PackageParser.ProviderIntentInfo[i];
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ IntentFilter[] LJ(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ PackageParser.IntentInfo[] LJIILIIL(int i) {
            return LJIL(i);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentName LJIILJJIL(PackageParser.Component component) {
            return LJJ((PackageParser.Provider) component);
        }

        public static ComponentName LJJ(PackageParser.Provider provider) {
            return new ComponentName(provider.info.packageName, provider.info.name);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZIZ(IntentFilter intentFilter, List list) {
            return LJIJI((PackageParser.ProviderIntentInfo) intentFilter, list);
        }

        @Override // X.AbstractC458180HrB
        public final /* bridge */ /* synthetic */ boolean LIZLLL(String str, IntentFilter intentFilter) {
            return LJIJJLI(str, (PackageParser.ProviderIntentInfo) intentFilter);
        }

        @Override // X.AbstractC458140Hr7
        public final /* bridge */ /* synthetic */ ComponentInfo LJIIJ(ResolveInfo resolveInfo, PackageParser.IntentInfo intentInfo) {
            return LJIJJ(resolveInfo, (PackageParser.ProviderIntentInfo) intentInfo);
        }

        public static ComponentInfo LJIJJ(ResolveInfo resolveInfo, PackageParser.ProviderIntentInfo providerIntentInfo) {
            ProviderInfo providerInfoLJFF = C458120Hr5.LJFF(providerIntentInfo.provider, 0);
            resolveInfo.providerInfo = providerInfoLJFF;
            return providerInfoLJFF;
        }

        public static boolean LJIJJLI(String str, PackageParser.ProviderIntentInfo providerIntentInfo) {
            return TextUtils.equals(str, providerIntentInfo.provider.info.packageName);
        }

        public static boolean LJIJI(PackageParser.ProviderIntentInfo providerIntentInfo, List list) {
            ArrayList arrayList = (ArrayList) list;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ProviderInfo providerInfo = ((ResolveInfo) arrayList.get(size)).providerInfo;
                if (providerInfo.name == providerIntentInfo.provider.info.name && providerInfo.packageName == providerIntentInfo.provider.info.packageName) {
                    return false;
                }
            }
            return true;
        }
    };
    public final boolean LJFF;
    public final boolean LJI;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Hr6] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0HrD] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Hr6] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0HrE] */
    public C458110Hr4() {
        boolean z;
        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
        if (c458800HsB != null && c458800HsB.LJJIJIL) {
            z = true;
        } else {
            z = false;
        }
        this.LJFF = z;
        this.LJI = C440040H7f.LIZJ(Mira.LIZ);
    }

    public static ApplicationInfo LIZJ(PackageParser.Package r2) {
        ApplicationInfo applicationInfo = new ApplicationInfo(r2.applicationInfo);
        applicationInfo.metaData = r2.mAppMetaData;
        return applicationInfo;
    }

    public static PackageParser.Package LJIIL(String str) {
        return new PackageParser().parsePackage(new File(str), 0);
    }

    public static boolean LIZIZ(PackageParser.Package r2) {
        if (r2 != null && r2.packageName != null && r2.mVersionCode != 0 && r2.mVersionName != null && r2.applicationInfo != null && r2.activities != null && r2.services != null && r2.receivers != null && r2.providers != null && r2.permissions != null && r2.requestedPermissions != null && TextUtils.equals(r2.packageName, r2.applicationInfo.packageName)) {
            return false;
        }
        return true;
    }

    public final List LJIIIZ(String str) {
        ArrayList arrayList;
        boolean z;
        synchronized (this.LIZ) {
            PackageParser.Package r0 = (PackageParser.Package) this.LIZ.get(str);
            if (r0 != null && (arrayList = r0.receivers) != null && arrayList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PackageParser.Activity activity = (PackageParser.Activity) it.next();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = activity.intents.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(new IntentFilter((IntentFilter) it2.next()));
                    }
                    if (activity.info != null && activity.info.exported) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList2.add(new ReceiverInfo(activity.className, arrayList3, z));
                }
                return arrayList2;
            }
            return Collections.EMPTY_LIST;
        }
    }

    public final void LIZ(PackageParser.Package r6) {
        synchronized (this.LIZ) {
            ArrayList arrayList = r6.activities;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    PackageParser.Component component = (PackageParser.Activity) it.next();
                    if (component != null) {
                        LJIIIZ(component, "activity");
                    }
                }
            }
            ArrayList arrayList2 = r6.receivers;
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    PackageParser.Component component2 = (PackageParser.Activity) it2.next();
                    if (component2 != null) {
                        LJIIIZ(component2, "receiver");
                    }
                }
            }
            ArrayList arrayList3 = r6.services;
            if (arrayList3 != null && arrayList3.size() > 0) {
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    PackageParser.Component component3 = (PackageParser.Service) it3.next();
                    if (component3 != null) {
                        LJIIIZ(component3, "service");
                    }
                }
            }
            ArrayList arrayList4 = r6.providers;
            if (arrayList4 != null && arrayList4.size() > 0) {
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    PackageParser.Component component4 = (PackageParser.Provider) it4.next();
                    if (component4 != null) {
                        LJIIIZ(component4, "provider");
                    }
                }
            }
            this.LIZ.put(r6.packageName, r6);
        }
    }

    public final void LJIILL(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.LIZ) {
            PackageParser.Package r4 = (PackageParser.Package) this.LIZ.get(str);
            if (r4 != null) {
                ArrayList arrayList = r4.activities;
                if (arrayList != null && arrayList.size() > 0) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        PackageParser.Component component = (PackageParser.Activity) it.next();
                        if (component != null) {
                            LJIJ(component);
                        }
                    }
                }
                ArrayList arrayList2 = r4.receivers;
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        PackageParser.Component component2 = (PackageParser.Activity) it2.next();
                        if (component2 != null) {
                            LJIJ(component2);
                        }
                    }
                }
                ArrayList arrayList3 = r4.services;
                if (arrayList3 != null && arrayList3.size() > 0) {
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        PackageParser.Component component3 = (PackageParser.Service) it3.next();
                        if (component3 != null) {
                            LJIJ(component3);
                        }
                    }
                }
                ArrayList arrayList4 = r4.providers;
                if (arrayList4 != null && arrayList4.size() > 0) {
                    Iterator it4 = arrayList4.iterator();
                    while (it4.hasNext()) {
                        PackageParser.Component component4 = (PackageParser.Provider) it4.next();
                        if (component4 != null) {
                            LJIJ(component4);
                        }
                    }
                }
                this.LIZ.remove(str);
            }
        }
    }

    public final PackageInfo LJFF(String str, int i) {
        synchronized (this.LIZ) {
            PackageParser.Package r0 = (PackageParser.Package) this.LIZ.get(str);
            if (r0 != null) {
                return C458120Hr5.LIZLLL(r0, i);
            }
            return null;
        }
    }

    public static String LJIIJ(ApplicationInfo applicationInfo, Plugin plugin) {
        try {
            C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
            if (c458800HsB != null && c458800HsB.LJJIIZI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(plugin.a);
                sb.append("_");
                sb.append(C458990HsU.LIZJ().LJ(plugin.c, plugin.a));
                return StringBuilderCache.release(sb);
            }
            return applicationInfo.metaData.getString("sld_release_build", "empty");
        } catch (Throwable th) {
            return String.valueOf(th);
        }
    }

    public final ActivityInfo LIZLLL(ComponentName componentName, int i) {
        synchronized (this.LIZ) {
            PackageParser.Activity activityLJIIJJI = LJIIJJI(componentName);
            if (activityLJIIJJI == null) {
                activityLJIIJJI = (PackageParser.Activity) LJIIL(componentName);
            }
            if (activityLJIIJJI != null) {
                return C458120Hr5.LIZIZ(activityLJIIJJI, i);
            }
            return null;
        }
    }

    public final ProviderInfo LJI(ComponentName componentName, int i) {
        synchronized (this.LIZ) {
            PackageParser.Provider providerLJIIJJI = LJIIJJI(componentName);
            if (providerLJIIJJI == null) {
                providerLJIIJJI = (PackageParser.Provider) LJIIL(componentName);
            }
            if (providerLJIIJJI != null) {
                return C458120Hr5.LJFF(providerLJIIJJI, i);
            }
            return null;
        }
    }

    public final ActivityInfo LJIIIIZZ(ComponentName componentName, int i) {
        synchronized (this.LIZ) {
            PackageParser.Activity activityLJIIJJI = LJIIJJI(componentName);
            if (activityLJIIJJI == null) {
                activityLJIIJJI = (PackageParser.Activity) LJIIL(componentName);
            }
            if (activityLJIIJJI != null) {
                return C458120Hr5.LIZIZ(activityLJIIJJI, i);
            }
            return null;
        }
    }

    public final ServiceInfo LJIIJJI(ComponentName componentName, int i) {
        synchronized (this.LIZ) {
            PackageParser.Service serviceLJIIJJI = LJIIJJI(componentName);
            if (serviceLJIIJJI == null) {
                serviceLJIIJJI = (PackageParser.Service) LJIIL(componentName);
            }
            if (serviceLJIIJJI != null) {
                return C458120Hr5.LJI(serviceLJIIJJI, i);
            }
            return null;
        }
    }

    public final ApplicationInfo LJ(String str, int i) {
        synchronized (this.LIZ) {
            PackageParser.Package r0 = (PackageParser.Package) this.LIZ.get(str);
            if (r0 != null) {
                return C458120Hr5.LIZJ(r0, i);
            }
            if ((i & 128) != 0) {
                ApplicationInfo applicationInfo = new ApplicationInfo(Mira.LIZ.getApplicationInfo());
                if (applicationInfo.metaData == null) {
                    applicationInfo.metaData = new Bundle();
                }
                for (PackageParser.Package r2 : this.LIZ.values()) {
                    if (C458010Hqu.LIZIZ().LJFF(str) && r2.mAppMetaData != null && !r2.mAppMetaData.isEmpty()) {
                        applicationInfo.metaData.putAll(r2.mAppMetaData);
                    }
                }
                return applicationInfo;
            }
            return null;
        }
    }

    public final ProviderInfo LJIILLIIL(int i, String str) {
        synchronized (this.LIZ) {
            Iterator it = this.LIZ.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((PackageParser.Package) it.next()).providers;
                if (arrayList != null && arrayList.size() > 0) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ProviderInfo providerInfoLJFF = C458120Hr5.LJFF((PackageParser.Provider) it2.next(), i);
                        if (providerInfoLJFF != null && TextUtils.equals(str, providerInfoLJFF.authority)) {
                            return providerInfoLJFF;
                        }
                    }
                }
            }
            return null;
        }
    }

    public final List LJII(int i, String str, String str2) {
        ArrayList arrayList;
        synchronized (this.LIZ) {
            PackageParser.Package r0 = (PackageParser.Package) this.LIZ.get(str);
            if (r0 != null && (arrayList = r0.providers) != null && arrayList.size() > 0) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ProviderInfo providerInfoLJFF = C458120Hr5.LJFF((PackageParser.Provider) it.next(), i);
                    if (providerInfoLJFF != null && (TextUtils.isEmpty(str2) || TextUtils.equals(str2, providerInfoLJFF.processName))) {
                        arrayList2.add(providerInfoLJFF);
                    }
                }
                return arrayList2;
            }
            return Collections.EMPTY_LIST;
        }
    }

    public final List LJIILIIL(int i, String str, Intent intent) {
        PackageParser.Package r0;
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ActivityInfo activityInfoLIZLLL = LIZLLL(component, i);
            if (activityInfoLIZLLL != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.activityInfo = activityInfoLIZLLL;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.LIZ) {
            String str2 = intent.getPackage();
            if (!TextUtils.isEmpty(str2) && (r0 = (PackageParser.Package) this.LIZ.get(str2)) != null) {
                return LJIIZILJ(intent, str, r0.activities, i);
            }
            return LJIILLIIL(i, str, intent);
        }
    }

    public final List LJIILJJIL(int i, String str, Intent intent) {
        PackageParser.Package r0;
        ComponentName component = intent.getComponent();
        if (component == null && intent.getSelector() != null) {
            intent = intent.getSelector();
            component = intent.getComponent();
        }
        if (component != null) {
            ArrayList arrayList = new ArrayList(1);
            ServiceInfo serviceInfoLJIIJJI = LJIIJJI(component, i);
            if (serviceInfoLJIIJJI != null) {
                ResolveInfo resolveInfo = new ResolveInfo();
                resolveInfo.serviceInfo = serviceInfoLJIIJJI;
                arrayList.add(resolveInfo);
            }
            return arrayList;
        }
        synchronized (this.LIZ) {
            String str2 = intent.getPackage();
            if (!TextUtils.isEmpty(str2) && (r0 = (PackageParser.Package) this.LIZ.get(str2)) != null) {
                return LJIIZILJ(intent, str, r0.services, i);
            }
            return LJIILLIIL(i, str, intent);
        }
    }
}
