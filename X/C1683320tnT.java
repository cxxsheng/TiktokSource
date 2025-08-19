package X;

import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.extension.ThreadExtensionKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewpager.QViewPager2;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS864S0100000_33;

/* renamed from: X.0tnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683320tnT implements InterfaceC20207113vG {
    public final /* synthetic */ LandscapePiPBgPlayPresenter LIZ;

    @Override // X.InterfaceC20207113vG
    public final boolean isPlaying() {
        DPlayerState playerState;
        C09DR c09dr = this.LIZ.i;
        if (c09dr != null) {
            playerState = c09dr.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZ() {
        QArchLiveData<Boolean> qArchLiveData;
        C09DR c09dr = this.LIZ.i;
        if (c09dr != null) {
            c09dr.LJIJJLI(false);
        }
        C09DT c09dt = (C09DT) this.LIZ.getQContext().vmOfManager(C09DT.class);
        if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
            qArchLiveData.setValue(Boolean.TRUE);
        }
        C09DR c09dr2 = this.LIZ.i;
        if (c09dr2 != null) {
            c09dr2.resume();
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        landscapePiPBgPlayPresenter.getClass();
        ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(landscapePiPBgPlayPresenter, 493));
    }

    @Override // X.InterfaceC20207113vG
    public final void moveToPrevious() {
        int currentItem;
        ViewPager2 viewPager2;
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        QViewPager2 qViewPager2 = landscapePiPBgPlayPresenter.o;
        if (qViewPager2 != null && (viewPager2 = qViewPager2.getViewPager2()) != null) {
            currentItem = viewPager2.getCurrentItem();
        } else {
            currentItem = 0;
        }
        landscapePiPBgPlayPresenter.f0(currentItem, false, false);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = this.LIZ;
        landscapePiPBgPlayPresenter2.n = Integer.valueOf(landscapePiPBgPlayPresenter2.V().z4);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter3 = this.LIZ;
        InterfaceC1685040tqF interfaceC1685040tqF = landscapePiPBgPlayPresenter3.p;
        if (interfaceC1685040tqF != null) {
            C09DR c09dr = landscapePiPBgPlayPresenter3.i;
            if (c09dr != null) {
                c09dr.LJJLJ(interfaceC1685040tqF);
            }
            ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(landscapePiPBgPlayPresenter3, 492));
        }
    }

    @Override // X.InterfaceC20207113vG
    public final void tryPause() {
        QArchLiveData<Boolean> qArchLiveData;
        C09DT c09dt = (C09DT) this.LIZ.getQContext().vmOfManager(C09DT.class);
        if (c09dt != null && (qArchLiveData = c09dt.a) != null) {
            qArchLiveData.setValue(Boolean.FALSE);
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        Aweme currentAweme = landscapePiPBgPlayPresenter.getCurrentAweme();
        if (currentAweme != null) {
            LandscapeFeedItem landscapeFeedItem = landscapePiPBgPlayPresenter.V().A;
            String str = landscapePiPBgPlayPresenter.V().g1;
            HashMap<String, String> mapT = landscapePiPBgPlayPresenter.T(landscapePiPBgPlayPresenter.V().A);
            C09CE.LJ(landscapePiPBgPlayPresenter.V().t4.getValue(), landscapePiPBgPlayPresenter.V().u4, landscapePiPBgPlayPresenter.V().z, mapT);
            C09CE.LJJIIJ(currentAweme, landscapeFeedItem, str, "", mapT);
        }
        C09DR c09dr = this.LIZ.i;
        if (c09dr != null) {
            c09dr.pause();
        }
        this.LIZ.w.LIZJ();
    }

    public C1683320tnT(LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter) {
        this.LIZ = landscapePiPBgPlayPresenter;
    }

    @Override // X.InterfaceC20207113vG
    public final void seekTo(long j) {
        this.LIZ.w.LIZLLL(j);
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZJ(long j) {
        long currentPosition;
        long duration;
        C1689470txO videoInfo;
        C1689490txQ playInfo;
        C09DR c09dr = this.LIZ.i;
        if (c09dr != null && (playInfo = c09dr.getPlayInfo()) != null) {
            currentPosition = playInfo.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        C09DR c09dr2 = this.LIZ.i;
        if (c09dr2 != null && (videoInfo = c09dr2.getVideoInfo()) != null) {
            duration = videoInfo.getDuration();
        } else {
            duration = 0;
        }
        this.LIZ.w.LIZLLL(Math.min(Math.max(0L, currentPosition + j), duration));
    }

    @Override // X.InterfaceC20207113vG
    public final void LIZIZ(boolean z) {
        String aid;
        ViewPager2 viewPager2;
        InterfaceC1654450t2u<?> dataCenter;
        List<T> list;
        QViewPager2 qViewPager2 = this.LIZ.o;
        int currentItem = 0;
        if (qViewPager2 != null && (dataCenter = qViewPager2.getDataCenter()) != null && (list = dataCenter.getList()) != 0 && list.size() == 1) {
            return;
        }
        this.LIZ.V().u4 = Boolean.valueOf(z);
        LandscapeActivityVM landscapeActivityVMV = this.LIZ.V();
        Aweme currentAweme = this.LIZ.getCurrentAweme();
        if (currentAweme != null) {
            aid = currentAweme.getAid();
        } else {
            aid = null;
        }
        if (landscapeActivityVMV.wl1(aid) && !z) {
            this.LIZ.e0(0);
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
            landscapePiPBgPlayPresenter.n = Integer.valueOf(landscapePiPBgPlayPresenter.V().z4);
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = this.LIZ;
            InterfaceC1685040tqF interfaceC1685040tqF = landscapePiPBgPlayPresenter2.p;
            if (interfaceC1685040tqF != null) {
                C09DR c09dr = landscapePiPBgPlayPresenter2.i;
                if (c09dr != null) {
                    c09dr.LJJLJ(interfaceC1685040tqF);
                }
                ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(landscapePiPBgPlayPresenter2, 492));
                return;
            }
            return;
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter3 = this.LIZ;
        QViewPager2 qViewPager22 = landscapePiPBgPlayPresenter3.o;
        if (qViewPager22 != null && (viewPager2 = qViewPager22.getViewPager2()) != null) {
            currentItem = viewPager2.getCurrentItem();
        }
        landscapePiPBgPlayPresenter3.f0(currentItem, true, z);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter4 = this.LIZ;
        landscapePiPBgPlayPresenter4.n = Integer.valueOf(landscapePiPBgPlayPresenter4.V().z4);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter5 = this.LIZ;
        InterfaceC1685040tqF interfaceC1685040tqF2 = landscapePiPBgPlayPresenter5.p;
        if (interfaceC1685040tqF2 == null) {
            return;
        }
        C09DR c09dr2 = landscapePiPBgPlayPresenter5.i;
        if (c09dr2 != null) {
            c09dr2.LJJLJ(interfaceC1685040tqF2);
        }
        ThreadExtensionKt.postOnUiThread(new ALambdaS864S0100000_33(landscapePiPBgPlayPresenter5, 492));
    }
}
