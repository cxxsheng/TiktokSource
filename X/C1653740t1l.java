package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.player.base.DefaultFeedPlayerAbilityProvider;

/* renamed from: X.0t1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653740t1l extends DefaultFeedPlayerAbilityProvider {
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
            QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
            qGroupPresenter2.add(new C1656410t64(fragment));
            qGroupPresenter2.add(new C1654860t3Z(fragment));
            this.LJII = qGroupPresenter2;
        }
    }
}
