package X;

import android.graphics.Point;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;

/* renamed from: X.0H6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C439920H6t {
    public static void LIZ(int i, Point point) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.android.app.WindowManagerEx");
            Class<?> cls = Integer.TYPE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getDisplaySize", cls, cls, Point.class), null, new Object[]{0, Integer.valueOf(i), point});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.LayoutInfoEMUI_9_1$WindowManagerEx", "getDisplaySize", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LayoutInfoEMUI_9_1 -> getDisplaySize() of com.huawei.android.app.WindowManagerEx failed: ");
            sb.append(e.toString());
            HostCommonServices.LJ(StringBuilderCache.release(sb));
        }
    }
}
