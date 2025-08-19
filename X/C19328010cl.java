package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10cl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19328010cl {
    public static C19327910ck LIZ() {
        C19327910ck c19327910ck = C19327910ck.LIZLLL;
        if (c19327910ck == null || !Intrinsics.areEqual(C19327910ck.LIZJ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19327910ck.class) {
                C19327910ck.LIZJ = AccountProxyService.userService().getCurUserId();
                c19327910ck = new C19327910ck();
                C19327910ck.LIZLLL = c19327910ck;
            }
        }
        return c19327910ck;
    }
}
