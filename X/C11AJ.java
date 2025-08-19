package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ad_xplayer_api.AdXPlayerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2;

/* renamed from: X.11AJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11AJ extends ProfilePageFragmentV2.ProfilePageDelegate {
    public Aweme LIZJ;
    public C297090Bdw LIZLLL;

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Aweme LJ() {
        return this.LIZJ;
    }

    public final void LJIIZILJ() {
        C297090Bdw c297090Bdw = this.LIZLLL;
        if (c297090Bdw == null) {
            return;
        }
        if (c297090Bdw.isAdded()) {
            AdXPlayerService.Companion.get().getAdXPlayerContainer().LLLLLJLJLL(this.LIZIZ);
        } else {
            if (LIZLLL() == null) {
                return;
            }
            LIZLLL().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.11AK
                @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                public final void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
                    if (fragment.equals(this.a.LIZLLL)) {
                        C11AJ c11aj = this.a;
                        c11aj.getClass();
                        InterfaceC19767012Fl adXPlayerContainer = AdXPlayerService.Companion.get().getAdXPlayerContainer();
                        c11aj.getClass();
                        adXPlayerContainer.LLLLLJLJLL(c11aj.LIZIZ);
                        if (this.a.LIZLLL() != null) {
                            this.a.LIZLLL().unregisterFragmentLifecycleCallbacks(this);
                        }
                    }
                }
            }, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIIIZZ(Aweme aweme) {
        this.LIZJ = aweme;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming LJIIIZ(Aweme aweme) {
        return ProfilePageFragmentV2.ProfilePageDelegate.LoadAwemeTiming.OnPageSwipStart;
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final void LJIIJJI(boolean z) {
        LIZIZ("ProfilePageDelegateCloudGame#onPageSwipeEnd", z);
        if (z) {
            LJIIZILJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.ProfilePageFragmentV2.ProfilePageDelegate
    public final Fragment LJII(Bundle bundle, Aweme aweme) {
        if (this.LIZLLL == null) {
            this.LIZLLL = new C297090Bdw();
            if (ABManager.getInstance().getIntValue(true, "new_page_fragment_cloud_game_ui_pre_load", 31744, 1) == 1) {
                LJIIZILJ();
            }
        }
        return this.LIZLLL;
    }
}
