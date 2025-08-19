package X;

import Y.AObjectS158S0100000_20;
import Y.AObjectS166S0100000_29;
import Y.AObjectS170S0100000_33;
import Y.AObjectS87S0200000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.base.ui.TagLayout;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673020tWr extends BaseAdFeedComponent {
    public View A;
    public View B;
    public C195J C;
    public TagLayout D;
    public View E;
    public FeedItemFragmentVM F;
    public C1572910qvO G;
    public final AObjectS87S0200000_33 H;
    public final AObjectS170S0100000_33 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS158S0100000_20 f3614J;
    public final AObjectS170S0100000_33 K;
    public final AObjectS166S0100000_29 L;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_TAG;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        TagLayout tagLayout = this.D;
        if (tagLayout != null) {
            tagLayout.setAlpha(1.0f);
        }
        TagLayout tagLayout2 = this.D;
        if (tagLayout2 != null) {
            tagLayout2.setTranslationY(0.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        ViewGroup viewGroup;
        super.LJJJJJL();
        if (this.D == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.i1j);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
        }
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<C192F> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        QLiveData<FollowStatus> qLiveData;
        super.LJJJJL();
        FeedItemFragmentVM feedItemFragmentVM = this.F;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10067t) != null) {
            qLiveData.removeObserver(this.H);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.q) != null) {
            c1673830tYA3.removeObserver(this.K);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.p) != null) {
            c1673830tYA2.removeObserver(this.K);
        }
        C1572910qvO c1572910qvO = this.G;
        if (c1572910qvO != null) {
            c1572910qvO.n.removeObserver(this.I);
            c1572910qvO.s.removeObserver(this.f3614J);
        }
        C195J c195j = this.C;
        if (c195j != null && (c1673830tYA = c195j.a) != null) {
            c1673830tYA.removeObserver(this.L);
        }
        TagLayout tagLayout = this.D;
        if (tagLayout != null) {
            tagLayout.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572910qvO c1572910qvO;
        C195J c195j;
        ViewModelProvider.Factory factory;
        C1673830tYA<C192F> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        QLiveData<FollowStatus> qLiveData;
        QViewModelOwner qViewModelOwner;
        TagLayout tagLayout;
        super.LJJIJLIJ();
        TagLayout tagLayout2 = (TagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._2z_res_0x7f0a04da);
        if (tagLayout2 == null) {
            return;
        }
        this.D = tagLayout2;
        tagLayout2.setBusinessManager(new C2253661D2r());
        TagLayout tagLayout3 = this.D;
        if (tagLayout3 != null) {
            tagLayout3.setEnableReverseExp(true);
        }
        TagLayout tagLayout4 = this.D;
        if (tagLayout4 != null) {
            tagLayout4.setEventType(this.a.getEventType());
        }
        Aweme aweme = this.a.getAweme();
        FeedItemFragmentVM feedItemFragmentVM = null;
        if (aweme != null && (tagLayout = this.D) != null) {
            tagLayout.LJFF(aweme, null, TagLayout.o);
            if (tagLayout.getVisibility() == 0) {
                this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.bh4);
                this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._1r_res_0x7f0a04aa);
            }
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != 0) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572910qvO = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
            } else {
                c1572910qvO = null;
            }
            this.G = c1572910qvO;
            ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ2 != null) {
                c195j = (C195J) viewModelProviderLIZ2.get(C195J.class);
            } else {
                c195j = null;
            }
            this.C = c195j;
            if ((fragment instanceof QViewModelOwner) && (qViewModelOwner = (QViewModelOwner) fragment) != null) {
                factory = qViewModelOwner.getFactory();
            } else {
                factory = null;
            }
            ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, factory, true);
            if (viewModelProviderLIZ3 != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ3.get(FeedItemFragmentVM.class);
            }
            this.F = feedItemFragmentVM;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10067t) != null) {
                qLiveData.observe(fragment, this.H);
            }
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.q) != null) {
                c1673830tYA3.observe(fragment, this.K, false);
            }
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.p) != null) {
                c1673830tYA2.observe(fragment, this.K, false);
            }
            C1572910qvO c1572910qvO2 = this.G;
            if (c1572910qvO2 != null) {
                c1572910qvO2.n.observe(fragment, this.I);
                c1572910qvO2.s.observe(fragment, this.f3614J);
            }
            C195J c195j2 = this.C;
            if (c195j2 != null && (c1673830tYA = c195j2.a) != null) {
                c1673830tYA.observe(fragment, this.L, false);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (command.LIZ) {
            TagLayout tagLayout = this.D;
            if (tagLayout != null) {
                tagLayout.setVisibility(8);
                return;
            }
            return;
        }
        TagLayout tagLayout2 = this.D;
        if (tagLayout2 == null) {
            return;
        }
        tagLayout2.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673020tWr(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.H = new AObjectS87S0200000_33(provider, this, 31);
        this.I = new AObjectS170S0100000_33(this, 414);
        this.f3614J = new AObjectS158S0100000_20(this, 144);
        this.K = new AObjectS170S0100000_33(this, 413);
        this.L = new AObjectS166S0100000_29(this, 282);
    }
}
