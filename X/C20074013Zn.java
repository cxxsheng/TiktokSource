package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.service.AdFeedVideoShrinkImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.experiment.PrerenderWithoutSurfaceOptExperiment;
import com.ss.android.ugc.aweme.video.model.PlayActionType;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootDisablePlayerRecreateExp;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPreCreateDecoderExperiment;
import com.ss.android.ugc.aweme.video.simplayer.legacy.ColdBootPreCreateForbidListenerExp;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20074013Zn {
    public int LIZ = 1;
    public final IPlayerManager LIZIZ;
    public final ISimplifyPlayer LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(boolean z) {
        C20110613fh c20110613fh;
        if (z && C1256520ih5.LJ) {
            return;
        }
        if (C20099913dy.LJ == 0) {
            C20099913dy.LJ = 1;
        }
        if (((Boolean) ColdBootPreCreateForbidListenerExp.LIZ.getValue()).booleanValue()) {
            c20110613fh = 0;
        } else {
            c20110613fh = new IPrePrepareEventTimeListener() { // from class: X.13fh
                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LIZJ() {
                    IPrePrepareEventTimeListener.CC.$default$onPreRenderStart(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LIZLLL() {
                    IPrePrepareEventTimeListener.CC.$default$onPreRenderEnd(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LJ() {
                    IPrePrepareEventTimeListener.CC.$default$onPlayStart(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LJFF() {
                    IPrePrepareEventTimeListener.CC.$default$onPlaySetSurface(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LJII() {
                    IPrePrepareEventTimeListener.CC.$default$onPlayRenderStart(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LJIIIIZZ(int i) {
                    IPrePrepareEventTimeListener.CC.$default$onPreCreateEnd(this, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final /* synthetic */ void LJIIIZ(int i) {
                    IPrePrepareEventTimeListener.CC.$default$onPreCreateStart(this, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final void LIZ(long j) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_on_render_start_time", jSONObject, "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "onRenderStartTime", "(J)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.cal2.ipr", "orenstti", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final void LIZIZ(long j) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_on_prepared_time", jSONObject, "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "onPreparedTime", "(J)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.cal2.ipr", "opre8ti", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final void LJI(long j) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_set_surface_end_time", jSONObject, "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "onSetSurfaceEndTime", "(J)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.cal2.ipr", "osesurendti", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final void LJIIJ(long j) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_start_end_time", jSONObject, "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "onStartEndTime", "(J)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.cal2.ipr", "ostendti", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.IPrePrepareEventTimeListener
                public final void LJIIJJI(long j) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("duration", j);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pre_pause_end_time", jSONObject, "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "com.ss.android.ugc.aweme.video.simplayer.callbacks.IPrePrepareEventTimeListenerImpl", "onPauseEndTime", "(J)V", "0");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.cal2.ipr", "opauendti", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            };
        }
        this.LIZJ.LJJJJIZL(c20110613fh);
    }

    public C20074013Zn(IPlayerManager iPlayerManager, ISimplifyPlayer iSimplifyPlayer) {
        this.LIZIZ = iPlayerManager;
        this.LIZJ = iSimplifyPlayer;
    }

    public final void LIZIZ(Aweme aweme, boolean z) {
        Video video;
        int iLJII;
        if (z && C1256520ih5.LJ) {
            return;
        }
        C1256520ih5.LJ = true;
        if (aweme == null || aweme.isLive() || aweme.isMultiImage() || (video = aweme.getVideo()) == null || video.getProperPlayAddr() == null) {
            return;
        }
        C1256520ih5.LIZIZ = aweme.getAid();
        video.setRationAndSourceId(aweme.getAid());
        if (((Boolean) ColdBootPreCreateDecoderExperiment.LIZ.getValue()).booleanValue()) {
            video.setBitRate(null);
            video.setPlayAddrH265(null);
        }
        SimVideo simVideoLJIIIZ = C20055213Sh.LJIIIZ(video);
        simVideoLJIIIZ.setColdBoot(true);
        if (!aweme.isCopyRightLongVideo() && !aweme.isSeriesAweme()) {
            iLJII = 0;
        } else {
            iLJII = ILongVideoPlusService.CC.get().LJII(aweme);
        }
        if (C20099913dy.LJ == 0) {
            C20099913dy.LJ = 1;
        }
        boolean zLJJII = SplashAdServices.getSplashAdService().LJJII(aweme);
        IPlayerManager iPlayerManager = this.LIZIZ;
        C20073313Zg c20073313Zg = new C20073313Zg();
        c20073313Zg.LIZ.LIZJ = simVideoLJIIIZ;
        c20073313Zg.LIZJ(aweme.getAid());
        c20073313Zg.LIZ.setNeedCookie(video.isNeedSetCookie());
        c20073313Zg.LIZ.LJJIJIIJIL = PrerenderWithoutSurfaceOptExperiment.LIZ();
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "cold_boot_prerender_soft_decode_experiment", 31744, false);
        PlayRequest playRequest = c20073313Zg.LIZ;
        playRequest.LJIIIIZZ = booleanValue;
        playRequest.LJJIJL = true;
        boolean zBooleanValue = ((Boolean) ColdBootDisablePlayerRecreateExp.LIZ.getValue()).booleanValue();
        PlayRequest playRequest2 = c20073313Zg.LIZ;
        playRequest2.LJJIL = zBooleanValue;
        playRequest2.LJJJIL = true ^ C167400dp.LIZ;
        c20073313Zg.LIZ.LJJIZ = PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_DISABLE_TEXTURE_RENDER();
        boolean zLIZIZ = AdFeedVideoShrinkImpl.LIZJ().LIZIZ(aweme);
        Bundle bundle = new Bundle();
        bundle.putInt("use_effect", zLIZIZ ? 1 : 0);
        c20073313Zg.LIZ.LJJLI = bundle;
        c20073313Zg.LJ("pre_create");
        c20073313Zg.LIZIZ(PlayActionType.COLD_START.name());
        c20073313Zg.LIZ.setInitialStartTimeMs(iLJII);
        c20073313Zg.LIZLLL(C20065313We.LIZ(null, aweme, "PreCreate"));
        c20073313Zg.LIZ.LJJJ = zLJJII;
        iPlayerManager.LJLLILLLL(c20073313Zg.LIZ());
    }
}
