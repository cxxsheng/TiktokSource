package X;

import Y.AObserverS263S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1673160tX5 extends BaseAdFeedComponent {
    public C0YXU A;
    public C1673130tX2 B;
    public final AObserverS263S0100000_33 C;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.AD_DYNAMIC_COLOR;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        this.A = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        C0YXU c0yxu = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null) {
            c0yxu = (C0YXU) viewModelProviderLIZ.get(C0YXU.class);
        }
        this.A = c0yxu;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C0YXU c0yxu;
        C1673830tYA<Pair<Boolean, Long>> c1673830tYA;
        super.LJJJJJL();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (c0yxu = this.A) != null && (c1673830tYA = c0yxu.a) != null) {
            c1673830tYA.observe(fragment, this.C, false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        C1673830tYA<Pair<Boolean, Long>> c1673830tYA;
        super.LJJJJLI();
        C0YXU c0yxu = this.A;
        if (c0yxu != null && (c1673830tYA = c0yxu.a) != null) {
            c1673830tYA.removeObserver(this.C);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1673160tX5(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = new AObserverS263S0100000_33(this, 81);
    }
}
