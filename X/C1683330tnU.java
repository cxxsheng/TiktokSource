package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import java.util.HashMap;

/* renamed from: X.0tnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683330tnU implements InterfaceC20207113vG {
    public final /* synthetic */ LandscapeKeepBgPlayPresenter LIZ;

    @Override // X.InterfaceC20207113vG
    public final void LIZIZ(boolean z) {
    }

    @Override // X.InterfaceC20207113vG
    public final void moveToPrevious() {
    }

    @Override // X.InterfaceC20207113vG
    public final boolean isPlaying() {
        return this.LIZ.isPlaying();
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZ() {
        QArchLiveData<Boolean> qArchLiveData;
        C09DR c09dr = this.LIZ.w;
        if (c09dr != null) {
            c09dr.LJIJJLI(false);
        }
        C09DT c09dt = (C09DT) this.LIZ.getQContext().vmOfManager(C09DT.class);
        if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        C09DR c09dr2 = this.LIZ.w;
        if (c09dr2 != null) {
            c09dr2.resume();
        }
    }

    @Override // X.InterfaceC20207113vG
    public final void tryPause() {
        QArchLiveData<Boolean> qArchLiveData;
        C09DT c09dt = (C09DT) this.LIZ.getQContext().vmOfManager(C09DT.class);
        if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter = this.LIZ;
        Aweme currentAweme = landscapeKeepBgPlayPresenter.getCurrentAweme();
        if (currentAweme != null) {
            LandscapeFeedItem landscapeFeedItem = landscapeKeepBgPlayPresenter.l;
            String str = landscapeKeepBgPlayPresenter.LLJZ().g1;
            HashMap<String, String> mapLLJLILLLLZIIL = landscapeKeepBgPlayPresenter.LLJLILLLLZIIL();
            C09CE.LJ(landscapeKeepBgPlayPresenter.LLJZ().t4.getValue(), landscapeKeepBgPlayPresenter.LLJZ().u4, landscapeKeepBgPlayPresenter.LLJZ().z, mapLLJLILLLLZIIL);
            C09CE.LJJIIJ(currentAweme, landscapeFeedItem, str, "", mapLLJLILLLLZIIL);
        }
        C09DR c09dr = this.LIZ.w;
        if (c09dr != null) {
            c09dr.pause();
        }
        this.LIZ.G.LIZ();
    }

    public C1683330tnU(LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter) {
        this.LIZ = landscapeKeepBgPlayPresenter;
    }

    @Override // X.InterfaceC20207113vG
    public final void seekTo(long j) {
        this.LIZ.G.LIZIZ(j);
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZJ(long j) {
        long currentPosition;
        long duration;
        C1689470txO videoInfo;
        C1689490txQ playInfo;
        C09DR c09dr = this.LIZ.w;
        if (c09dr != null && (playInfo = c09dr.getPlayInfo()) != null) {
            currentPosition = playInfo.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        C09DR c09dr2 = this.LIZ.w;
        if (c09dr2 != null && (videoInfo = c09dr2.getVideoInfo()) != null) {
            duration = videoInfo.getDuration();
        } else {
            duration = 0;
        }
        this.LIZ.G.LIZIZ(Math.min(Math.max(0L, currentPosition + j), duration));
    }
}
