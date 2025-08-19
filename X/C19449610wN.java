package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19449610wN {
    public static C19449510wM LIZ() {
        if (C19449510wM.LIZJ == null || !Intrinsics.areEqual(C19449510wM.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19449510wM.class) {
                C19449510wM.LIZIZ = AccountProxyService.userService().getCurUserId();
                C19449510wM.LIZJ = new C19449510wM();
            }
        }
        C19449510wM c19449510wM = C19449510wM.LIZJ;
        Intrinsics.checkNotNull(c19449510wM);
        return c19449510wM;
    }
}
