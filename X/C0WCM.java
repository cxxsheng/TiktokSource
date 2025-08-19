package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;

/* renamed from: X.0WCM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WCM {
    public static WebView LIZ(Context context) {
        try {
            return (WebView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.pia.LuckyCatPiaWebViewCreator").getMethod("createPiaWebview", Context.class), null, new Object[]{context});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.pi.LuckyCatPiaManager", "createPiaWebview", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static boolean LIZIZ(String str) {
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
        c1155510g4A.LIZ();
        if ((c1155510g4A.c == null || luckyCatSettingsManger.LJFF()) && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(Uri.parse(str).getQueryParameter("__pia_manifest__"))) {
            return true;
        }
        return false;
    }
}
