package Y;

import X.AbstractC1855430yH4;
import X.C1730230v18;
import X.C1838840xqJ;
import X.C1855240yGl;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class AObjectS277S0000000_34 implements Function2 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS277S0000000_34(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS277S0000000_34 aObjectS277S0000000_34, Object sessionInfo, Object obj) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        return Boolean.TRUE;
    }

    public static final Object invoke$1(AObjectS277S0000000_34 aObjectS277S0000000_34, Object obj, Object obj2) {
        C1855240yGl c1855240yGl;
        SessionInfo sessionInfo = (SessionInfo) obj;
        Map map = (Map) obj2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        boolean z = true;
        if (C1730230v18.LIZ(true, false)) {
            AbstractC1855430yH4 abstractC1855430yH4 = null;
            if (map != null) {
                abstractC1855430yH4 = (AbstractC1855430yH4) map.get("IncentiveChat");
            }
            if ((abstractC1855430yH4 instanceof C1855240yGl) && (c1855240yGl = (C1855240yGl) abstractC1855430yH4) != null && Intrinsics.areEqual(c1855240yGl.LIZ, Boolean.TRUE) && !C1838840xqJ.LIZIZ.LIZJ().LJIIL(sessionInfo.getConversationId())) {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$2(Y.AObjectS277S0000000_34 r2, java.lang.Object r3, java.lang.Object r4) {
        /*
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r3
            java.util.Map r4 = (java.util.Map) r4
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo
            if (r0 != 0) goto L10
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L10:
            r2 = 0
            boolean r0 = X.C1730230v18.LIZ(r2, r2)
            if (r0 == 0) goto L4f
            r1 = 0
            if (r4 == 0) goto L22
            java.lang.String r0 = "IncentiveChat"
            java.lang.Object r1 = r4.get(r0)
            X.0yH4 r1 = (X.AbstractC1855430yH4) r1
        L22:
            boolean r0 = r1 instanceof X.C1855240yGl
            if (r0 == 0) goto L4f
            X.0yGl r1 = (X.C1855240yGl) r1
            if (r1 == 0) goto L4f
            java.lang.Boolean r1 = r1.LIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r3 = (com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo) r3
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r3.getFromUser()
            if (r1 == 0) goto L50
            boolean r0 = r1.isBlock()
            if (r0 != 0) goto L4f
            boolean r0 = r1.isBlocked()
            if (r0 != 0) goto L4f
            int r1 = r1.getFollowStatus()
            r0 = 2
            if (r1 == r0) goto L50
        L4f:
            r2 = 1
        L50:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS277S0000000_34.invoke$2(Y.AObjectS277S0000000_34, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
