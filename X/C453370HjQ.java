package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.NetworkInterface;

/* renamed from: X.0HjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453370HjQ {
    public static byte[] LIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(101701, networkInterface)) {
            return networkInterface.getHardwareAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101701, networkInterface, objArr)) {
            return networkInterface.getHardwareAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
        extraInfo.setHashTokenValue(-1012590393);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101701, "java/net/NetworkInterface", "getHardwareAddress", networkInterface, objArr, "byte[]", extraInfo);
        return resultPreInvoke.isIntercept() ? (byte[]) resultPreInvoke.getReturnValue() : networkInterface.getHardwareAddress();
    }

    public static String LIZJ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"wifi.interface", "wlan0"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.har4", "gnetint10na", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "wlan0";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r24) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453370HjQ.LIZIZ(android.content.Context):java.lang.String");
    }
}
