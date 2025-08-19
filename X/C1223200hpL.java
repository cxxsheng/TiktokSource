package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.EnvManager;
import com.bytedance.env.api.GeckoConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223200hpL {
    public static GeckoConfig LIZ() {
        Object objCreateFailure;
        if (C1223210hpM.LIZ == null) {
            synchronized (C1223210hpM.class) {
                if (C1223210hpM.LIZ == null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.env.api.GeckoConfig");
                        objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.env.core.impl.EnvManagerApiImpl");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ba.ut.env5", "ggecenv", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C1223210hpM.LIZ = Boolean.valueOf(Result.m1873isSuccessimpl(objCreateFailure));
                }
            }
        }
        if (Intrinsics.areEqual(C1223210hpM.LIZ, Boolean.TRUE)) {
            return EnvManager.Companion.getService().getGeckoConfig();
        }
        return null;
    }
}
