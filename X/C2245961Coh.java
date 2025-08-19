package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.service.MainActivityTabService;
import com.ss.android.ugc.aweme.service.MainActivityTabServiceImpl;
import kotlin.Lazy;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Coh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245961Coh implements InterfaceC1866240yYV {
    public static final /* synthetic */ int LIZ = 0;

    public final boolean LIZIZ() {
        if (!NotificationManager.LIZ().LJJ() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        if (NotificationManager.LIZ().LJJIII(AppMonitor.INSTANCE.getCurrentActivity())) {
            return false;
        }
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
        if (value != null && value.LIZ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ() {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof IMainActivity) {
            MainActivityTabService mainActivityTabServiceLJI = MainActivityTabServiceImpl.LJI();
            if (mainActivityTabServiceLJI.LIZLLL(currentActivity)) {
                if (((IMainActivity) currentActivity).getCurFragment() instanceof InterfaceC2209291BSa) {
                    IMFPageAbility.LLZ.getClass();
                    Fragment fragmentLIZ = IMFPageAbility.Companion.LIZ((FragmentActivity) currentActivity);
                    if ((fragmentLIZ instanceof C20234413zf) || (fragmentLIZ instanceof C20234513zg) || (fragmentLIZ instanceof C1BXO)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if ((mainActivityTabServiceLJI.LIZIZ(currentActivity) || FamiliarTabService.INSTANCE.baseService().LLIIL(currentActivity)) && (((IMainActivity) currentActivity).getCurFragment() instanceof C1BXO)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZJ(String str) {
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        C1B0H c1b0h = new C1B0H(StringsKt__StringsJVMKt.replace$default(str, "sslocal", "aweme", false, 4, (Object) null));
        c1b0h.LIZIZ("video_from", "from_forward_push");
        c2249061Cth.LJI(currentActivity, c1b0h.LIZJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245961Coh.LIZLLL(java.lang.String, java.lang.String):void");
    }
}
