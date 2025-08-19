package X;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.face2face.experiment.F2fOnboardingExp;
import com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2fOnboardingGuideDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362140lRR {
    public static void LIZ(FragmentManager fragmentManager, C1355310lGQ f2fOnboardingVM) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(f2fOnboardingVM, "f2fOnboardingVM");
        if (!((Boolean) F2fOnboardingExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_f2f_onboarding_guide_dialog", 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasShow");
        sb.append(AccountProxyService.userService().getCurUserId());
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean(StringBuilderCache.release(sb), false) || fragmentManager.findFragmentByTag("F2fOnboardingGuideDialog") != null) {
            return;
        }
        F2fOnboardingGuideDialog f2fOnboardingGuideDialog = new F2fOnboardingGuideDialog();
        f2fOnboardingVM.a = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(f2fOnboardingGuideDialog, "F2fOnboardingGuideDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("social_f2f_onboarding_guide_dialog", 1);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hasShow");
        sb2.append(AccountProxyService.userService().getCurUserId());
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeBoolean(StringBuilderCache.release(sb2), true);
    }
}
