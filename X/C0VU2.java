package X;

import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.business.login.loginguide.induce.AwemeLoginGuideServiceImpl;
import com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VU2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VU2 {
    public static final AwemeLoginGuideService LIZ;

    static {
        PadCommonServiceImpl.LIZJ().isPad();
        LIZ = AwemeLoginGuideServiceImpl.LJ();
    }

    public static boolean LIZ(Activity activity, Bundle bundle, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
            return false;
        }
        callScope.getCallResult();
        Boolean boolLIZ = LIZ.LIZ(activity, new C0VU0(enterFrom, enterMethod));
        if (boolLIZ == null) {
            return false;
        }
        return boolLIZ.booleanValue();
    }
}
