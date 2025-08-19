package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0od0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484630od0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Class clazz, Function0 callBack) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!ServiceManager.LJFF(clazz)) {
            callBack.invoke();
        }
    }

    public static void LIZIZ(String className, String str) {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(className));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liveinit.LiveInitFunctionUtils", "safeNewEmptyInstanceWithDummy", "java/lang/Exception", ProfileManager.VERSION);
            if (str == null) {
                return;
            }
            try {
                C624702Pa.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str));
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liveinit.LiveInitFunctionUtils", "safeNewEmptyInstanceWithDummy", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
