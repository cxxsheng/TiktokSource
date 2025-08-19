package X;

import Y.AContinuationS695S0100000_51;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.api.LiveReservationApi;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343831GiA {
    public final Context LIZ;

    public C2343831GiA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public static void LIZ(String reserveId, int i, InterfaceC2348791GqA interfaceC2348791GqA) {
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        try {
            LiveReservationApi.RealApi.LIZ.getClass();
            C2343811Gi8.LIZIZ.cancelReserve(reserveId, i).continueWith(new AContinuationS695S0100000_51(interfaceC2348791GqA, 0), Task.UI_THREAD_EXECUTOR);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.liv183", "can1res15", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static void LIZIZ(String reserveId, int i, InterfaceC2348791GqA interfaceC2348791GqA) {
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        try {
            LiveReservationApi.RealApi.LIZ.getClass();
            C2343811Gi8.LIZIZ.reserve(reserveId, i).continueWith(new AContinuationS695S0100000_51(interfaceC2348791GqA, 1), Task.UI_THREAD_EXECUTOR);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.liv183", "res15", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public static void LIZJ(String secUserId, boolean z, InterfaceC2348791GqA interfaceC2348791GqA) {
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        try {
            LiveReservationApi.RealApi.LIZ.getClass();
            C2343811Gi8.LIZIZ.reserveMulti(secUserId, z).continueWith(new AContinuationS695S0100000_51(interfaceC2348791GqA, 2), Task.UI_THREAD_EXECUTOR);
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.liv183", "res15mul", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }

    public final void LIZLLL(final String reserveId, final int i, final InterfaceC2348791GqA callback) {
        Intrinsics.checkNotNullParameter(reserveId, "reserveId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.showLogin(this.LIZ, "search", "click_search_result", null, new AccountProxyService.OnLoginCallback() { // from class: X.1GiB
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    C2343831GiA c2343831GiA = this.a;
                    String str = reserveId;
                    int i2 = i;
                    InterfaceC2348791GqA interfaceC2348791GqA = callback;
                    c2343831GiA.getClass();
                    C2343831GiA.LIZIZ(str, i2, interfaceC2348791GqA);
                }
            });
        } else {
            LIZIZ(reserveId, i, callback);
        }
    }
}
