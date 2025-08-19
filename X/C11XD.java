package X;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.11XD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XD {
    public static volatile C11XD LIZIZ;
    public static final String[] LIZJ = {"com", "android", "ss"};
    public static final int[] LIZLLL = {3101, 3102, 3103, 3201, 3202, 3203};
    public final LinkedList<C11XW> LIZ = new LinkedList<>();

    public static String LIZLLL(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(1576915201);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static C11XD LJ() {
        if (LIZIZ == null) {
            synchronized (C11XD.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C11XD();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.LIZ) {
            Iterator<C11XW> it = this.LIZ.iterator();
            while (it.hasNext() && jCurrentTimeMillis - it.next().LJ > 1800000) {
                it.remove();
            }
        }
    }

    public final C11XW LJFF(C11XA c11xa) {
        if (c11xa == null) {
            return null;
        }
        LIZIZ();
        synchronized (this.LIZ) {
            Iterator<C11XW> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C11XW next = it.next();
                if (next.LJ > c11xa.LJIIIZ) {
                    return next;
                }
            }
            return null;
        }
    }

    public final void LJII(String str) {
        LIZIZ();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.LIZ) {
            Iterator<C11XW> it = this.LIZ.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().LIZ)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public final void LIZ(String str) {
        LIZIZ();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            PackageManager packageManager = C11XO.LIZ().getPackageManager();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                C11XW c11xw = new C11XW(str, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo), System.currentTimeMillis());
                synchronized (this.LIZ) {
                    this.LIZ.add(c11xw);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.add1.mo.InstalledAppManager", "createApkInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x009a, code lost:
    
        r7[1] = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair<X.C11XW, java.lang.Integer> LIZJ(X.C11XA r17) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11XD.LIZJ(X.11XA):android.util.Pair");
    }

    public static boolean LJI(String str, String str2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        try {
            strArrSplit = str.split("\\.");
            strArrSplit2 = str2.split("\\.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.add1.mo.InstalledAppManager", "isPkgNameFuzzyMatched", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (strArrSplit.length == 0 || strArrSplit2.length == 0) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        for (String str3 : strArrSplit) {
            String[] strArr = LIZJ;
            int length = strArr.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < strArrSplit2.length && str4.equals(strArrSplit2[i])) {
                            i++;
                        }
                    } else {
                        i3++;
                    }
                } else {
                    int i4 = i;
                    while (i < strArrSplit2.length) {
                        if (str3.equals(strArrSplit2[i])) {
                            if (i == i4) {
                                i4++;
                            }
                            i2++;
                            if (i2 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i4;
                }
            }
        }
        return false;
    }
}
