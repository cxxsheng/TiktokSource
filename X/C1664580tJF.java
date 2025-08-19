package X;

import com.ss.android.ugc.aweme.feed.quick.presenter.FeedStickerPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* renamed from: X.0tJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664580tJF implements InterfaceC1667750tOM {
    public boolean LIZ;
    public final /* synthetic */ FeedStickerPresenter LIZIZ;

    @Override // X.InterfaceC1667750tOM
    public final void LIZ() {
    }

    @Override // X.InterfaceC1667750tOM
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1667750tOM
    public final void LIZIZ() {
        this.LIZ = false;
        if (!C13E4.LJ()) {
            return;
        }
        FeedStickerPresenter feedStickerPresenter = this.LIZIZ;
        InterfaceC928600aAB interfaceC928600aAB = feedStickerPresenter.d.LIZIZ;
        if (interfaceC928600aAB != null) {
            this.LIZ = true;
            interfaceC928600aAB.handlePlay(feedStickerPresenter.f, false, false);
        }
    }

    @Override // X.InterfaceC1667750tOM
    public final void LIZJ() {
        if (!this.LIZ) {
            return;
        }
        FeedStickerPresenter feedStickerPresenter = this.LIZIZ;
        InterfaceC928600aAB interfaceC928600aAB = feedStickerPresenter.d.LIZIZ;
        if (interfaceC928600aAB != null) {
            interfaceC928600aAB.handlePlay(feedStickerPresenter.f, false, false);
        }
    }

    @Override // X.InterfaceC1667750tOM
    public final void LJ() {
        if (C13E4.LJ()) {
            return;
        }
        FeedStickerPresenter feedStickerPresenter = this.LIZIZ;
        InterfaceC928600aAB interfaceC928600aAB = feedStickerPresenter.d.LIZIZ;
        if (interfaceC928600aAB != null) {
            interfaceC928600aAB.handlePlay(feedStickerPresenter.f, true, false);
        }
    }

    public C1664580tJF(FeedStickerPresenter feedStickerPresenter) {
        this.LIZIZ = feedStickerPresenter;
    }

    @Override // X.InterfaceC1667750tOM
    public final void LJFF(OptionsBean optionsBean) {
        MutableSharedFlow<OptionsBean> mutableSharedFlow;
        FeedItemFragmentVM feedItemFragmentVM = this.LIZIZ.g;
        if (feedItemFragmentVM != null && (mutableSharedFlow = feedItemFragmentVM.d6) != null) {
            mutableSharedFlow.tryEmit(optionsBean);
        }
    }
}
