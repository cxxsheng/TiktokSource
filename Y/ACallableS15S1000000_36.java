package Y;

import X.C0K4F;
import X.C1866320yYd;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.ss.android.ugc.aweme.im.pushrefresh.IMPushRefreshWsBridge;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;

/* loaded from: classes31.dex */
public class ACallableS15S1000000_36 implements Callable {
    public final int $t;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS15S1000000_36 aCallableS15S1000000_36) {
        AtomicBoolean atomicBoolean = IMPushRefreshWsBridge.a;
        C1866320yYd.LIZIZ(aCallableS15S1000000_36.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS15S1000000_36 aCallableS15S1000000_36) {
        return C0K4F.LIZIZ(GetGroupNormalRecommendResponse.class, aCallableS15S1000000_36.s0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS15S1000000_36 r12) {
        /*
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            X.0yRe r1 = X.C1861990yRe.LJFF()
            r0 = 0
            int r0 = r1.LIZJ(r0)
            r6 = 1
            if (r0 == 0) goto L73
            r5 = 1
        L12:
            r1 = -1
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp.LIZJ(r1)
            if (r0 == 0) goto L60
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            long r3 = r0.getLastGlobalPlaneTopWindowShowTime()
            long r1 = X.C1861890yRU.LIZJ()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L71
        L2e:
            java.lang.String r3 = "1"
            java.lang.String r2 = "0"
            if (r5 == 0) goto L5e
            r1 = r3
        L35:
            java.lang.String r0 = "if_has_private_and_group_unread"
            r7.put(r0, r1)
            if (r6 == 0) goto L5c
            if (r5 == 0) goto L5c
        L3e:
            java.lang.String r0 = "if_has_this_skylight_unread"
            r7.put(r0, r3)
            java.lang.String r1 = "show_type"
            java.lang.String r0 = r12.s0
            r7.put(r1, r0)
            java.lang.String r6 = "message_status_show"
            java.lang.String r8 = "com.ss.android.ugc.aweme.im.utils.GlobalPlaneMobUtils"
            java.lang.String r9 = "com.ss.android.ugc.aweme.im.utils.GlobalPlaneMobUtils$mobMessageStatusShow$1"
            java.lang.String r10 = "call"
            java.lang.String r11 = "()V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L5c:
            r3 = r2
            goto L3e
        L5e:
            r1 = r2
            goto L35
        L60:
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp.LIZLLL(r1)
            if (r0 == 0) goto L71
            java.util.List r0 = X.C1861890yRU.LIZ(r6)
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L71
            goto L2e
        L71:
            r6 = 0
            goto L2e
        L73:
            r5 = 0
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS15S1000000_36.call$2(Y.ACallableS15S1000000_36):java.lang.Object");
    }

    public ACallableS15S1000000_36(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
