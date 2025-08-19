package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0HVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446340HVl implements InterfaceC446360HVn {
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
        extraInfo.setHashTokenValue(-1749583862);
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

    public final String LIZIZ(Context context, C446350HVm c446350HVm) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        if (c446350HVm == null) {
            C0HTH.LIZLLL("RsServiceImpl", "[isRsDevice]return false because riskDeviceFilterConfig is null");
            return "0";
        }
        PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        C0HTH.LJ("RsServiceImpl", "[isRsDevice]isDebugApp:false");
        boolean z5 = true;
        if ((c446350HVm.LIZ & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z && C446330HVk.LIZIZ(context)) {
            C0HTH.LJ("RsServiceImpl", "[isRsDevice]adb is true");
            return "adb";
        }
        if ((c446350HVm.LIZ & 4) == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && C446330HVk.LJ()) {
            C0HTH.LJ("RsServiceImpl", "[isRsDevice]debug is true");
            return "os";
        }
        if ((c446350HVm.LIZ & 8) == 8) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && C444970HQe.LIZ()) {
            C0HTH.LJ("RsServiceImpl", "[isRsDevice]proxy is true");
            return "network";
        }
        if ((c446350HVm.LIZ & 16) == 16) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z4 && C440910HAo.LIZ(context)) {
            C0HTH.LJ("RsServiceImpl", "[isRsDevice]usb is true");
            return "usb";
        }
        if ((c446350HVm.LIZ & 2) != 2) {
            z5 = false;
        }
        if (z5 && !C438910H2w.LIZ(context)) {
            C0HTH.LJ("RsServiceImpl", "[isRsDevice]sim is true");
            return "sim";
        }
        List<String> list = c446350HVm.LIZJ;
        if (list != null) {
            for (String str : list) {
                if (Utils.LJIILIIL(context, str)) {
                    C0HTH.LJ("RsServiceImpl", "[isRsDevice]" + str + " is true for black list");
                    return "black pkg-" + str;
                }
            }
        }
        List<String> list2 = c446350HVm.LIZLLL;
        if (list2 != null) {
            for (String str2 : list2) {
                if (!Utils.LJIILIIL(context, str2)) {
                    C0HTH.LJ("RsServiceImpl", "[isRsDevice]" + str2 + " is false for white list");
                    return "white pkg-" + str2;
                }
            }
        }
        C0HTH.LJ("RsServiceImpl", "[isRsDevice]min ins time:" + c446350HVm.LIZIZ);
        if (c446350HVm.LIZIZ > 0) {
            try {
                PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getApplicationContext().getPackageManager(), context.getPackageName(), 0);
                long jCurrentTimeMillis = System.currentTimeMillis() - LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
                C0HTH.LJ("RsServiceImpl", "[isRsDevice]fstInstTime:" + LIZ(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo) + " installDuration:" + jCurrentTimeMillis);
                if (jCurrentTimeMillis < c446350HVm.LIZIZ) {
                    C0HTH.LJ("RsServiceImpl", "[isRsDevice]return false because installDuration:" + jCurrentTimeMillis);
                    return "invalid install duration:" + jCurrentTimeMillis;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.RiskServiceImpl", "isRiskDevice", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("RsServiceImpl", "exception when get  firstInstallTime:", th);
            }
        }
        C0HTH.LJ("RsServiceImpl", "[isRsDevice]return false");
        return "0";
    }
}
