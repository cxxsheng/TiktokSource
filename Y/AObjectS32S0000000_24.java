package Y;

import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public class AObjectS32S0000000_24 implements Function0 {
    public final int $t;

    public static final Object invoke$0(AObjectS32S0000000_24 aObjectS32S0000000_24) {
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public AObjectS32S0000000_24(int i) {
        this.$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS32S0000000_24 r1) {
        /*
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            if (r0 == 0) goto L16
            int r1 = r0.getLocalAdsUserEntry()
            r0 = 1
            if (r1 != r0) goto L16
        L11:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L16:
            r0 = 0
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS32S0000000_24.invoke$1(Y.AObjectS32S0000000_24):java.lang.Object");
    }
}
