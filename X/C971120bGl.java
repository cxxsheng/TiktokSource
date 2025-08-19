package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.account.IKmpAccountService;
import com.bytedance.kmp.live.bean.User;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0bGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971120bGl {
    public static User LIZ;

    static {
        User userLIZ;
        InterfaceC971190bGs interfaceC971190bGsLJJJJIZL;
        C971210bGu currentUser;
        InterfaceC971140bGn interfaceC971140bGnLJJJIL;
        IKmpAccountService iKmpAccountService = (IKmpAccountService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpAccountService.class));
        if (iKmpAccountService != null && (interfaceC971140bGnLJJJIL = iKmpAccountService.LJJJIL()) != null) {
            interfaceC971140bGnLJJJIL.LIZ(new InterfaceC971200bGt() { // from class: X.0bGk
                @Override // X.InterfaceC971200bGt
                public final void LIZIZ() {
                    User userLIZ2;
                    InterfaceC971190bGs interfaceC971190bGsLJJJJIZL2;
                    C971210bGu currentUser2;
                    User user = C971120bGl.LIZ;
                    IKmpAccountService iKmpAccountService2 = (IKmpAccountService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpAccountService.class));
                    if (iKmpAccountService2 != null && (interfaceC971190bGsLJJJJIZL2 = iKmpAccountService2.LJJJJIZL()) != null && (currentUser2 = interfaceC971190bGsLJJJJIZL2.getCurrentUser()) != null) {
                        userLIZ2 = C971120bGl.LIZ(currentUser2);
                    } else {
                        userLIZ2 = null;
                    }
                    C971120bGl.LIZ = userLIZ2;
                }

                @Override // X.InterfaceC971200bGt
                public final void LIZJ() {
                    User userLIZ2;
                    InterfaceC971190bGs interfaceC971190bGsLJJJJIZL2;
                    C971210bGu currentUser2;
                    User user = C971120bGl.LIZ;
                    IKmpAccountService iKmpAccountService2 = (IKmpAccountService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpAccountService.class));
                    if (iKmpAccountService2 != null && (interfaceC971190bGsLJJJJIZL2 = iKmpAccountService2.LJJJJIZL()) != null && (currentUser2 = interfaceC971190bGsLJJJJIZL2.getCurrentUser()) != null) {
                        userLIZ2 = C971120bGl.LIZ(currentUser2);
                    } else {
                        userLIZ2 = null;
                    }
                    C971120bGl.LIZ = userLIZ2;
                }

                @Override // X.InterfaceC971200bGt
                public final void LIZLLL() {
                    User userLIZ2;
                    InterfaceC971190bGs interfaceC971190bGsLJJJJIZL2;
                    C971210bGu currentUser2;
                    User user = C971120bGl.LIZ;
                    IKmpAccountService iKmpAccountService2 = (IKmpAccountService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpAccountService.class));
                    if (iKmpAccountService2 != null && (interfaceC971190bGsLJJJJIZL2 = iKmpAccountService2.LJJJJIZL()) != null && (currentUser2 = interfaceC971190bGsLJJJJIZL2.getCurrentUser()) != null) {
                        userLIZ2 = C971120bGl.LIZ(currentUser2);
                    } else {
                        userLIZ2 = null;
                    }
                    C971120bGl.LIZ = userLIZ2;
                }
            });
        }
        IKmpAccountService iKmpAccountService2 = (IKmpAccountService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpAccountService.class));
        if (iKmpAccountService2 != null && (interfaceC971190bGsLJJJJIZL = iKmpAccountService2.LJJJJIZL()) != null && (currentUser = interfaceC971190bGsLJJJJIZL.getCurrentUser()) != null) {
            userLIZ = LIZ(currentUser);
        } else {
            userLIZ = null;
        }
        LIZ = userLIZ;
    }

    public static User LIZ(C971210bGu c971210bGu) {
        Object objCreateFailure;
        try {
            objCreateFailure = Long.valueOf(Long.parseLong(c971210bGu.LIZ));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.km.l.se.LiveKmpUserService", "toLiveUser", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Long l = (Long) objCreateFailure;
        if (l == null) {
            return null;
        }
        User user = new User();
        user.LIZ = l.longValue();
        String str = c971210bGu.LIZIZ;
        if (str == null) {
            str = "";
        }
        user.LIZJ = str;
        return user;
    }
}
