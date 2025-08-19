package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.AccessKeyType;
import com.bytedance.env.api.EnvManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223230hpO {
    public static Pair LIZ() {
        boolean z;
        Object objCreateFailure;
        if (C1223240hpP.LIZJ == null) {
            synchronized (C1223240hpP.class) {
                if (C1223240hpP.LIZJ == null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.env.api.GeckoConfig");
                        objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.env.core.impl.EnvManagerApiImpl");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.ng.con1.env4", "geckoEnv$annie_release", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    C1223240hpP.LIZJ = Boolean.valueOf(Result.m1873isSuccessimpl(objCreateFailure));
                }
            }
        }
        Boolean bool = C1223240hpP.LIZJ;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZIZ) {
                return new Pair(bool2, Boolean.TRUE);
            }
            if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZ.LIZ) {
                return new Pair(Boolean.TRUE, bool2);
            }
            return new Pair(bool2, bool2);
        }
        AccessKeyType accessKeyType = EnvManager.Companion.getService().getGeckoConfig().getAccessKeyType();
        boolean z2 = true;
        if (accessKeyType == AccessKeyType.INHOUSE) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (accessKeyType != AccessKeyType.BOE) {
            z2 = false;
        }
        return new Pair(boolValueOf, Boolean.valueOf(z2));
    }
}
