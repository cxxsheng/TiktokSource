package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19921512qI {
    public static C19921412qH LIZ() {
        if (C19921412qH.LIZJ == null || !Intrinsics.areEqual(C19921412qH.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19921412qH.class) {
                C19921412qH.LIZIZ = AccountProxyService.userService().getCurUserId();
                C19921412qH.LIZJ = new C19921412qH();
            }
        }
        C19921412qH c19921412qH = C19921412qH.LIZJ;
        Intrinsics.checkNotNull(c19921412qH);
        return c19921412qH;
    }
}
