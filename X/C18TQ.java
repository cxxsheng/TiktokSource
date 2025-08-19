package X;

import com.bytedance.ies.ugc.aweme.commercialize.splash.ab.SplashTraceParamsLogExtraOpt;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TQ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TQ {
    @JvmStatic
    public static C18NI LIZ(Aweme aweme) {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        if (aweme == null) {
            return new C18NI();
        }
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
        if (awemeSplashInfoLJIILLIIL == null) {
            return new C18NI();
        }
        if (awemeSplashInfoLJIILLIIL.isFromColdStart == 1) {
            z = true;
        } else {
            z = false;
        }
        if (awemeSplashInfoLJIILLIIL.isFromRealtime == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (awemeSplashInfoLJIILLIIL.isFromRealtimeV1 == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        String awesomeSplashId = awemeSplashInfoLJIILLIIL.getAwesomeSplashId();
        if (awesomeSplashId == null) {
            awesomeSplashId = "";
        }
        long j = awemeSplashInfoLJIILLIIL.splashCreateId;
        int i2 = awemeSplashInfoLJIILLIIL.splashShowType;
        if (i2 == -1) {
            i = 1;
        } else {
            i = 0;
        }
        return new C18NI(z, z2, z3, awesomeSplashId, j, i, awemeSplashInfoLJIILLIIL.splashLoadType, i2, awemeSplashInfoLJIILLIIL.splashLogExtra);
    }

    @JvmStatic
    public static C18NI LIZIZ(InterfaceC1569450qpo interfaceC1569450qpo, boolean z, boolean z2) {
        String logExtra;
        String strLIZ;
        int i;
        if (interfaceC1569450qpo == null) {
            return new C18NI();
        }
        if (true == ((Boolean) SplashTraceParamsLogExtraOpt.LIZIZ.getValue()).booleanValue()) {
            logExtra = "";
        } else {
            logExtra = interfaceC1569450qpo.getLogExtra();
        }
        boolean zLJJII = interfaceC1569450qpo.LJJII();
        String strLJJI = interfaceC1569450qpo.LJJI();
        if (strLJJI != null && strLJJI.length() != 0) {
            strLIZ = interfaceC1569450qpo.LJJI();
        } else {
            strLIZ = interfaceC1569450qpo.LIZ();
        }
        Intrinsics.checkNotNull(strLIZ);
        long id = interfaceC1569450qpo.getId();
        if (interfaceC1569450qpo.LIZJ() == -1) {
            i = 1;
        } else {
            i = 0;
        }
        return new C18NI(z, z2, zLJJII, strLIZ, id, i, interfaceC1569450qpo.LJIIIZ(), interfaceC1569450qpo.LIZJ(), logExtra);
    }
}
