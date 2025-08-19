package X;

import Y.AObjectS181S0100000_44;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.displayscheduler.PlayerProgressScheduler;
import com.ss.android.ugc.aweme.commercialize.feed.displayscheduler.RemainingTimeScheduler;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18TT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18TT extends BaseAdFeedComponent {
    public InterfaceC21326018Rb A;
    public final AObjectS181S0100000_44 B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.DisplayScheduler;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<InterfaceC21325918Ra> c1673830tYA;
        super.LJJJJL();
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.v) != null) {
            c1673830tYA.removeObserver(this.B);
        }
        InterfaceC21326018Rb interfaceC21326018Rb = this.A;
        if (interfaceC21326018Rb != null) {
            interfaceC21326018Rb.release();
        }
        this.A = null;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        InterfaceC21326018Rb playerProgressScheduler;
        C1673830tYA<InterfaceC21325918Ra> c1673830tYA;
        C1673830tYA<InterfaceC21326018Rb> c1673830tYA2;
        super.LJJIJLIJ();
        if (CommonAdDataBaseUtils.LJLJL(this.a.getAweme())) {
            playerProgressScheduler = new RemainingTimeScheduler(this.a);
        } else {
            playerProgressScheduler = new PlayerProgressScheduler(this.a);
        }
        this.A = playerProgressScheduler;
        playerProgressScheduler.init();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1573600qwV c1573600qwVLIZ = C1573590qwU.LIZ(fragment);
            if (c1573600qwVLIZ != null && (c1673830tYA2 = c1573600qwVLIZ.a) != null) {
                c1673830tYA2.setValue(this.A);
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA = adFeedPlayerVM.v) != null) {
                c1673830tYA.observe(fragment, this.B, false);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18TT(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new AObjectS181S0100000_44(this, 81);
    }
}
