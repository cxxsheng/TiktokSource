package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061520dcZ {
    @JvmStatic
    public final synchronized C1061510dcY LIZ() {
        C1061510dcY c1061510dcY;
        if (C1061510dcY.LIZLLL == null || !Intrinsics.areEqual(C1061510dcY.LIZJ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C1061510dcY.class) {
                C1061510dcY.LIZJ = AccountProxyService.userService().getCurUserId();
                C1061510dcY.LIZLLL = new C1061510dcY();
            }
        }
        c1061510dcY = C1061510dcY.LIZLLL;
        Intrinsics.checkNotNull(c1061510dcY);
        return c1061510dcY;
    }
}
