package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.LandscapeKeepBgPlayPresenter;

/* renamed from: X.0tnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683340tnV {
    public final /* synthetic */ LandscapeKeepBgPlayPresenter LIZ;
    public final /* synthetic */ Fragment LIZIZ;

    public final void LIZJ() {
        InterfaceC1671250tU0 interfaceC1671250tU0;
        CrashlyticsWrapper.log(6, "LandscapeKeepBgPlayPresenter", "unbindService");
        InterfaceC1671250tU0 interfaceC1671250tU02 = this.LIZ.v;
        if (interfaceC1671250tU02 != null && interfaceC1671250tU02.LIZLLL() && (interfaceC1671250tU0 = this.LIZ.v) != null) {
            interfaceC1671250tU0.LJII();
        }
    }

    public final void LIZ() {
        int i;
        long currentPosition;
        C1689490txQ playInfo;
        if (this.LIZ.isPlaying()) {
            i = 3;
        } else {
            i = 2;
        }
        LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter = this.LIZ;
        InterfaceC1671250tU0 interfaceC1671250tU0 = landscapeKeepBgPlayPresenter.v;
        if (interfaceC1671250tU0 != null) {
            C09DR c09dr = landscapeKeepBgPlayPresenter.w;
            if (c09dr != null && (playInfo = c09dr.getPlayInfo()) != null) {
                currentPosition = playInfo.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            interfaceC1671250tU0.LJIIIZ(i, currentPosition);
        }
    }

    public final void LIZIZ(long j) {
        C1689470txO videoInfo;
        int i;
        int i2 = 3;
        if (j <= 0) {
            C09DR c09dr = this.LIZ.w;
            if (c09dr != null) {
                c09dr.seek(0.0f);
            }
            LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter = this.LIZ;
            if (!landscapeKeepBgPlayPresenter.isPlaying()) {
                i2 = 2;
            }
            InterfaceC1671250tU0 interfaceC1671250tU0 = landscapeKeepBgPlayPresenter.v;
            if (interfaceC1671250tU0 != null) {
                interfaceC1671250tU0.LJIIIZ(i2, 0L);
                return;
            }
            return;
        }
        LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter2 = this.LIZ;
        C09DR c09dr2 = landscapeKeepBgPlayPresenter2.w;
        if (c09dr2 == null || (videoInfo = c09dr2.getVideoInfo()) == null) {
            return;
        }
        long duration = videoInfo.getDuration();
        if (j >= duration) {
            C09DR c09dr3 = landscapeKeepBgPlayPresenter2.w;
            if (c09dr3 != null) {
                c09dr3.seek(0.0f);
            }
            if (landscapeKeepBgPlayPresenter2.isPlaying()) {
                i = 3;
            } else {
                i = 2;
            }
            InterfaceC1671250tU0 interfaceC1671250tU02 = landscapeKeepBgPlayPresenter2.v;
            if (interfaceC1671250tU02 != null) {
                interfaceC1671250tU02.LJIIIZ(i, 0L);
            }
        }
        if (duration < 0) {
            return;
        }
        c09dr2.seek((j * 100.0f) / duration);
        if (!landscapeKeepBgPlayPresenter2.isPlaying()) {
            i2 = 2;
        }
        InterfaceC1671250tU0 interfaceC1671250tU03 = landscapeKeepBgPlayPresenter2.v;
        if (interfaceC1671250tU03 == null) {
            return;
        }
        interfaceC1671250tU03.LJIIIZ(i2, j);
    }

    public C1683340tnV(LandscapeKeepBgPlayPresenter landscapeKeepBgPlayPresenter, Fragment fragment) {
        this.LIZ = landscapeKeepBgPlayPresenter;
        this.LIZIZ = fragment;
    }
}
