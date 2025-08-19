package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10s6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19423110s6 {
    public static C19423010s5 LIZ() {
        if (C19423010s5.LJII == null || !Intrinsics.areEqual(C19423010s5.LJI, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19423010s5.class) {
                C19423010s5.LJI = AccountProxyService.userService().getCurUserId();
                C19423010s5.LJII = new C19423010s5();
            }
        }
        C19423010s5 c19423010s5 = C19423010s5.LJII;
        Intrinsics.checkNotNull(c19423010s5);
        return c19423010s5;
    }
}
