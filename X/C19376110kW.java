package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19376110kW {
    public static C19376010kV LIZ() {
        C19376010kV c19376010kV = C19376010kV.LIZJ;
        if (c19376010kV == null || !Intrinsics.areEqual(C19376010kV.LIZIZ, AccountProxyService.userService().getCurUserId())) {
            synchronized (C19376010kV.class) {
                C19376010kV.LIZIZ = AccountProxyService.userService().getCurUserId();
                c19376010kV = new C19376010kV();
                C19376010kV.LIZJ = c19376010kV;
            }
        }
        return c19376010kV;
    }
}
