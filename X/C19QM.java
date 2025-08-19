package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;

/* renamed from: X.19QM, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19QM extends ProfilePageFragmentV2.ProfilePageDelegate {
    public C835890Wjw LIZJ;
    public C19QO LIZLLL;
    public Aweme LJ;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LIZ() {
        C19QO c19qo = this.LIZLLL;
        if (c19qo != null) {
            c19qo.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final boolean LJI() {
        C19QO c19qo = this.LIZLLL;
        if (c19qo != null && c19qo.onBackPressed()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
        C19QO c19qo = this.LIZLLL;
        if (c19qo != null) {
            c19qo.Kw(z);
            this.LIZLLL.G3(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
        C19QO c19qo;
        if (z && (c19qo = this.LIZLLL) != null) {
            c19qo.OO();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(final Aweme aweme) {
        C835890Wjw c835890Wjw = this.LIZJ;
        if (c835890Wjw == null) {
            return;
        }
        if (c835890Wjw.isAdded()) {
            LJIIZILJ(aweme);
        } else {
            if (LIZLLL() == null) {
                return;
            }
            LIZLLL().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.19QN
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
                    if (fragment.equals(this.b.LIZJ)) {
                        this.b.LJIIZILJ(aweme);
                        if (this.b.LIZLLL() != null) {
                            this.b.LIZLLL().unregisterFragmentLifecycleCallbacks(this);
                        }
                    }
                }
            }, false);
        }
    }

    public final void LJIIZILJ(Aweme aweme) {
        IAdLandPageService iAdLandPageServiceLIZ = AdLandPageServiceImpl.LIZ();
        if (iAdLandPageServiceLIZ != null) {
            Object obj = this.LIZLLL;
            if (obj != null) {
                C835890Wjw c835890Wjw = this.LIZJ;
                Fragment fragment = (Fragment) obj;
                c835890Wjw.getClass();
                try {
                    FragmentTransaction fragmentTransactionBeginTransaction = c835890Wjw.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pag.del.pro87", "rem", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C19QO c19qoCreateMicroAppLynxContainerFragment = iAdLandPageServiceLIZ.createMicroAppLynxContainerFragment(aweme);
            this.LIZLLL = c19qoCreateMicroAppLynxContainerFragment;
            c19qoCreateMicroAppLynxContainerFragment.LLLLLJLJLL(this.LIZIZ);
            this.LJ = aweme;
            C835890Wjw c835890Wjw2 = this.LIZJ;
            Fragment fragment2 = (Fragment) this.LIZLLL;
            c835890Wjw2.getClass();
            try {
                FragmentTransaction fragmentTransactionBeginTransaction2 = c835890Wjw2.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.add(R.id.u0c, fragment2);
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.pag.del.pro87", "afr", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        if (this.LIZJ == null) {
            this.LIZJ = new C835890Wjw();
        }
        return this.LIZJ;
    }
}
