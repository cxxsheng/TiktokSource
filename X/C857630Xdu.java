package X;

import Y.ACallableS115S0200000_20;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* renamed from: X.0Xdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C857630Xdu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Class cls, String str, Callable callable) {
        ArrayList<Object> arrayListLIZIZ = C857660Xdx.LIZIZ(cls.getName());
        if (arrayListLIZIZ != null && !arrayListLIZIZ.isEmpty()) {
            return;
        }
        ACallableS115S0200000_20 aCallableS115S0200000_20 = null;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str, false, C857630Xdu.class.getClassLoader());
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                aCallableS115S0200000_20 = new ACallableS115S0200000_20(cls, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, 7);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.spear.SpearReflectHelper", "tryGetClass", "java/lang/Throwable", ProfileManager.VERSION);
            LLog.LIZJ("SpearReflectHelper", "[tryGetClass] fail to find class:".concat(str), new Object[0]);
        }
        Callable[] callableArr = {aCallableS115S0200000_20};
        HashMap<String, ArrayList<Object>> map = C857660Xdx.LIZ;
        synchronized (map) {
            String name = cls.getName();
            ArrayList<Object> arrayList = map.get(name);
            if (arrayList == null) {
                ArrayList<Object> arrayList2 = new ArrayList<>();
                C857660Xdx.LIZ(name, arrayList2, callable, callableArr);
                map.put(name, arrayList2);
            } else {
                C857660Xdx.LIZ(name, arrayList, callable, callableArr);
            }
        }
    }
}
