package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.model.BgPlayAbilityConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayAutoPlayConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.VideoPlayManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683300tnR {
    public final /* synthetic */ LandscapePiPBgPlayPresenter LIZ;

    public final void LJ() {
        InterfaceC1671250tU0 interfaceC1671250tU0;
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "unbindService");
        InterfaceC1671250tU0 interfaceC1671250tU02 = this.LIZ.h;
        if (interfaceC1671250tU02 != null && interfaceC1671250tU02.LIZLLL() && (interfaceC1671250tU0 = this.LIZ.h) != null) {
            interfaceC1671250tU0.LJII();
        }
    }

    public final void LIZJ() {
        DPlayerState playerState;
        int i;
        long currentPosition;
        C1689490txQ playInfo;
        C09DR c09dr = this.LIZ.i;
        if (c09dr != null) {
            playerState = c09dr.getPlayerState();
        } else {
            playerState = null;
        }
        if (playerState == DPlayerState.STATE_PLAYING) {
            i = 3;
        } else {
            i = 2;
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        InterfaceC1671250tU0 interfaceC1671250tU0 = landscapePiPBgPlayPresenter.h;
        if (interfaceC1671250tU0 != null) {
            C09DR c09dr2 = landscapePiPBgPlayPresenter.i;
            if (c09dr2 != null && (playInfo = c09dr2.getPlayInfo()) != null) {
                currentPosition = playInfo.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            interfaceC1671250tU0.LJIIIZ(i, currentPosition);
        }
    }

    public final void LIZIZ() {
        boolean zBooleanValue;
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "stopBgPlay");
        this.LIZ.V().u4 = null;
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        landscapePiPBgPlayPresenter.m0(landscapePiPBgPlayPresenter.x);
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = this.LIZ;
        C09DR c09dr = landscapePiPBgPlayPresenter2.i;
        if (c09dr != null) {
            Boolean bool = landscapePiPBgPlayPresenter2.j;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            c09dr.LJIJJLI(zBooleanValue);
        }
        C09DR c09dr2 = this.LIZ.i;
        if (c09dr2 != null) {
            c09dr2.setRadioModeEnable(false);
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter3 = this.LIZ;
        landscapePiPBgPlayPresenter3.p = null;
        InterfaceC1671250tU0 interfaceC1671250tU0 = landscapePiPBgPlayPresenter3.h;
        if (interfaceC1671250tU0 != null && interfaceC1671250tU0.LIZLLL()) {
            LJ();
        }
        if (BgAudioPlaybackModeConfig.LIZIZ() && PortraitSupportTimingCloseExp.LIZ()) {
            VideoPlayManager.LIZ.getClass();
            VideoPlayManager.LIZ().removeObserver((Observer) this.LIZ.s.getValue());
            VideoPlayManager.LIZIZ().removeObserver((Observer) this.LIZ.f11100t.getValue());
        }
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = false;
    }

    public final void LIZ() {
        C09DR c09dr;
        Boolean boolValueOf;
        CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "startBgPlay");
        C2062207vl c2062207vl = BgAudioPlayAutoPlayConfig.LIZ;
        if ((BgAudioPlayAutoPlayConfig.LIZLLL(this.LIZ.V().g1) || (this.LIZ.b0() && this.LIZ.V().C3)) && C1671290tU4.LJI() && (c09dr = this.LIZ.i) != null) {
            c09dr.setRadioModeEnable(true);
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
        C09DR c09dr2 = landscapePiPBgPlayPresenter.i;
        String aid = null;
        if (c09dr2 != null) {
            boolValueOf = Boolean.valueOf(c09dr2.LJJLL());
        } else {
            boolValueOf = null;
        }
        landscapePiPBgPlayPresenter.j = boolValueOf;
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = this.LIZ;
        landscapePiPBgPlayPresenter2.f11099m = false;
        C09DR c09dr3 = landscapePiPBgPlayPresenter2.i;
        if (c09dr3 != null) {
            c09dr3.LJIJJLI(false);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        C1068800doJ.LJFF(eventMapBuilderNewBuilder, this.LIZ, CollectionsKt__CollectionsKt.emptyList());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("background_play_start", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter", "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePiPBgPlayPresenter$bgPlayAbilityProxy$1", "bindService", "()V", "0");
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter3 = this.LIZ;
        if (landscapePiPBgPlayPresenter3.h == null) {
            FragmentActivity activity = QPresenterKt.getActivity(landscapePiPBgPlayPresenter3);
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter4 = this.LIZ;
            landscapePiPBgPlayPresenter4.h = KeepBgPlayServiceImpl.LJFF().LJ(activity, landscapePiPBgPlayPresenter4.getCurrentAweme());
            CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "buildConnection");
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter5 = this.LIZ;
        InterfaceC1671250tU0 interfaceC1671250tU0 = landscapePiPBgPlayPresenter5.h;
        if (interfaceC1671250tU0 != null) {
            if (BgAudioPlaybackModeConfig.LIZIZ()) {
                if (BgAudioPlaybackModeConfig.LIZIZ()) {
                    if (landscapePiPBgPlayPresenter5.b0() && C1671290tU4.LJII()) {
                        LandscapeActivityVM landscapeActivityVMV = landscapePiPBgPlayPresenter5.V();
                        Aweme currentAweme = landscapePiPBgPlayPresenter5.getCurrentAweme();
                        if (currentAweme != null) {
                            aid = currentAweme.getAid();
                        }
                        interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(true, false, false, landscapeActivityVMV.ul1(aid), landscapePiPBgPlayPresenter5.V().C3, 6));
                    } else {
                        interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(false, true, true, false, false, 24));
                    }
                }
            } else if (BgAudioPlayAutoPlayConfig.LIZLLL(landscapePiPBgPlayPresenter5.V().g1) && C1671290tU4.LJI() && landscapePiPBgPlayPresenter5.V().C3) {
                LandscapeActivityVM landscapeActivityVMV2 = landscapePiPBgPlayPresenter5.V();
                Aweme currentAweme2 = landscapePiPBgPlayPresenter5.getCurrentAweme();
                if (currentAweme2 != null) {
                    aid = currentAweme2.getAid();
                }
                interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(true, false, false, !landscapeActivityVMV2.ul1(aid), true, 6));
            } else {
                interfaceC1671250tU0.LIZIZ(new BgPlayAbilityConfig(false, true, true, false, false, 24));
            }
        }
        InterfaceC1671250tU0 interfaceC1671250tU02 = this.LIZ.h;
        if (interfaceC1671250tU02 != null && !interfaceC1671250tU02.LIZLLL()) {
            Aweme currentAweme3 = this.LIZ.getCurrentAweme();
            if (currentAweme3 != null) {
                LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter6 = this.LIZ;
                CrashlyticsWrapper.log(6, "LandscapePiPBgPlayPresenter", "bindService");
                InterfaceC1671250tU0 interfaceC1671250tU03 = landscapePiPBgPlayPresenter6.h;
                if (interfaceC1671250tU03 != null) {
                    interfaceC1671250tU03.LJI(landscapePiPBgPlayPresenter6);
                }
                InterfaceC1671250tU0 interfaceC1671250tU04 = landscapePiPBgPlayPresenter6.h;
                if (interfaceC1671250tU04 != null) {
                    interfaceC1671250tU04.LIZ(landscapePiPBgPlayPresenter6.v);
                }
                InterfaceC1671250tU0 interfaceC1671250tU05 = landscapePiPBgPlayPresenter6.h;
                if (interfaceC1671250tU05 != null) {
                    interfaceC1671250tU05.LJIIIIZZ(currentAweme3);
                }
            }
        } else {
            InterfaceC1671250tU0 interfaceC1671250tU06 = this.LIZ.h;
            if (interfaceC1671250tU06 != null) {
                interfaceC1671250tU06.LIZJ();
            }
        }
        LIZJ();
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter7 = this.LIZ;
        C1683290tnQ c1683290tnQ = landscapePiPBgPlayPresenter7.x;
        if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            C09DR c09dr4 = landscapePiPBgPlayPresenter7.i;
            if (c09dr4 != null) {
                c09dr4.LJLZ(c1683290tnQ);
            }
        } else {
            ToolsExtKt.runInUIThread(new ALambdaS558S0200000_33(landscapePiPBgPlayPresenter7, c1683290tnQ, 49));
        }
        if (BgAudioPlaybackModeConfig.LIZIZ() && PortraitSupportTimingCloseExp.LIZ()) {
            VideoPlayManager.LIZ.getClass();
            VideoPlayManager.LIZ().observeForever((Observer) this.LIZ.s.getValue());
            VideoPlayManager.LIZIZ().observeForever((Observer) this.LIZ.f11100t.getValue());
        }
        VideoPlayManager.LIZ.getClass();
        VideoPlayManager.LJFF = true;
    }

    public C1683300tnR(LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter) {
        this.LIZ = landscapePiPBgPlayPresenter;
    }

    public final void LIZLLL(long j) {
        C1689470txO videoInfo;
        int i = 3;
        DPlayerState playerState = null;
        if (j <= 0) {
            C09DR c09dr = this.LIZ.i;
            if (c09dr != null) {
                c09dr.seek(0.0f);
            }
            LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter = this.LIZ;
            C09DR c09dr2 = landscapePiPBgPlayPresenter.i;
            if (c09dr2 != null) {
                playerState = c09dr2.getPlayerState();
            }
            if (playerState != DPlayerState.STATE_PLAYING) {
                i = 2;
            }
            InterfaceC1671250tU0 interfaceC1671250tU0 = landscapePiPBgPlayPresenter.h;
            if (interfaceC1671250tU0 != null) {
                interfaceC1671250tU0.LJIIIZ(i, 0L);
                return;
            }
            return;
        }
        LandscapePiPBgPlayPresenter landscapePiPBgPlayPresenter2 = this.LIZ;
        C09DR c09dr3 = landscapePiPBgPlayPresenter2.i;
        if (c09dr3 == null || (videoInfo = c09dr3.getVideoInfo()) == null) {
            return;
        }
        long duration = videoInfo.getDuration();
        if (duration < 0) {
            return;
        }
        c09dr3.seek((j * 100.0f) / duration);
        C09DR c09dr4 = landscapePiPBgPlayPresenter2.i;
        if (c09dr4 != null) {
            playerState = c09dr4.getPlayerState();
        }
        if (playerState != DPlayerState.STATE_PLAYING) {
            i = 2;
        }
        InterfaceC1671250tU0 interfaceC1671250tU02 = landscapePiPBgPlayPresenter2.h;
        if (interfaceC1671250tU02 == null) {
            return;
        }
        interfaceC1671250tU02.LJIIIZ(i, j);
    }
}
