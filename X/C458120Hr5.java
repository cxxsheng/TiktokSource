package X;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageParser;
import android.content.pm.PermissionInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.helper.NativeLibHelper;
import com.bytedance.mira.plugin.Plugin;
import java.io.File;

/* renamed from: X.0Hr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458120Hr5 {
    public static void LIZ(ComponentInfo componentInfo) {
        String str = componentInfo.processName;
        if (str == null || str.length() <= 0) {
            componentInfo.processName = componentInfo.applicationInfo.processName;
        }
    }

    public static ActivityInfo LIZIZ(PackageParser.Activity activity, int i) {
        if (activity == null) {
            return null;
        }
        ActivityInfo activityInfo = new ActivityInfo(activity.info);
        if ((i & 128) != 0) {
            activityInfo.metaData = activity.metaData;
        }
        activityInfo.applicationInfo = LIZJ(activity.owner, i);
        LIZ(activityInfo);
        return activityInfo;
    }

    public static PermissionInfo LJ(PackageParser.Permission permission, int i) {
        if (permission == null) {
            return null;
        }
        if ((i & 128) == 0) {
            return permission.info;
        }
        PermissionInfo permissionInfo = new PermissionInfo(permission.info);
        permissionInfo.metaData = permission.metaData;
        return permissionInfo;
    }

    public static ServiceInfo LJI(PackageParser.Service service, int i) {
        if (service == null) {
            return null;
        }
        ServiceInfo serviceInfo = new ServiceInfo(service.info);
        if ((i & 128) != 0) {
            serviceInfo.metaData = service.metaData;
        }
        serviceInfo.applicationInfo = LIZJ(service.owner, i);
        LIZ(serviceInfo);
        return serviceInfo;
    }

    public static ProviderInfo LJFF(PackageParser.Provider provider, int i) {
        if (provider == null) {
            return null;
        }
        ProviderInfo providerInfo = new ProviderInfo(provider.info);
        if ((i & 128) != 0) {
            providerInfo.metaData = provider.metaData;
        }
        if ((i & 2048) == 0) {
            providerInfo.uriPermissionPatterns = null;
        }
        providerInfo.applicationInfo = LIZJ(provider.owner, i);
        LIZ(providerInfo);
        return providerInfo;
    }

    public static String LJII(String str, boolean z) {
        int length = str.length();
        boolean z2 = false;
        boolean z3 = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 'a' ? cCharAt < 'A' || cCharAt > 'Z' : cCharAt > 'z') {
                if (z3 || cCharAt < '0' || (cCharAt > '9' && cCharAt != '_')) {
                    if (cCharAt == '.') {
                        z2 = true;
                        z3 = true;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bad character '");
                        sb.append(cCharAt);
                        sb.append("'");
                        return StringBuilderCache.release(sb);
                    }
                }
            } else {
                z3 = false;
            }
        }
        if (!z2 && z) {
            return "must have at least one '.' separator";
        }
        return null;
    }

    public static PackageInfo LIZLLL(PackageParser.Package r9, int i) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        int length;
        int size;
        int size2;
        int size3;
        int size4;
        PackageInfo packageInfo = new PackageInfo();
        packageInfo.packageName = r9.packageName;
        packageInfo.versionCode = r9.mVersionCode;
        packageInfo.versionName = r9.mVersionName;
        packageInfo.applicationInfo = LIZJ(r9, i);
        if ((i & 1) != 0 && (size4 = r9.activities.size()) > 0) {
            int i2 = i & 512;
            if (i2 != 0) {
                packageInfo.activities = new ActivityInfo[size4];
            } else {
                int i3 = 0;
                for (int i4 = 0; i4 < size4; i4++) {
                    if (((PackageParser.Activity) r9.activities.get(i4)).info.enabled) {
                        i3++;
                    }
                }
                packageInfo.activities = new ActivityInfo[i3];
            }
            int i5 = 0;
            for (int i6 = 0; i6 < size4; i6++) {
                if (((PackageParser.Activity) r9.activities.get(i6)).info.enabled || i2 != 0) {
                    packageInfo.activities[i5] = LIZIZ((PackageParser.Activity) r9.activities.get(i6), i);
                    i5++;
                }
            }
        }
        if ((i & 2) != 0 && (size3 = r9.receivers.size()) > 0) {
            int i7 = i & 512;
            if (i7 != 0) {
                packageInfo.receivers = new ActivityInfo[size3];
            } else {
                int i8 = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    if (((PackageParser.Activity) r9.receivers.get(i9)).info.enabled) {
                        i8++;
                    }
                }
                packageInfo.receivers = new ActivityInfo[i8];
            }
            int i10 = 0;
            for (int i11 = 0; i11 < size3; i11++) {
                if (((PackageParser.Activity) r9.receivers.get(i11)).info.enabled || i7 != 0) {
                    packageInfo.receivers[i10] = LIZIZ((PackageParser.Activity) r9.receivers.get(i11), i);
                    i10++;
                }
            }
        }
        if ((i & 4) != 0 && (size2 = r9.services.size()) > 0) {
            int i12 = i & 512;
            if (i12 != 0) {
                packageInfo.services = new ServiceInfo[size2];
            } else {
                int i13 = 0;
                for (int i14 = 0; i14 < size2; i14++) {
                    if (((PackageParser.Service) r9.services.get(i14)).info.enabled) {
                        i13++;
                    }
                }
                packageInfo.services = new ServiceInfo[i13];
            }
            int i15 = 0;
            for (int i16 = 0; i16 < size2; i16++) {
                if (((PackageParser.Service) r9.services.get(i16)).info.enabled || i12 != 0) {
                    packageInfo.services[i15] = LJI((PackageParser.Service) r9.services.get(i16), i);
                    i15++;
                }
            }
        }
        if ((i & 8) != 0 && (size = r9.providers.size()) > 0) {
            int i17 = i & 512;
            if (i17 != 0) {
                packageInfo.providers = new ProviderInfo[size];
            } else {
                int i18 = 0;
                for (int i19 = 0; i19 < size; i19++) {
                    if (((PackageParser.Provider) r9.providers.get(i19)).info.enabled) {
                        i18++;
                    }
                }
                packageInfo.providers = new ProviderInfo[i18];
            }
            int i20 = 0;
            for (int i21 = 0; i21 < size; i21++) {
                if (((PackageParser.Provider) r9.providers.get(i21)).info.enabled || i17 != 0) {
                    packageInfo.providers[i20] = LJFF((PackageParser.Provider) r9.providers.get(i21), i);
                    i20++;
                }
            }
        }
        if ((i & 4096) != 0) {
            int size5 = r9.permissions.size();
            if (size5 > 0) {
                packageInfo.permissions = new PermissionInfo[size5];
                for (int i22 = 0; i22 < size5; i22++) {
                    packageInfo.permissions[i22] = LJ((PackageParser.Permission) r9.permissions.get(i22), i);
                }
            }
            int size6 = r9.requestedPermissions.size();
            if (size6 > 0) {
                packageInfo.requestedPermissions = new String[size6];
            }
        }
        if ((i & 256) != 0 || (i & 64) != 0) {
            try {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Mira.LIZ.getPackageManager(), Mira.LIZ.getPackageName(), i);
            } catch (Exception unused) {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
            }
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                packageInfo.gids = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.gids;
                if ((i & 64) != 0 && packageInfo.signatures == null) {
                    Signature[] signatureArr = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures;
                    if (signatureArr != null) {
                        length = signatureArr.length;
                    } else {
                        length = 0;
                    }
                    if (length > 0) {
                        Signature[] signatureArr2 = new Signature[length];
                        packageInfo.signatures = signatureArr2;
                        System.arraycopy(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.signatures, 0, signatureArr2, 0, length);
                    }
                }
            }
        }
        return packageInfo;
    }

    public static ApplicationInfo LIZJ(PackageParser.Package r15, int i) {
        String str;
        String strLJIIL;
        String strIntern;
        if (r15 == null) {
            return null;
        }
        ApplicationInfo applicationInfo = new ApplicationInfo(r15.applicationInfo);
        Plugin pluginLIZJ = C458010Hqu.LIZIZ().LIZJ(applicationInfo.packageName);
        if ((i & 128) != 0) {
            applicationInfo.metaData = r15.mAppMetaData;
        }
        String str2 = applicationInfo.className;
        if (str2 != null) {
            String str3 = applicationInfo.packageName;
            if (str2.length() > 0) {
                str2.toString();
                char cCharAt = str2.charAt(0);
                if (cCharAt == '.') {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str3);
                    sb.append(str2);
                    strIntern = StringBuilderCache.release(sb).intern();
                } else if (str2.indexOf(46) < 0) {
                    strIntern = (str3 + '.' + str2).intern();
                } else if (cCharAt >= 'a' && cCharAt <= 'z') {
                    strIntern = str2.intern();
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Bad class name ");
                    sb2.append(str2);
                    sb2.append(" in package ");
                    sb2.append(str3);
                    StringBuilderCache.release(sb2);
                    throw null;
                }
                applicationInfo.className = strIntern;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Empty class name in package ");
                sb3.append(str3);
                StringBuilderCache.release(sb3);
                throw null;
            }
        } else {
            applicationInfo.className = "android.app.Application";
        }
        if (pluginLIZJ != null) {
            strLJIIL = C458640Hrv.LJIIL(pluginLIZJ.c, pluginLIZJ.a);
        } else {
            try {
                str = (String) C02TL.LIZJ(C02TM.LIZ(r15.getClass(), "codePath"), r15);
            } catch (IllegalAccessException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                str = null;
            }
            if (str == null) {
                try {
                    strLJIIL = (String) C02TL.LIZJ(C02TM.LIZ(r15.getClass(), "baseCodePath"), r15);
                } catch (IllegalAccessException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            } else {
                strLJIIL = str;
            }
        }
        if (applicationInfo.sourceDir == null && strLJIIL != null) {
            applicationInfo.sourceDir = strLJIIL;
        }
        if (applicationInfo.publicSourceDir == null && strLJIIL != null) {
            applicationInfo.publicSourceDir = strLJIIL;
        }
        if (applicationInfo.dataDir == null) {
            if (pluginLIZJ != null) {
                applicationInfo.dataDir = Mira.LIZ.getApplicationInfo().dataDir;
            } else {
                applicationInfo.dataDir = C458640Hrv.LIZ(applicationInfo.packageName, "data");
            }
        }
        try {
            if (C02TL.LIZIZ(applicationInfo, "scanSourceDir") == null) {
                C02TL.LJ(applicationInfo, "scanSourceDir", applicationInfo.sourceDir);
            }
            C02TL.LJ(applicationInfo, "primaryCpuAbi", NativeLibHelper.getHostAbi());
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        try {
            if (C02TL.LIZIZ(applicationInfo, "scanPublicSourceDir") == null) {
                C02TL.LJ(applicationInfo, "scanPublicSourceDir", applicationInfo.publicSourceDir);
            }
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
        if (applicationInfo.nativeLibraryDir == null && strLJIIL != null) {
            File file = new File(strLJIIL);
            if (file.getParentFile() != null && file.getParentFile().getParentFile() != null) {
                applicationInfo.nativeLibraryDir = new File(file.getParentFile().getParentFile(), "lib").getPath();
            }
        }
        String packageName = Mira.LIZ.getPackageName();
        String strIntern2 = applicationInfo.packageName;
        if (((i & 4) == 0 || "system".equals(packageName)) && packageName != null && packageName.length() > 0) {
            packageName.toString();
            char cCharAt2 = packageName.charAt(0);
            if (strIntern2 != null && cCharAt2 == ':') {
                if (packageName.length() >= 2) {
                    String strLJII = LJII(packageName.substring(1), false);
                    if (strLJII == null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(strIntern2);
                        sb4.append(packageName);
                        strIntern2 = StringBuilderCache.release(sb4).intern();
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Invalid ");
                        sb5.append("process");
                        sb5.append(" name ");
                        sb5.append(packageName);
                        sb5.append(" in package ");
                        sb5.append(strIntern2);
                        sb5.append(": ");
                        sb5.append(strLJII);
                        StringBuilderCache.release(sb5);
                        throw null;
                    }
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Bad ");
                    sb6.append("process");
                    sb6.append(" name ");
                    sb6.append(packageName);
                    sb6.append(" in package ");
                    sb6.append(strIntern2);
                    sb6.append(": must be at least two characters");
                    StringBuilderCache.release(sb6);
                    throw null;
                }
            } else {
                String strLJII2 = LJII(packageName, true);
                if (strLJII2 != null && !"system".equals(packageName)) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Invalid ");
                    sb7.append("process");
                    sb7.append(" name ");
                    sb7.append(packageName);
                    sb7.append(" in package ");
                    sb7.append(strIntern2);
                    sb7.append(": ");
                    sb7.append(strLJII2);
                    StringBuilderCache.release(sb7);
                    throw null;
                }
                strIntern2 = packageName.intern();
            }
        }
        applicationInfo.processName = strIntern2;
        if (TextUtils.isEmpty(strIntern2)) {
            applicationInfo.processName = applicationInfo.packageName;
        }
        applicationInfo.uid = Mira.LIZ.getApplicationInfo().uid;
        return applicationInfo;
    }
}
