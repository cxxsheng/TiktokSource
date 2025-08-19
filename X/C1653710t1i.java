package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;

/* renamed from: X.0t1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653710t1i extends DefaultFeedPlayerAbilityProvider {
    @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
    public final InterfaceC1653560t1T LJIILJJIL() {
        return new C1653690t1g();
    }

    @Override // com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider, X.InterfaceC1653550t1S
    public final void LJIJJ() {
        Fragment fragment;
        super.LJIJJ();
        VideoViewHolderProducerParams videoViewHolderProducerParams = this.LIZ;
        if (videoViewHolderProducerParams != null && (fragment = videoViewHolderProducerParams.LJ) != null) {
            QGroupPresenter qGroupPresenter = new QGroupPresenter();
            qGroupPresenter.add(new C1656410t64(fragment));
            qGroupPresenter.add(FamiliarFeedService.INSTANCE.getFamiliarFeedPlayPresenter(fragment));
            this.LJII = qGroupPresenter;
        }
    }
}
