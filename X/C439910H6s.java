package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.usergrowth.data.deviceinfo.HostCommonServices;

/* renamed from: X.0H6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C439910H6s {
    public static final int LIZ;

    static {
        int iIntValue = -1;
        try {
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.android.os.SystemPropertiesEx").getMethod("getInt", String.class, Integer.TYPE), null, new Object[]{"ro.config.app_big_icon_size", -1})).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.LayoutInfoEMUI_9_1$SystemPropertiesEx", "gint3", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LayoutInfoEMUI_9_1 -> getInt() of com.huawei.android.os.SystemPropertiesEx failed: ");
            sb.append(e.toString());
            HostCommonServices.LJ(StringBuilderCache.release(sb));
        }
        LIZ = iIntValue;
    }
}
