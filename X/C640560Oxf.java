package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamClientMixVideoFormat;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamVideoConfig;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640560Oxf extends C640920OyF {
    public static PthreadHandlerThreadV2 LJJIJIIJI;
    public static TransmitHandler LJJIJIIJIL;
    public final RTCEngine LIZLLL;
    public final C641100OyX LJ;
    public final C639920Owd LJFF;
    public final C641020OyP LJI;
    public final LiveCore LJII;
    public IInputVideoStream LJIIIIZZ;
    public IInputVideoStream LJIIIZ;
    public VideoMixer.VideoMixerDescription LJIIJ;
    public IInputAudioStream LJIIJJI;
    public IInputAudioStream LJIIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public final C641090OyW LJIJI;
    public final C641780Ozd LJIJJ;
    public final C640670Oxq LJIJJLI;
    public long LJJ;
    public long LJJI;
    public boolean LJJIFFI;
    public AudioDeviceModule.AudioRenderSink LJJII;
    public long LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public ClientMixedStreamConfig LJJIJ;
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public int LJIIZILJ = 44100;
    public int LJIJ = 2;
    public final String LJIL = "";
    public boolean LJJIIZ = true;
    public boolean LJJIIZI = true;

    @Override // X.C640920OyF
    public final void LJ() {
        this.LIZ = false;
        AVLog.iow("RtcClientStreamMixer", "call stopMixStream");
        this.LIZLLL.stopClientMixedStream(this.LJIL);
        if (this.LJJIFFI) {
            this.LJJIFFI = false;
            LJIIIIZZ();
        }
        TransmitHandler transmitHandler = LJJIJIIJIL;
        if (transmitHandler != null && transmitHandler.getLooper() != null) {
            LJJIJIIJIL.post(new Runnable() { // from class: X.0Ox5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IRenderFilter renderFilter;
                    C626800ObT c626800ObT;
                    C640560Oxf c640560Oxf = this.a;
                    c640560Oxf.LJIILL = false;
                    IInputAudioStream iInputAudioStream = c640560Oxf.LJIIL;
                    if (iInputAudioStream != null) {
                        iInputAudioStream.start();
                        C640560Oxf c640560Oxf2 = this.a;
                        c640560Oxf2.LJII.setOriginAudioTrack(c640560Oxf2.LJIILJJIL);
                    }
                    IInputVideoStream iInputVideoStream = this.a.LJIIIZ;
                    if (iInputVideoStream != null) {
                        iInputVideoStream.start();
                        if (this.a.LJJIIZ) {
                            AVLog.iow("RtcClientStreamMixer", "Set LiveCore enable video Mixer ");
                            this.a.LJII.enableMixer(false, true);
                        }
                        C640560Oxf c640560Oxf3 = this.a;
                        c640560Oxf3.LJII.setOriginVideoTrack(c640560Oxf3.LJIILIIL);
                    }
                    IInputAudioStream iInputAudioStream2 = this.a.LJIIJJI;
                    if (iInputAudioStream2 != null) {
                        iInputAudioStream2.release();
                    }
                    IInputVideoStream iInputVideoStream2 = this.a.LJIIIIZZ;
                    if (iInputVideoStream2 != null) {
                        iInputVideoStream2.release();
                        this.a.LJIIIIZZ = null;
                    }
                    C640560Oxf c640560Oxf4 = this.a;
                    IInputVideoStream iInputVideoStream3 = c640560Oxf4.LJIIIZ;
                    if (iInputVideoStream3 != null) {
                        iInputVideoStream3.setMixerDescription(c640560Oxf4.LJIIJ);
                    }
                    C626810ObU c626810ObU = this.a.LIZJ;
                    if (c626810ObU != null && (renderFilter = c626810ObU.LIZ.getRenderFilter()) != null && (c626800ObT = c626810ObU.LIZIZ) != null) {
                        renderFilter.removeFrameCallBack(c626800ObT);
                    }
                }
            });
        }
        LJJIJIIJIL = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = LJJIJIIJI;
        LJJIJIIJI = null;
        if (pthreadHandlerThreadV2 != null) {
            try {
                pthreadHandlerThreadV2.quitSafely();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.liv6.mix5.RtcClientStreamMixer", "stopMixStream", "java/lang/Throwable", ProfileManager.VERSION);
                pthreadHandlerThreadV2.quit();
            }
        }
    }

    public final void LJIIIIZZ() {
        AVLog.iow("RtcClientStreamMixer", "call stopChorus");
        LiveCore liveCoreLIZ = this.LJFF.LIZ();
        if (liveCoreLIZ != null) {
            liveCoreLIZ.onInteractEvent(8, 0, new Object[0]);
            IAudioFilterManager audioFilterMgr = liveCoreLIZ.getAudioFilterMgr();
            if (audioFilterMgr != null) {
                audioFilterMgr.setChorusMode(false);
            }
        }
        if (this.LJIILLIIL) {
            this.LJIILLIIL = false;
            AVLog.ioi("RtcClientStreamMixer", "reset Chorus Audio Change");
            LiveCore liveCoreLIZ2 = this.LJFF.LIZ();
            if (liveCoreLIZ2 != null) {
                liveCoreLIZ2.getADM().enableRemoteAudio(true);
                liveCoreLIZ2.getADM().enableLocalRecord(true);
                IFilterManager videoFilterMgr = liveCoreLIZ2.getVideoFilterMgr();
                if (videoFilterMgr != null) {
                    videoFilterMgr.setRenderSinkOnlyMixWithRTC(false);
                }
                IAudioFilterManager audioFilterMgr2 = liveCoreLIZ2.getAudioFilterMgr();
                if (audioFilterMgr2 != null) {
                    audioFilterMgr2.setOnlyMixWithRTC(false);
                }
            }
            AudioDeviceModule.AudioRenderSink audioRenderSink = this.LJJII;
            if (audioRenderSink != null) {
                audioRenderSink.release();
                this.LJJII = null;
            }
        }
    }

    public final void LJII() throws JSONException {
        if (this.LJJIFFI) {
            AVLog.iow("RtcClientStreamMixer", "chorus has call start");
            return;
        }
        AVLog.iow("RtcClientStreamMixer", "call startChorus");
        if (!this.LJIILLIIL) {
            C641020OyP c641020OyP = this.LJI;
            if (c641020OyP.LJJJIL != Config.ChorusCharacter.NO_USE && !c641020OyP.LJJJJ) {
                this.LJIILLIIL = true;
                LiveCore liveCoreLIZ = this.LJFF.LIZ();
                if (liveCoreLIZ != null) {
                    liveCoreLIZ.onInteractEvent(8, 1, new Object[0]);
                    IAudioFilterManager audioFilterMgr = liveCoreLIZ.getAudioFilterMgr();
                    if (audioFilterMgr != null) {
                        audioFilterMgr.setChorusMode(true);
                    }
                    AudioDeviceModule adm = liveCoreLIZ.getADM();
                    if (adm != null) {
                        adm.enableLocalRecord(false);
                        adm.enableRemoteAudio(false);
                        if (this.LJJII == null) {
                            AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSink = adm.createRenderSink();
                            this.LJJII = audioRenderSinkCreateRenderSink;
                            audioRenderSinkCreateRenderSink.setQuirks(2L);
                            this.LJJII.enableMix2Output(false);
                            JSONObject jSONObject = new JSONObject();
                            try {
                                C640570Oxg c640570Oxg = this.LJIJJLI.LIZIZ.LJIIIIZZ;
                                if (c640570Oxg.enableSingleChorusFixedAVSync) {
                                    jSONObject.put("frame_buffer_max_allow_size", c640570Oxg.singleChorusRenderSinkMaxSize);
                                    jSONObject.put("aux_max_allow_delay", this.LJIJJLI.LIZIZ.LJIIIIZZ.singleChorusAuxMaxDelay);
                                    this.LJJII.setExhaustMode(true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                    AVLog.ioi("RtcClientStreamMixer", "chorusSink setExhaustMode true, config:" + jSONObject);
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.RtcClientStreamMixer", "startChorus", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                AVLog.ioi("RtcClientStreamMixer", "chorusSink setExhaustMode error. e:" + e.getMessage());
                            }
                        }
                    }
                    IFilterManager videoFilterMgr = liveCoreLIZ.getVideoFilterMgr();
                    if (videoFilterMgr != null) {
                        videoFilterMgr.setRenderSinkOnlyMixWithRTC(true);
                    }
                    IAudioFilterManager audioFilterMgr2 = liveCoreLIZ.getAudioFilterMgr();
                    if (audioFilterMgr2 != null) {
                        audioFilterMgr2.setOnlyMixWithRTC(true);
                    }
                }
            }
        }
    }

    @Override // X.C640920OyF
    public final void LIZLLL(MixedStreamConfig mixedStreamConfig) throws JSONException {
        MixedStreamVideoConfig mixedStreamVideoConfig;
        if (this.LIZ) {
            AVLog.iow("RtcClientStreamMixer", "rtc client mix is running, just return ");
            return;
        }
        this.LIZ = true;
        C640660Oxp c640660OxpLIZ = this.LJI.LIZ();
        this.LJIJ = c640660OxpLIZ.LJIIJ;
        this.LJIIZILJ = c640660OxpLIZ.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTranscoding ");
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mixedStreamConfig.getTranscodeMessage()));
        AVLog.iod("RtcClientStreamMixer", StringBuilderCache.release(sb));
        int i = this.LJIJJ.LJII;
        if (i > 0 && (mixedStreamVideoConfig = mixedStreamConfig.videoConfig) != null) {
            mixedStreamVideoConfig.bitrate = i;
        }
        this.LJJ = 0L;
        this.LJJI = 0L;
        if (!this.LJJIFFI) {
            C641020OyP c641020OyP = this.LJI;
            if (c641020OyP.LJJJIL != Config.ChorusCharacter.NO_USE && !c641020OyP.LJJJJ) {
                LJII();
                this.LJJIFFI = true;
            }
        }
        ClientMixedStreamConfig clientMixedStreamConfig = new ClientMixedStreamConfig();
        this.LJJIJ = clientMixedStreamConfig;
        clientMixedStreamConfig.useAudioMixer = false;
        clientMixedStreamConfig.videoFormat = MixedStreamClientMixVideoFormat.MIXED_STREAM_CLIENT_MIX_VIDEO_FORMAT_TEXTURE_2D;
        this.LIZLLL.setClientMixedStreamObserver(new C640550Oxe(this));
        this.LIZLLL.startClientMixedStream(this.LJIL, mixedStreamConfig, this.LJJIJ);
    }

    public C640560Oxf(RTCEngine rTCEngine, C641100OyX c641100OyX) {
        this.LIZLLL = rTCEngine;
        this.LJ = c641100OyX;
        C639920Owd c639920Owd = c641100OyX.LJIILIIL;
        this.LJFF = c639920Owd;
        this.LJI = c641100OyX.LIZ;
        if (c639920Owd != null) {
            this.LJII = c639920Owd.LIZ();
        }
        this.LIZIZ = Config.MixStreamType.RTC_CLIENT_MIX;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("InteractMixThread");
        LJJIJIIJI = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(LJJIJIIJI.getLooper());
        QmiHandler.setName2(transmitHandler, "RtcClientStreamMixer_<init>_mMixThreadHandler");
        LJJIJIIJIL = transmitHandler;
        this.LJIJI = c641100OyX.LJIIIZ;
        this.LJIJJLI = c641100OyX.LJIIL;
        this.LJIJJ = c641100OyX.LJIIZILJ.LJ;
    }

    @Override // X.C640920OyF
    public final void LJFF(List<C641740OzZ> list, String str, boolean z, boolean z2, Map<String, Client.RTCWaterMarkRegion> map) throws JSONException {
        MixedStreamConfig mixedStreamConfigLJII;
        String str2;
        MixedStreamVideoConfig mixedStreamVideoConfig;
        String str3;
        String str4 = str;
        C641100OyX c641100OyX = this.LJ;
        C641020OyP c641020OyP = c641100OyX.LIZ;
        JSONObject jSONObjectLJIIIIZZ = c641100OyX.LJIIIIZZ(this.LJIL);
        if (c641020OyP.LJIIJJI != Config.Character.ANCHOR || TextUtils.isEmpty(c641020OyP.LIZ().LIZLLL()) || (mixedStreamConfigLJII = this.LJ.LJII(false)) == null) {
            return;
        }
        AVLog.debugTrace(list, str4);
        this.LJ.LJFF(list, mixedStreamConfigLJII);
        if (str4 == null) {
            str2 = "";
        } else {
            str2 = str4;
        }
        AVLog.i("RtcClientStreamMixer", str2);
        mixedStreamConfigLJII.userConfigExtraInfo = str4;
        if (jSONObjectLJIIIIZZ != null && !TextUtils.isEmpty(c641020OyP.LIZ().LIZLLL())) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(c641020OyP.LIZ().LIZLLL());
                if (matcher.find()) {
                    jSONObjectLJIIIIZZ.put("streamName", matcher.group());
                    mixedStreamConfigLJII.authInfo = jSONObjectLJIIIIZZ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.RtcClientStreamMixer", "updateMixStream", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        try {
            LiveCore liveCoreLIZ = this.LJFF.LIZ();
            if (liveCoreLIZ != null) {
                if (this.LJIJI.LJJJLZIJ) {
                    AVLog.ioe("RtcClientStreamMixer", "Interact sei already cleared, don't add again!");
                } else {
                    if (this.LJI.LJJIIZ) {
                        if (str4 == null) {
                            str3 = "";
                        } else {
                            str3 = str4;
                        }
                        liveCoreLIZ.addSeiField("app_data", str3, 1, false, false);
                        liveCoreLIZ.addSeiField("ts", Long.valueOf(System.currentTimeMillis()), 1, false, true);
                    }
                    if (this.LJI.LIZ() != null) {
                        liveCoreLIZ.addSeiField("canvas", new JSONObject().put("w", this.LJI.LIZ().LIZ).put("h", this.LJI.LIZ().LIZIZ).put("bgnd", this.LJI.LIZ().LIZIZ()), -1);
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                    liveCoreLIZ.addSeiField("app_data", str4, -1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveCore_Android_MixStream_");
                    sb.append(this.LJIJJ.LJI);
                    liveCoreLIZ.addSeiField("source", StringBuilderCache.release(sb), -1);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv6.mix5.RtcClientStreamMixer", "composeSei", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (map != null) {
            this.LJ.LIZLLL(z2, map, mixedStreamConfigLJII);
        }
        if (z) {
            int i = this.LJIJJ.LJII;
            if (i > 0 && (mixedStreamVideoConfig = mixedStreamConfigLJII.videoConfig) != null) {
                mixedStreamVideoConfig.bitrate = i;
            }
            if (!this.LJJIFFI) {
                C641020OyP c641020OyP2 = this.LJI;
                if (c641020OyP2.LJJJIL != Config.ChorusCharacter.NO_USE && !c641020OyP2.LJJJJ) {
                    LJII();
                    this.LJJIFFI = true;
                }
            }
            if (this.LJJIFFI) {
                C641020OyP c641020OyP3 = this.LJI;
                if (c641020OyP3.LJJJIL == Config.ChorusCharacter.NO_USE && !c641020OyP3.LJJJJ) {
                    this.LJJIFFI = false;
                    LJIIIIZZ();
                }
            }
            this.LIZLLL.updateClientMixedStream(this.LJIL, mixedStreamConfigLJII, this.LJJIJ);
        }
    }
}
