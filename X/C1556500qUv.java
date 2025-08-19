package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556500qUv extends BaseAdFeedComponent implements InterfaceC1556530qUy {
    public AdPopUpWebPageCore A;
    public C1567840qnD B;
    public boolean C;
    public boolean D;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.POP_UP_WEB_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.A = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        AdPopUpWebPageCore adPopUpWebPageCore = this.A;
        if (adPopUpWebPageCore != null) {
            adPopUpWebPageCore.LIZIZ();
        }
    }

    @Override // X.InterfaceC1556530qUy
    public final void onHide() {
        C1673830tYA<Boolean> c1673830tYA;
        C1567840qnD c1567840qnD = this.B;
        if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
            c1673830tYA.setValue(Boolean.FALSE);
        }
    }

    @Override // X.InterfaceC1556530qUy
    public final void onShow() {
        C1673830tYA<Boolean> c1673830tYA;
        C1567840qnD c1567840qnD = this.B;
        if (c1567840qnD != null && (c1673830tYA = c1567840qnD.a) != null) {
            c1673830tYA.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1567840qnD c1567840qnD = null;
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1567840qnD = (C1567840qnD) viewModelProviderLIZ.get(C1567840qnD.class);
            }
            this.B = c1567840qnD;
        }
    }

    @Override // X.InterfaceC1556530qUy
    public final void LJJII() {
        C1673830tYA<String> c1673830tYA;
        String aid;
        if (!this.D) {
            return;
        }
        this.D = false;
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.o) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        if (this.A == null) {
            this.A = new AdPopUpWebPageCore(this.a.getFragment(), this.a.getAweme(), this);
        }
        AdPopUpWebPageCore adPopUpWebPageCore = this.A;
        if (adPopUpWebPageCore != null) {
            adPopUpWebPageCore.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        this.C = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1556500qUv(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        AdPopUpWebPageCore adPopUpWebPageCore = this.A;
        if (adPopUpWebPageCore != null) {
            adPopUpWebPageCore.LJFF = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        this.C = true;
        AdPopUpWebPageCore adPopUpWebPageCore = this.A;
        if (adPopUpWebPageCore != null) {
            adPopUpWebPageCore.LIZJ(System.currentTimeMillis() - adPopUpWebPageCore.LJFF);
        }
    }

    @Override // X.InterfaceC1556530qUy
    public final void LJJIFFI(Integer num) {
        C1673830tYA<String> c1673830tYA;
        String aid;
        if (num != null && num.intValue() == 55) {
            return;
        }
        this.D = !this.C;
        if (num != null && num.intValue() == 3) {
            this.D = true;
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.n) != null) {
            Aweme aweme = this.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            c1673830tYA.setValue(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        Fragment fragment;
        FragmentActivity activity;
        C1555720qTf c1555720qTfLIZ;
        InterfaceC1556530qUy interfaceC1556530qUy;
        super.LJJJJJ(str);
        this.C = false;
        AdPopUpWebPageCore adPopUpWebPageCore = this.A;
        if (adPopUpWebPageCore != null && adPopUpWebPageCore.LIZLLL != null && (fragment = adPopUpWebPageCore.LIZ) != null && (activity = fragment.getActivity()) != null && (c1555720qTfLIZ = AdPopUpWebPageCore.Companion.LIZ(activity)) != null && c1555720qTfLIZ.isShowing() && !AdPopUpWebPageCore.Companion.LIZJ(adPopUpWebPageCore.LIZIZ) && (interfaceC1556530qUy = adPopUpWebPageCore.LIZJ) != null) {
            interfaceC1556530qUy.LJJIFFI(null);
        }
    }
}
