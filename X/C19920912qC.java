package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19920912qC {
    public static C19920812qB LIZ() {
        C19920812qB c19920812qB = C19920812qB.LIZJ;
        if (c19920812qB == null || !Intrinsics.areEqual(C19920812qB.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19920812qB.class) {
                C19920812qB.LIZIZ = AccountProxyService.userService().getCurUserId();
                c19920812qB = new C19920812qB();
                C19920812qB.LIZJ = c19920812qB;
            }
        }
        return c19920812qB;
    }
}
