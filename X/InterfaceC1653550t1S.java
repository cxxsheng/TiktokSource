package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.player.FeedPlayerModule;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.player.base.IFeedPlayerAbility;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;

/* renamed from: X.0t1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1653550t1S extends IFeedPlayerAbility {
    void LIZ();

    InterfaceC1653790t1q LIZIZ(View view);

    void LJFF(boolean z, boolean z2);

    void LJI(boolean z);

    void LJIIIIZZ(String str, Aweme aweme, int i);

    BaseFeedPlayerView LJIIIZ(ViewGroup viewGroup, VideoViewHolder videoViewHolder, VideoViewHolderProducerParams videoViewHolderProducerParams, InterfaceC20176913qO interfaceC20176913qO);

    void LJIIJ(InterfaceC1653680t1f interfaceC1653680t1f);

    QGroupPresenter LJIIJJI();

    void LJIIL(int i);

    boolean LJIILIIL();

    InterfaceC1653560t1T LJIILJJIL();

    boolean LJIILL(Aweme aweme);

    void LJIILLIIL(Aweme aweme, int i, IFeedViewHolder iFeedViewHolder, VideoViewHolderProducerParams videoViewHolderProducerParams, C1025120cfr c1025120cfr, FeedItemFragmentVM feedItemFragmentVM, C927860a8z c927860a8z, C1653580t1V c1653580t1V, InterfaceC1653680t1f interfaceC1653680t1f, View view);

    void LJIIZILJ(IFeedViewHolder iFeedViewHolder, VideoViewHolderProducerParams videoViewHolderProducerParams, BaseFeedPlayerView baseFeedPlayerView, FrameLayout frameLayout);

    FeedPlayerModule LJIJ();

    InterfaceC20176913qO LJIJI();

    void LJIJJ();

    void bind();

    VideoSurfaceHolder getSurfaceHolder();

    void onDestroyView();

    void onScrollEnd();

    void onScrolling();
}
