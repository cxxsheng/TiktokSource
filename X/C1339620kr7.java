package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339620kr7 {
    public static C1339610kr6 LIZ() {
        if (C1339610kr6.LIZJ == null || !Intrinsics.areEqual(C1339610kr6.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C1339610kr6.class) {
                C1339610kr6.LIZIZ = AccountProxyService.userService().getCurUserId();
                C1339610kr6.LIZJ = new C1339610kr6();
            }
        }
        C1339610kr6 c1339610kr6 = C1339610kr6.LIZJ;
        Intrinsics.checkNotNull(c1339610kr6);
        return c1339610kr6;
    }
}
