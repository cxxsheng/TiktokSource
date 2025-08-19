package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.util.PlayerCallbackLog;
import com.ss.android.ugc.aweme.video.PlayRequest;
import com.ss.android.ugc.aweme.video.PrepareConfig;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.simplayer.PlayerCreateConfig;
import com.ss.android.ugc.aweme.video.simplayer.PrepareDataParams;
import com.ss.android.ugc.aweme.video.simplayer.SimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.model.SimPlayOption;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttm.player.DummySurface;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ZL, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13ZL extends SimPlayer {
    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final void LJIILJJIL() {
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final void LJIILLIIL() {
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final C20073213Zf LJI() {
        return new C20073213Zf(this.mPlayer, this, this.mKeepState);
    }

    static {
        if (PlayerSettingCenter.getEnableDummySurfaceReuse().booleanValue()) {
            SimRadar.keyScan("SimPlayer", "DummySurface.useCaches", new Object[0]);
            DummySurface.useCaches(true);
        }
        if (!PlayerSettingCenter.isEnableOddOptpt2().booleanValue()) {
            C20091913cg c20091913cg = C20091913cg.LJIJI;
            C813980Vph<C20058513To> c813980Vph = c20091913cg.LIZ;
            final Function1<C20065113Wc, Unit> function1 = PlayerCallbackLog.LIZ;
            c813980Vph.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LIZIZ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LIZJ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LIZLLL.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJFF.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJII.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIIIZZ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIIZ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIJ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIJJI.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIL.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIILIIL.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIILL.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIILLIIL.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091913cg.LJIIZILJ.LIZIZ(new InterfaceC791210Uu4(function1) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            C20091713ce c20091713ce = C20091713ce.LJIJI;
            C813980Vph<C20058513To> c813980Vph2 = c20091713ce.LIZ;
            final Function1<C20065113Wc, Unit> function12 = PlayerCallbackLog.LIZIZ;
            c813980Vph2.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LIZIZ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LIZJ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LIZLLL.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJFF.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJII.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIIIZZ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIIZ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIJ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIJJI.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIL.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIILIIL.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIILL.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIILLIIL.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
            c20091713ce.LJIIZILJ.LIZIZ(new InterfaceC791210Uu4(function12) { // from class: X.13cI
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function12, "function");
                    this.a = function12;
                }

                @Override // X.InterfaceC791210Uu4
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final C13VJ LIZJ(boolean z) {
        return new C13VJ(z);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer, com.ss.android.ugc.aweme.video.simplayer.ISimPlayer
    public void seek(float f) {
        super.seek(f);
        C20081013av.LJI(this.LJIILL.getVideoInfo(), C13RD.LIZ(this.LJI), C20092313ck.LIZ(this.LJIIIIZZ));
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final C20092513cm LJII(InterfaceC20078013aR interfaceC20078013aR) {
        C20081113aw c20081113aw;
        if (interfaceC20078013aR.LIZ() != null && interfaceC20078013aR.LIZ().size() > 0) {
            try {
                c20081113aw = new C20081113aw();
                c20081113aw.LIZ(FastJSONObject.LIZIZ(interfaceC20078013aR.LIZ().get(0)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.tt.vid51", "gvithuifvi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            c20081113aw = null;
        }
        return new C20092513cm(c20081113aw);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final C20092513cm LJIIIIZZ(SimVideo simVideo) {
        C20081113aw c20081113aw;
        if (simVideo.getVideoThumbs() != null && simVideo.getVideoThumbs().size() > 0) {
            try {
                c20081113aw = new C20081113aw();
                c20081113aw.LIZ(FastJSONObject.LIZIZ(simVideo.getVideoThumbs().get(0)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.tt.vid51", "gvithuifvi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            c20081113aw = null;
        }
        return new C20092513cm(c20081113aw);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final PrepareData LIZ(PrepareDataParams prepareDataParams) {
        String uri;
        boolean z;
        boolean z2;
        boolean z3;
        C20090913cW c20090913cW;
        PrepareConfig prepareConfig;
        PrepareConfig prepareConfig2;
        boolean zIsAsyncInit = C20080813at.LIZ().isAsyncInit();
        SimVideo simVideo = prepareDataParams.LIZ;
        SimVideoUrlModel playAddr = simVideo.getPlayAddr();
        if (playAddr != null) {
            if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createNormalPrepareData bit_rate_audio ");
                sb.append(playAddr.getAudioBitrate());
                sb.append(" meta ");
                sb.append(playAddr.getMeta());
                sb.append(" aid ");
                sb.append(playAddr.getSourceId());
                PlayerLog.LIZIZ("SimPlayerHelper", StringBuilderCache.release(sb));
            }
            playAddr.startTimestamp = prepareDataParams.LIZLLL;
        }
        String sourceId = simVideo.getSourceId();
        VideoModel videoModelLIZIZ = DashPlayHelper.LIZIZ(prepareDataParams.LIZ.getDashVideoInfo());
        if (videoModelLIZIZ != null && videoModelLIZIZ.getVideoRef() != null) {
            if (prepareDataParams.LIZ.getPlayAddr() != null) {
                uri = prepareDataParams.LIZ.getPlayAddr().getUri();
            } else {
                uri = videoModelLIZIZ.getVideoRef().mVideoId;
            }
            String str = videoModelLIZIZ.getVideoRef().mVideoId;
            boolean zLIZIZ = C20080813at.LIZIZ(videoModelLIZIZ);
            if (prepareDataParams.LIZ.getPlayAddr() != null) {
                prepareDataParams.LIZ.getPlayAddr().setDashVideoId(str);
                prepareDataParams.LIZ.getPlayAddr().setDashVideoModelStr(prepareDataParams.LIZ.getVideoModelStrDirectly());
                prepareDataParams.LIZ.getPlayAddr().setDashVideoInfo(prepareDataParams.LIZ.getDashVideoInfo());
            }
            SessionManager.LJJIIZ.LJJIFFI(sourceId, str);
            PrepareData prepareData = new PrepareData(null, null, C20059413Tx.LIZ, sourceId, prepareDataParams.LIZIZ, prepareDataParams.LJII, false, zLIZIZ ? 1 : 0, Config.getInstance().getRenderType(), null, uri, !prepareDataParams.LIZJ, zIsAsyncInit, C20080813at.LIZ().get265DecodeType());
            prepareData.LJIJJLI = C20080813at.LIZ().frameWait();
            prepareData.LJIILLIIL = C13ZK.LJFF();
            prepareData.LJJIJIIJIL = prepareDataParams.LJI;
            DashPlayInfo dashPlayInfo = new DashPlayInfo();
            boolean openSrForAllScene = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
            PlayRequest playRequest = prepareDataParams.LJIIIIZZ;
            if (playRequest != null) {
                z = playRequest.LJIL;
                openSrForAllScene = playRequest.LJIILJJIL;
                ManualResolution manualResolution = playRequest.LJFF;
                if (PlayerSettingCenter.isJingXuanEnableManualSelect() && manualResolution != null && manualResolution != ManualResolution.Manual_Auto) {
                    openSrForAllScene &= prepareDataParams.LJIIIZ;
                }
                SimPlayOption simPlayOption = prepareDataParams.LJIIIIZZ.LJJLIIIJLJLI;
                if (simPlayOption != null && playAddr != null) {
                    playAddr.setScCategory(simPlayOption.LJIIIZ ? 1 : 0);
                }
            } else {
                z = false;
            }
            C13R3 c13r3 = new C13R3(videoModelLIZIZ);
            dashPlayInfo.LIZIZ = c13r3;
            PlayRequest playRequest2 = prepareDataParams.LJIIIIZZ;
            if (playRequest2 != null) {
                ManualResolution manualResolution2 = playRequest2.LJFF;
                if (manualResolution2 == null) {
                    manualResolution2 = ManualResolution.Manual_Auto;
                }
                dashPlayInfo.LJJII = manualResolution2;
            }
            dashPlayInfo.LIZ = C13ZK.LJIIJJI(playAddr, c13r3, z, openSrForAllScene, prepareDataParams.LJI, dashPlayInfo.LJJII);
            dashPlayInfo.LJIILJJIL = C20080813at.LIZ().isDashABREnabled();
            dashPlayInfo.LJIJJLI = C20080813at.LIZ().ABR4GMaxResolutionIndex();
            dashPlayInfo.LJIJJ = C20080813at.LIZ().ABRFixedLevel();
            dashPlayInfo.LJIJI = C20080813at.LIZ().PlayerAbABRStartUpModelExp();
            dashPlayInfo.LJIJ = C20080813at.LIZ().PlayerAbABRSwitchCsModelExp();
            dashPlayInfo.LJIIZILJ = C20080813at.LIZ().PlayerAbABRSwitchSensitivityExp();
            dashPlayInfo.LJIILLIIL = C20080813at.LIZ().PlayerAbABRTimerIntervalMillExp();
            dashPlayInfo.LJIL = C20080813at.LIZ().PlayerAbABRBandwidthParamExp();
            dashPlayInfo.LJJ = C20080813at.LIZ().PlayerAbABRStallPenaltyParamExp();
            dashPlayInfo.LJJI = C20080813at.LIZ().PlayerAbABRSwitchPenaltyParamExp();
            if (prepareDataParams.LIZ.enableIntertrustDrm()) {
                dashPlayInfo.LJIIL = C20080813at.LIZ().enableIntertrust();
                dashPlayInfo.LJIILIIL = C20080813at.LIZ().enableIntertrustDemotion();
            }
            prepareData.LJJJJLL = dashPlayInfo;
            if (C20080813at.LIZ().PlayeAbFixPrepareSeqTmpEnableExp() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            prepareData.LJJJJJ = z2;
            if (C20080813at.LIZ().PlayeAbDashHijackRetryEnableExp() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            prepareData.LJJIJL = z3;
            prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
            prepareData.LJJIIZI = prepareDataParams.LIZLLL;
            if (!TextUtils.isEmpty(prepareDataParams.LJ)) {
                prepareData.LJJJLIIL = prepareDataParams.LJ;
            }
            if (TextUtils.isEmpty(prepareData.LJJJLIIL) && (prepareConfig2 = prepareDataParams.LJII) != null && !TextUtils.isEmpty(prepareConfig2.getTag())) {
                prepareData.LJJJLIIL = prepareDataParams.LJII.getTag();
            }
            if (C13ZK.LIZ) {
                C13ZK.LIZ = false;
                if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                    prepareData.LJJJLIIL = "nor";
                }
            }
            if (!TextUtils.isEmpty(prepareDataParams.LJFF)) {
                prepareData.LJJJLL = prepareDataParams.LJFF;
            }
            if (TextUtils.isEmpty(prepareData.LJJJLL) && (prepareConfig = prepareDataParams.LJII) != null && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
                prepareData.LJJJLL = prepareDataParams.LJII.getSubTag();
            }
            PlayRequest playRequest3 = prepareDataParams.LJIIIIZZ;
            if (playRequest3 != null && (c20090913cW = playRequest3.LJJIII) != null) {
                prepareData.LJJLIIIJILLIZJL = true;
                prepareData.LJJLIIIJJI = c20090913cW.LIZ;
                prepareData.LJJLIIIJJIZ = c20090913cW.LIZIZ;
            }
            prepareData.LJJLIIIJL = prepareDataParams.LIZ.getDuration();
            prepareData.LJJLIIIJLJLI = prepareDataParams.LIZ.isSilentPlay();
            SimVideo simVideo2 = prepareDataParams.LIZ;
            if (simVideo2 != null) {
                prepareData.LJJJJIZL = simVideo2.cdnUrlExpired;
                prepareData.LJJLIIJ = C13ZK.LJII(simVideo2);
            }
            prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(C20080813at.LIZ().getVolLoudUnity());
            prepareData.LLII = C20080813at.LIZ().isDirectUrlCheckInfoEnable();
            prepareData.LJLIIL = C20080813at.LIZ().enableBufferTimeControl();
            prepareData.LJLIL = C20080813at.LIZ().cacheDuration(prepareDataParams.LIZ.getDuration());
            prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
            prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
            prepareData.LJJIZ = prepareDataParams.LIZ.isColdBoot();
            prepareData.LJLJLJ = C20080813at.LIZ().resumeFileIoBlockDurationThreshold();
            prepareData.LJLJLLL = C20080813at.LIZ().memCacheVideoDurationThreshold();
            return prepareData;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final PrepareData LIZIZ(C20079913ak c20079913ak) {
        String uri;
        boolean z;
        boolean z2;
        C20090913cW c20090913cW;
        PrepareConfig prepareConfig;
        PrepareConfig prepareConfig2;
        boolean zIsAsyncInit = C20080813at.LIZ().isAsyncInit();
        C13ZS c13zs = c20079913ak.LIZ;
        if (c13zs != null) {
            SimVideoUrlModel simVideoUrlModelLIZJ = c13zs.LIZJ();
            if (simVideoUrlModelLIZJ != null) {
                if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("createNormalPrepareData bit_rate_audio ");
                    sb.append(simVideoUrlModelLIZJ.getAudioBitrate());
                    sb.append(" meta ");
                    sb.append(simVideoUrlModelLIZJ.getMeta());
                    sb.append(" aid ");
                    sb.append(simVideoUrlModelLIZJ.getSourceId());
                    PlayerLog.LIZIZ("SimPlayerHelper", StringBuilderCache.release(sb));
                }
                simVideoUrlModelLIZJ.startTimestamp = c20079913ak.LJ;
                SimPlayOption simPlayOption = c13zs.LIZIZ.LJJI;
                if (simPlayOption != null) {
                    simVideoUrlModelLIZJ.setScCategory(simPlayOption.LJIIIZ ? 1 : 0);
                }
            }
            String sourceId = c13zs.LIZ.getSourceId();
            VideoModel videoModelLIZIZ = DashPlayHelper.LIZIZ(c13zs.LIZJ);
            if (videoModelLIZIZ != null && videoModelLIZIZ.getVideoRef() != null) {
                if (simVideoUrlModelLIZJ != null) {
                    uri = simVideoUrlModelLIZJ.getUri();
                } else {
                    uri = videoModelLIZIZ.getVideoRef().mVideoId;
                }
                String str = videoModelLIZIZ.getVideoRef().mVideoId;
                boolean zLIZIZ = C20080813at.LIZIZ(videoModelLIZIZ);
                if (simVideoUrlModelLIZJ != null) {
                    simVideoUrlModelLIZJ.setDashVideoId(str);
                    simVideoUrlModelLIZJ.setDashVideoModelStr(c20079913ak.LIZIZ.LIZIZ());
                    simVideoUrlModelLIZJ.setDashVideoInfo(c20079913ak.LIZ.LIZJ);
                }
                SessionManager.LJJIIZ.LJJIFFI(sourceId, str);
                boolean openSrForAllScene = PlayerSettingCenter.INSTANCE.getOpenSrForAllScene();
                C13ZS c13zs2 = c20079913ak.LIZ;
                C13ZV c13zv = c13zs2.LIZIZ;
                if (c13zv != null) {
                    openSrForAllScene = c13zv.LJIILL;
                    ManualResolution manualResolution = c13zs2.LJFF;
                    if (PlayerSettingCenter.isJingXuanEnableManualSelect() && manualResolution != null && manualResolution != ManualResolution.Manual_Auto) {
                        openSrForAllScene &= c20079913ak.LJIIIZ;
                    }
                }
                PrepareData prepareData = new PrepareData(null, null, C20059413Tx.LIZ, sourceId, c20079913ak.LIZJ, c20079913ak.LJIIIIZZ, false, zLIZIZ ? 1 : 0, Config.getInstance().getRenderType(), null, uri, !c20079913ak.LIZLLL, zIsAsyncInit, C20080813at.LIZ().get265DecodeType());
                prepareData.LJIJJLI = C20080813at.LIZ().frameWait();
                prepareData.LJIILLIIL = C13ZK.LJFF();
                prepareData.LJJIJIIJIL = c20079913ak.LJII;
                DashPlayInfo dashPlayInfo = new DashPlayInfo();
                C13R3 c13r3 = new C13R3(videoModelLIZIZ);
                dashPlayInfo.LIZIZ = c13r3;
                ManualResolution manualResolution2 = c20079913ak.LIZ.LJFF;
                if (manualResolution2 == null) {
                    manualResolution2 = ManualResolution.Manual_Auto;
                }
                dashPlayInfo.LJJII = manualResolution2;
                dashPlayInfo.LIZ = C13ZK.LJIIJJI(simVideoUrlModelLIZJ, c13r3, false, openSrForAllScene, c20079913ak.LJII, manualResolution2);
                dashPlayInfo.LJIILJJIL = C20080813at.LIZ().isDashABREnabled();
                dashPlayInfo.LJIJJLI = C20080813at.LIZ().ABR4GMaxResolutionIndex();
                dashPlayInfo.LJIJJ = C20080813at.LIZ().ABRFixedLevel();
                dashPlayInfo.LJIJI = C20080813at.LIZ().PlayerAbABRStartUpModelExp();
                dashPlayInfo.LJIJ = C20080813at.LIZ().PlayerAbABRSwitchCsModelExp();
                dashPlayInfo.LJIIZILJ = C20080813at.LIZ().PlayerAbABRSwitchSensitivityExp();
                dashPlayInfo.LJIILLIIL = C20080813at.LIZ().PlayerAbABRTimerIntervalMillExp();
                dashPlayInfo.LJIL = C20080813at.LIZ().PlayerAbABRBandwidthParamExp();
                dashPlayInfo.LJJ = C20080813at.LIZ().PlayerAbABRStallPenaltyParamExp();
                dashPlayInfo.LJJI = C20080813at.LIZ().PlayerAbABRSwitchPenaltyParamExp();
                if (c20079913ak.LIZIZ.LJFF()) {
                    dashPlayInfo.LJIIL = C20080813at.LIZ().enableIntertrust();
                    dashPlayInfo.LJIILIIL = C20080813at.LIZ().enableIntertrustDemotion();
                }
                prepareData.LJJJJLL = dashPlayInfo;
                if (C20080813at.LIZ().PlayeAbFixPrepareSeqTmpEnableExp() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                prepareData.LJJJJJ = z;
                if (C20080813at.LIZ().PlayeAbDashHijackRetryEnableExp() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                prepareData.LJJIJL = z2;
                prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
                prepareData.LJJIIZI = c20079913ak.LJ;
                if (!TextUtils.isEmpty(c20079913ak.LJFF)) {
                    prepareData.LJJJLIIL = c20079913ak.LJFF;
                }
                if (TextUtils.isEmpty(prepareData.LJJJLIIL) && (prepareConfig2 = c20079913ak.LJIIIIZZ) != null && !TextUtils.isEmpty(prepareConfig2.getTag())) {
                    prepareData.LJJJLIIL = c20079913ak.LJIIIIZZ.getTag();
                }
                if (C13ZK.LIZ) {
                    C13ZK.LIZ = false;
                    if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                        prepareData.LJJJLIIL = "nor";
                    }
                }
                if (!TextUtils.isEmpty(c20079913ak.LJI)) {
                    prepareData.LJJJLL = c20079913ak.LJI;
                }
                if (TextUtils.isEmpty(prepareData.LJJJLL) && (prepareConfig = c20079913ak.LJIIIIZZ) != null && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
                    prepareData.LJJJLL = c20079913ak.LJIIIIZZ.getSubTag();
                }
                C13ZV c13zv2 = c20079913ak.LIZ.LIZIZ;
                if (c13zv2 != null && (c20090913cW = c13zv2.LJJIIJ) != null) {
                    prepareData.LJJLIIIJILLIZJL = true;
                    prepareData.LJJLIIIJJI = c20090913cW.LIZ;
                    prepareData.LJJLIIIJJIZ = c20090913cW.LIZIZ;
                }
                if (simVideoUrlModelLIZJ != null) {
                    prepareData.LJJJJIZL = simVideoUrlModelLIZJ.getCdnUrlExpired();
                }
                prepareData.LJJLIIIJL = c20079913ak.LIZIZ.getDuration();
                InterfaceC20078013aR interfaceC20078013aR = c20079913ak.LIZIZ;
                if (interfaceC20078013aR != null) {
                    prepareData.LJJLIIJ = C13ZK.LJI(interfaceC20078013aR);
                }
                prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(C20080813at.LIZ().getVolLoudUnity());
                prepareData.LLII = C20080813at.LIZ().isDirectUrlCheckInfoEnable();
                prepareData.LJLIIL = C20080813at.LIZ().enableBufferTimeControl();
                prepareData.LJLIL = C20080813at.LIZ().cacheDuration(c20079913ak.LIZIZ.getDuration());
                prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
                prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
                prepareData.LJJIZ = c20079913ak.LIZ.LIZIZ.LJJII;
                prepareData.LJLJLJ = C20080813at.LIZ().resumeFileIoBlockDurationThreshold();
                prepareData.LJLJLLL = C20080813at.LIZ().memCacheVideoDurationThreshold();
                return prepareData;
            }
            return null;
        }
        return null;
    }

    public C13ZL(ISimplifyPlayer iSimplifyPlayer, boolean z, PlayerCreateConfig playerCreateConfig) {
        super(iSimplifyPlayer, z, playerCreateConfig);
    }

    @Override // com.ss.android.ugc.aweme.video.simplayer.SimPlayer
    public final boolean LJJI(C13ZO c13zo, boolean z, boolean z2, boolean z3) {
        String uri;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zIsAsyncInit = C20080813at.LIZ().isAsyncInit();
        SimVideo simVideo = c13zo.LIZLLL;
        if (simVideo == null) {
            return false;
        }
        SimVideoUrlModel playAddr = simVideo.getPlayAddr();
        if (playAddr != null) {
            if (!PlayerSettingCenter.getOpenStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createNormalPrepareData bit_rate_audio ");
                sb.append(playAddr.getAudioBitrate());
                sb.append(" meta ");
                sb.append(playAddr.getMeta());
                sb.append(" aid ");
                sb.append(playAddr.getSourceId());
                PlayerLog.LIZIZ("SimPlayerHelper", StringBuilderCache.release(sb));
            }
            playAddr.startTimestamp = c13zo.LIZJ.LJJIIZI;
            if (c13zo.LJJIJLIJ() != null) {
                playAddr.setScCategory(c13zo.LJJIJLIJ().LJIIIZ ? 1 : 0);
            }
        }
        String sourceId = simVideo.getSourceId();
        VideoModel videoModelLIZIZ = DashPlayHelper.LIZIZ(simVideo.getDashVideoInfo());
        if (videoModelLIZIZ == null || videoModelLIZIZ.getVideoRef() == null) {
            return false;
        }
        if (simVideo.getPlayAddr() != null) {
            uri = simVideo.getPlayAddr().getUri();
        } else {
            uri = videoModelLIZIZ.getVideoRef().mVideoId;
        }
        String str = videoModelLIZIZ.getVideoRef().mVideoId;
        boolean zLIZIZ = C20080813at.LIZIZ(videoModelLIZIZ);
        if (simVideo.getPlayAddr() != null) {
            simVideo.getPlayAddr().setDashVideoId(str);
            simVideo.getPlayAddr().setDashVideoModelStr(simVideo.getVideoModelStrDirectly());
            simVideo.getPlayAddr().setDashVideoInfo(simVideo.getDashVideoInfo());
        }
        SessionManager.LJJIIZ.LJJIFFI(sourceId, str);
        PrepareData prepareData = c13zo.LIZJ;
        prepareData.LIZLLL = null;
        prepareData.LJ = null;
        prepareData.LJFF = C20059413Tx.LIZ;
        prepareData.LJI = sourceId;
        prepareData.LJIIIIZZ = c13zo.LJIIJ;
        prepareData.LJIIIZ = false;
        prepareData.LJIIJ = zLIZIZ ? 1 : 0;
        prepareData.LJIILJJIL = Config.getInstance().getRenderType();
        prepareData.LJIL = null;
        prepareData.LJJ = uri;
        prepareData.LJJIII = true;
        prepareData.LJJIIJ = !z;
        prepareData.LJJIIZ = zIsAsyncInit;
        prepareData.LJIILL = C20080813at.LIZ().get265DecodeType();
        prepareData.LJIJJLI = C20080813at.LIZ().frameWait();
        prepareData.LJIILLIIL = C13ZK.LJFF();
        prepareData.LJJIJIIJIL = z2;
        DashPlayInfo dashPlayInfo = new DashPlayInfo();
        boolean z7 = c13zo.LJIIL;
        boolean z8 = c13zo.LJII;
        ManualResolution manualResolution = c13zo.LJI;
        if (PlayerSettingCenter.isJingXuanEnableManualSelect() && manualResolution != null && manualResolution != ManualResolution.Manual_Auto) {
            z4 = z3 & z8;
        } else {
            z4 = z8;
        }
        C13R3 c13r3 = new C13R3(videoModelLIZIZ);
        dashPlayInfo.LIZIZ = c13r3;
        ManualResolution manualResolution2 = c13zo.LJI;
        if (manualResolution2 == null) {
            manualResolution2 = ManualResolution.Manual_Auto;
        }
        dashPlayInfo.LJJII = manualResolution2;
        dashPlayInfo.LIZ = C13ZK.LJIIJJI(playAddr, c13r3, z7, z4, z2, manualResolution2);
        dashPlayInfo.LJIILJJIL = C20080813at.LIZ().isDashABREnabled();
        dashPlayInfo.LJIJJLI = C20080813at.LIZ().ABR4GMaxResolutionIndex();
        dashPlayInfo.LJIJJ = C20080813at.LIZ().ABRFixedLevel();
        dashPlayInfo.LJIJI = C20080813at.LIZ().PlayerAbABRStartUpModelExp();
        dashPlayInfo.LJIJ = C20080813at.LIZ().PlayerAbABRSwitchCsModelExp();
        dashPlayInfo.LJIIZILJ = C20080813at.LIZ().PlayerAbABRSwitchSensitivityExp();
        dashPlayInfo.LJIILLIIL = C20080813at.LIZ().PlayerAbABRTimerIntervalMillExp();
        dashPlayInfo.LJIL = C20080813at.LIZ().PlayerAbABRBandwidthParamExp();
        dashPlayInfo.LJJ = C20080813at.LIZ().PlayerAbABRStallPenaltyParamExp();
        dashPlayInfo.LJJI = C20080813at.LIZ().PlayerAbABRSwitchPenaltyParamExp();
        if (simVideo.enableIntertrustDrm()) {
            dashPlayInfo.LJIIL = C20080813at.LIZ().enableIntertrust();
            dashPlayInfo.LJIILIIL = C20080813at.LIZ().enableIntertrustDemotion();
        }
        prepareData.LJJJJLL = dashPlayInfo;
        if (C20080813at.LIZ().PlayeAbFixPrepareSeqTmpEnableExp() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        prepareData.LJJJJJ = z5;
        if (C20080813at.LIZ().PlayeAbDashHijackRetryEnableExp() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        prepareData.LJJIJL = z6;
        prepareData.LJJJZ = SimPlayerConfigCenter.instance().playerConfig().getAverageSpeedInKBps();
        PrepareConfig prepareConfig = c13zo.LJIIJ;
        if (TextUtils.isEmpty(prepareData.LJJJLIIL) && prepareConfig != null && !TextUtils.isEmpty(prepareConfig.getTag())) {
            prepareData.LJJJLIIL = prepareConfig.getSubTag();
        }
        if (C13ZK.LIZ) {
            C13ZK.LIZ = false;
            if (TextUtils.isEmpty(prepareData.LJJJLIIL)) {
                prepareData.LJJJLIIL = "nor";
            }
        }
        if (TextUtils.isEmpty(prepareData.LJJJLL) && prepareConfig != null && !TextUtils.isEmpty(prepareConfig.getSubTag())) {
            prepareData.LJJJLL = prepareConfig.getSubTag();
        }
        prepareData.LJJLIIIJL = simVideo.getDuration();
        prepareData.LJJLIIIJLJLI = simVideo.isSilentPlay();
        prepareData.LJJJJIZL = simVideo.cdnUrlExpired;
        prepareData.LJJLIIJ = C13ZK.LJII(simVideo);
        prepareData.LJJLIIIJLLLLLLLZ = Float.valueOf(C20080813at.LIZ().getVolLoudUnity());
        prepareData.LLII = C20080813at.LIZ().isDirectUrlCheckInfoEnable();
        prepareData.LJLIIL = C20080813at.LIZ().enableBufferTimeControl();
        prepareData.LJLIL = C20080813at.LIZ().cacheDuration(simVideo.getDuration());
        prepareData.LJLJJLL = SimPlayerConfigCenter.instance().playerConfig().enableFileIoOpt(prepareData.LJI);
        prepareData.LJLJL = SimPlayerConfigCenter.instance().playerConfig().disableSleepResume(prepareData.LJI);
        prepareData.LJJIZ = simVideo.isColdBoot();
        prepareData.LJLJLJ = C20080813at.LIZ().resumeFileIoBlockDurationThreshold();
        prepareData.LJLJLLL = C20080813at.LIZ().memCacheVideoDurationThreshold();
        return true;
    }
}
