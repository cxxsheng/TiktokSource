package X;

import Y.AObjectS28S0000000_19;
import Y.AObjectS54S0110000_19;
import Y.AObjectS85S0101000_19;
import android.os.Bundle;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.experiment.AccountLoginConsumeSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.account.service.IVerificationService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0VLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800460VLl {
    public static final List<IAccountService.ILoginOrLogoutListener> LIZ = new CopyOnWriteArrayList();
    public static IAccountService LIZIZ;
    public static ILoginService LIZJ;
    public static C0VMG LIZLLL;
    public static IVerificationService LJ;
    public static C800380VLd LJFF;

    public static IAccountUserService LIZ() {
        return LIZIZ.userService();
    }

    public static InterfaceC799770VIu LJIIJJI() {
        return LIZIZ.onekeyLoginService();
    }

    public static User LIZJ() {
        return LIZ().getCurUser();
    }

    public static String LIZLLL() {
        return LIZ().getCurUserId();
    }

    public static ILoginService LJ() {
        if (LIZJ == null) {
            LIZJ = LIZIZ.loginService();
        }
        return LIZJ;
    }

    public static IVerificationService LJFF() {
        if (LJ == null) {
            LJ = LIZIZ.verificationService();
        }
        return LJ;
    }

    public static boolean LJI() {
        return LIZIZ.userService().isLogin();
    }

    public static C800380VLd LJIILJJIL() {
        if (LJFF == null) {
            LJFF = new C800380VLd();
        }
        return LJFF;
    }

    public static C0VMG LIZIZ() {
        if (LIZLLL == null) {
            LIZLLL = (C0VMG) LIZIZ.bindService();
        }
        return LIZLLL;
    }

    public static void LJIIJ() {
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZ("module_store_switch_logout", new AObjectS28S0000000_19(14));
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((IAccountService.ILoginOrLogoutListener) it.next()).onAccountResult(5, true, 0, null);
        }
    }

    public static void LJIILIIL(C810080VjP c810080VjP) {
        LIZIZ.userService().updateUserInfo(c810080VjP);
    }

    public static void LJIIIIZZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyLogout, user logout success = ");
        sb.append(z);
        AccountLog.LIZJ("ModuleStore", StringBuilderCache.release(sb));
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((IAccountService.ILoginOrLogoutListener) it.next()).onAccountResult(3, z, 0, null);
        }
    }

    public static void LJII(User user) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notify login, uid: ");
        sb.append(user.getUid());
        AccountLog.LIZJ("ModuleStore", StringBuilderCache.release(sb));
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZ("module_store_login", new AObjectS85S0101000_19(user, 1));
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((IAccountService.ILoginOrLogoutListener) it.next()).onAccountResult(1, true, 0, user);
        }
    }

    public static void LJIIIZ(User user, boolean z) {
        if (user != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notify switch account switchSuccess = ");
            sb.append(z);
            sb.append(", uid: ");
            sb.append(user.getUid());
            AccountLog.LIZJ("ModuleStore", StringBuilderCache.release(sb));
        }
        if (AccountLoginConsumeSettings.LJFF()) {
            AccountLoginConsumeSettings.LIZ.LIZ("module_store_change", new AObjectS54S0110000_19(user, z, 1));
            return;
        }
        Iterator it = ((CopyOnWriteArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((IAccountService.ILoginOrLogoutListener) it.next()).onAccountResult(2, z, 0, user);
        }
    }

    public static void LJIIL(int i, int i2, Object obj) {
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult;
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult2;
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult3;
        IAccountService.OnLoginAndLogoutResult onLoginAndLogoutResult4;
        IAccountService iAccountService = LIZIZ;
        if (iAccountService instanceof AbstractC803710VXy) {
            AbstractC803710VXy abstractC803710VXy = (AbstractC803710VXy) iAccountService;
            if (i == 1) {
                C0VLM c0vlm = abstractC803710VXy.LIZJ;
                if (c0vlm != null) {
                    Log log = Log.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("BaseLoginService call mLoginParam = ");
                    sb.append(c0vlm.b);
                    sb.append(", mLoginParam?.onResul = ");
                    IAccountService.LoginParam loginParam = c0vlm.b;
                    if (loginParam != null) {
                        onLoginAndLogoutResult3 = loginParam.LIZLLL;
                    } else {
                        onLoginAndLogoutResult3 = null;
                    }
                    sb.append(onLoginAndLogoutResult3);
                    log.d("loginService", StringBuilderCache.release(sb));
                    IAccountService.LoginParam loginParam2 = c0vlm.b;
                    if (loginParam2 != null && (onLoginAndLogoutResult4 = loginParam2.LIZLLL) != null) {
                        onLoginAndLogoutResult4.onResult(i, i2, obj);
                        c0vlm.b = null;
                        if (obj instanceof C796510V6g) {
                            C796510V6g c796510V6g = (C796510V6g) obj;
                            EventBusWrapper.post(new C803820VYj(c796510V6g.LIZ, c796510V6g.LIZIZ, c796510V6g.LIZJ));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (i == 16) {
                if (abstractC803710VXy.LJFF == null) {
                    return;
                }
                Bundle bundle = new Bundle();
                if (obj instanceof Bundle) {
                    bundle = (Bundle) obj;
                }
                abstractC803710VXy.LJFF.LJ(i, i2, bundle);
                return;
            }
            C0VMG c0vmg = abstractC803710VXy.LJ;
            if (c0vmg != null && (onLoginAndLogoutResult2 = c0vmg.LIZJ) != null) {
                onLoginAndLogoutResult2.onResult(i, i2, obj);
            }
            C800490VLo c800490VLo = abstractC803710VXy.LJI;
            if (c800490VLo == null || (onLoginAndLogoutResult = c800490VLo.b) == null) {
                return;
            }
            onLoginAndLogoutResult.onResult(i, i2, obj);
            c800490VLo.b = null;
        }
    }
}
