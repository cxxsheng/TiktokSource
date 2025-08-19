package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12EH, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12EH implements InterfaceC690502g0, C12EI {
    public static final List<String> LIZ = (List) new SettingKey<List<? extends String>>() { // from class: X.11yr
        {
            CollectionsKt__CollectionsKt.mutableListOf("RLI-AN00", "TAH-AN00m", "TAH-AN00", "TAH-N29", "TAH-N29m", "RLI-N29", "RHA-AN00m", "RHA-N29m");
            new ArrayList();
        }
    }.getValue();

    @Override // X.C12EI
    public final boolean isFoldScreen() {
        List<String> list = LIZ;
        if (list == null || !list.contains(Build.MODEL)) {
            Context contextLJI = C1621630sBy.LJI();
            if (!"HUAWEI".equalsIgnoreCase(Build.MANUFACTURER) || contextLJI == null || contextLJI.getPackageManager() == null || !contextLJI.getPackageManager().hasSystemFeature("com.huawei.hardware.sensor.posture")) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC690502g0
    public final boolean LIZIZ(Context context) {
        try {
            try {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
                    return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("hasNotchInScreen", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0])).booleanValue();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.scr1.man2.hua1", "isdig1hol1scr", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            } catch (ClassNotFoundException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.scr1.man2.hua1", "isdig1hol1scr", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                return false;
            } catch (NoSuchMethodException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.co.ut.scr1.man2.hua1", "isdig1hol1scr", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                return false;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // X.C12EI
    public final int LIZ(Configuration configuration) {
        if (configuration == null || !isFoldScreen()) {
            return -1;
        }
        float f = (configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("huawei height ");
        sb.append(configuration.screenHeightDp);
        sb.append(" width: ");
        sb.append(configuration.screenWidthDp);
        ALogger.d("ttlive_ratio", StringBuilderCache.release(sb));
        if (f >= 0.75f && f <= 1.5f) {
            return 0;
        }
        return 1;
    }
}
