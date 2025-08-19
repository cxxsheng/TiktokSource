package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.Reader;

/* renamed from: X.0HuW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460250HuW {
    public static String LIZ;

    public static String LIZIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.board.platform", "unknown"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.DeviceInfoUtils", "getProperty", "java/lang/Exception", ProfileManager.VERSION);
            return "unknown";
        }
    }

    public static void LIZ(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ttve.mon.DeviceInfoUtils", "cloqui1", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
