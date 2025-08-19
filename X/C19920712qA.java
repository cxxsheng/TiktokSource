package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19920712qA {
    public static C19920612q9 LIZ() {
        C19920612q9 c19920612q9 = C19920612q9.LIZJ;
        if (c19920612q9 == null || !Intrinsics.areEqual(C19920612q9.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19920612q9.class) {
                C19920612q9.LIZIZ = AccountProxyService.userService().getCurUserId();
                c19920612q9 = new C19920612q9();
                C19920612q9.LIZJ = c19920612q9;
            }
        }
        return c19920612q9;
    }
}
