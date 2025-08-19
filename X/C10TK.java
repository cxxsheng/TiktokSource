package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10TK, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10TK {
    public static C10TL LIZ() {
        if (C10TL.LIZJ == null || !Intrinsics.areEqual(C10TL.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C10TL.class) {
                C10TL.LIZIZ = AccountProxyService.userService().getCurUserId();
                C10TL.LIZJ = new C10TL();
            }
        }
        C10TL c10tl = C10TL.LIZJ;
        Intrinsics.checkNotNull(c10tl);
        return c10tl;
    }
}
