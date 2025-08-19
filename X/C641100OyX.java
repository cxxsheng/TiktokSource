package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.Orientation;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.live.MixedStreamAudioConfig;
import com.ss.bytertc.engine.live.MixedStreamAudioEffectConfig;
import com.ss.bytertc.engine.live.MixedStreamAudioProfile;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionImageWaterMarkConfig;
import com.ss.bytertc.engine.live.MixedStreamLayoutRegionType;
import com.ss.bytertc.engine.live.MixedStreamMediaType;
import com.ss.bytertc.engine.live.MixedStreamRenderMode;
import com.ss.bytertc.engine.live.MixedStreamSpatialAudioConfig;
import com.ss.bytertc.engine.live.MixedStreamSyncControlConfig;
import com.ss.bytertc.engine.live.MixedStreamSyncStrategy;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamVideoCodecType;
import com.ss.bytertc.engine.live.MixedStreamVideoConfig;
import com.ss.bytertc.engine.live.SourceCrop;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OyX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641100OyX {
    public final C641020OyP LIZ;
    public final RTCEngine LIZIZ;
    public JSONObject LIZJ;
    public final C640610Oxk LIZLLL;
    public boolean LJ;
    public final InterfaceC640380OxN LJFF;
    public Runnable LJI;
    public final IRTCEngineEventHandler LJII;
    public final C641780Ozd LJIIIIZZ;
    public final C641090OyW LJIIIZ;
    public C640920OyF LJIIJ;
    public Config.MixStreamType LJIIJJI;
    public final C640670Oxq LJIIL;
    public final C639920Owd LJIILIIL;
    public String LJIILJJIL;
    public final InterfaceC316300CLh LJIILL;
    public boolean LJIILLIIL;
    public final C641990Ozy LJIIZILJ;
    public VideoEncoderConfig LJIJ;
    public String LJIL;
    public final C641810Ozg LJIJI = new C641810Ozg(0, 0, 0);
    public boolean LJIJJ = false;
    public final C641880Ozn LJIJJLI = new C641880Ozn();
    public List<C641740OzZ> LJJ = null;
    public final C641810Ozg LJJI = new C641810Ozg(0, 0, 0);
    public final C641880Ozn LJJIFFI = new C641880Ozn();
    public boolean LJJII = false;
    public boolean LJJIII = false;
    public final Object LJJIIJ = new Object();
    public final Map<String, C640920OyF> LJJIIJZLJL = new ConcurrentHashMap();

    public final void LJIIJJI() {
        boolean z;
        C640920OyF c640920OyF = this.LJIIJ;
        if (c640920OyF != null) {
            c640920OyF.LJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLiveTranscoding liveCore is null: ");
        if (this.LJIILIIL.LIZ() == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
        if (this.LIZ.LJIIZILJ && this.LJIILIIL.LIZ() != null && this.LJIILIIL.LIZ().getADM() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stopLiveTranscoding mix stream type: ");
            sb2.append(this.LIZ.LJJIJIIJI);
            AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb2));
            this.LJIILIIL.LIZ().getADM().enableAudioPushStream(true);
        }
        this.LJ = false;
        C640610Oxk c640610Oxk = this.LIZLLL;
        if (c640610Oxk != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(this);
            c640610Oxk.LJI("disableLiveTranscoding", StringBuilderCache.release(sb3));
        }
    }

    public final void LIZJ() {
        boolean z;
        C641990Ozy c641990Ozy;
        C641780Ozd c641780OzdLJIIIZ;
        int i;
        int i2;
        boolean z2 = true;
        MixedStreamConfig mixedStreamConfigLJII = LJII(true);
        if (mixedStreamConfigLJII == null) {
            C641020OyP c641020OyP = this.LIZ;
            if (c641020OyP.LJIIJJI == Config.Character.ANCHOR && c641020OyP.LJJIJIIJI == Config.MixStreamType.SERVER_MIX) {
                if (c641020OyP.LIZ() == null) {
                    AVLog.ioe("StreamMixManager", "Fail to init LiveTranscoding: MixStreamConfig is null");
                    return;
                } else {
                    if (TextUtils.isEmpty(this.LIZ.LIZ().LIZLLL())) {
                        AVLog.ioe("StreamMixManager", "Fail to init LiveTranscoding: stream url is " + this.LIZ.LIZ().LIZLLL());
                        return;
                    }
                    AVLog.ioe("StreamMixManager", "Fail to init LiveTranscoding: unknown reason");
                    return;
                }
            }
            return;
        }
        C641020OyP c641020OyP2 = this.LIZ;
        InterfaceC641520OzD interfaceC641520OzD = c641020OyP2.LJJJLL;
        if (interfaceC641520OzD == null) {
            String str = "InteractConfig.getStreamMixer is null: interact mode " + this.LIZ.LJIILJJIL + ", character " + this.LIZ.LJIIJJI + ", mix type " + this.LIZ.LJJIJIIJI + ". Create client stack: " + this.LIZ.LJJJZ;
            AVLog.ioe("StreamMixManager", str);
            AVLog.logKibana(6, "StreamMixManager", str, null);
            return;
        }
        int i3 = c641020OyP2.LIZ().LIZ;
        int i4 = this.LIZ.LIZ().LIZIZ;
        VideoEncoderConfig videoEncoderConfig = this.LJIJ;
        if (videoEncoderConfig != null && (i = videoEncoderConfig.width) > 0 && (i2 = videoEncoderConfig.height) > 0) {
            i4 = i2;
            i3 = i;
        }
        List<C641740OzZ> listLJIILLIIL = this.LJIIIZ.LJIILLIIL();
        C641090OyW c641090OyW = this.LJIIIZ;
        if (c641090OyW != null && (c641990Ozy = c641090OyW.LIZLLL) != null && c641990Ozy.LJIIIZ() != null && (c641780OzdLJIIIZ = this.LJIIIZ.LIZLLL.LJIIIZ()) != null && c641780OzdLJIIIZ.LIZLLL != null) {
            String str2 = this.LJIIIZ.LIZLLL.LJIIIZ().LIZLLL;
            this.LJIILJJIL = str2;
            mixedStreamConfigLJII.roomID = str2;
        }
        String strLIZIZ = interfaceC641520OzD.LIZIZ(i3, i4, listLJIILLIIL);
        if (((ArrayList) listLJIILLIIL).isEmpty()) {
            AVLog.iow("StreamMixManager", "startMixStream with empty regions, sei: " + strLIZIZ + ", region is invalid");
        }
        AVLog.iow("StreamMixManager", "startMixStream mixStream result: sei" + strLIZIZ + ", region:" + LJ(listLJIILLIIL));
        this.LJIJJ = interfaceC641520OzD.LIZ(this.LJIJI, this.LJIJJLI);
        LJFF(listLJIILLIIL, mixedStreamConfigLJII);
        mixedStreamConfigLJII.userConfigExtraInfo = strLIZIZ;
        if (this.LIZJ != null && !TextUtils.isEmpty(this.LIZ.LIZ().LIZLLL())) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(this.LIZ.LIZ().LIZLLL());
                if (matcher.find()) {
                    this.LIZJ.put("streamName", matcher.group());
                    mixedStreamConfigLJII.authInfo = this.LIZJ;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.StreamMixManager", "configMixTranscoding", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZJ = null;
        }
        this.LJ = true;
        C640920OyF c640920OyF = this.LJIIJ;
        if (c640920OyF != null) {
            c640920OyF.LIZLLL(mixedStreamConfigLJII);
        }
        C641020OyP c641020OyP3 = this.LIZ;
        if (!c641020OyP3.LJL || c641020OyP3.LJJIJIIJI != Config.MixStreamType.SERVER_MIX) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLiveTranscoding liveCore is null: ");
            if (this.LJIILIIL.LIZ() == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb));
            if (this.LIZ.LJIIZILJ && this.LJIILIIL.LIZ() != null && this.LJIILIIL.LIZ().getADM() != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startLiveTranscoding mix stream type: ");
                sb2.append(this.LIZ.LJJIJIIJI);
                AVLog.iow("AudioDeviceModule", StringBuilderCache.release(sb2));
                AudioDeviceModule adm = this.LJIILIIL.LIZ().getADM();
                if (this.LIZ.LJJIJIIJI == Config.MixStreamType.SERVER_MIX) {
                    z2 = false;
                }
                adm.enableAudioPushStream(z2);
            }
        }
        mixedStreamConfigLJII.authInfo = null;
        C640610Oxk c640610Oxk = this.LIZLLL;
        if (c640610Oxk != null) {
            c640610Oxk.LJI("enableLiveTranscoding", "" + this + mixedStreamConfigLJII.toString());
        }
    }

    public final JSONObject LJIIIIZZ(String str) {
        C641190Oyg c641190Oyg;
        if (str != null && str.equals(this.LJIL)) {
            return this.LIZJ;
        }
        C0CCD c0ccd = (C0CCD) ((ConcurrentHashMap) this.LIZ.LJJZZIII).get(str);
        if (c0ccd != null && (c641190Oyg = c0ccd.LIZLLL) != null) {
            return c641190Oyg.LIZ;
        }
        return null;
    }

    public static String LJ(List list) {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C641740OzZ c641740OzZ = (C641740OzZ) it.next();
                if (c641740OzZ != null) {
                    jSONArray.put(new JSONObject().put("uid", c641740OzZ.LIZIZ).put("left", c641740OzZ.LIZLLL).put("top", c641740OzZ.LJ).put("width", c641740OzZ.LJFF).put("height", c641740OzZ.LJI).put("zOrder", c641740OzZ.LJIIL).put("mute", c641740OzZ.LJIIJ));
                }
            }
            return jSONArray.toString();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.StreamMixManager", "convertMixStreamLayout", "org/json/JSONException", ProfileManager.VERSION);
            AVLog.ioe("StreamMixManager", "create layout json message happen exception: " + e);
            return null;
        }
    }

    public final MixedStreamConfig LJII(boolean z) {
        MixedStreamVideoCodecType mixedStreamVideoCodecType;
        MixedStreamAudioProfile mixedStreamAudioProfile;
        MixedStreamSyncStrategy mixedStreamSyncStrategy;
        boolean z2;
        String str;
        int i;
        MixedStreamSyncStrategy mixedStreamSyncStrategy2;
        boolean z3;
        C641020OyP c641020OyP = this.LIZ;
        if (c641020OyP.LJJIJIIJI != Config.MixStreamType.NONE && c641020OyP.LJIIJJI == Config.Character.ANCHOR && c641020OyP.LIZ() != null && !TextUtils.isEmpty(this.LIZ.LIZ().LIZLLL())) {
            C640660Oxp c640660OxpLIZ = this.LIZ.LIZ();
            MixedStreamConfig mixedStreamConfigDefaultMixedStreamConfig = MixedStreamConfig.defaultMixedStreamConfig();
            MixedStreamAudioEffectConfig mixedStreamAudioEffectConfig = new MixedStreamAudioEffectConfig();
            mixedStreamConfigDefaultMixedStreamConfig.audioEffectConfig = mixedStreamAudioEffectConfig;
            mixedStreamAudioEffectConfig.mAudioEffectType = c640660OxpLIZ.LJIIZILJ;
            C641780Ozd c641780Ozd = this.LJIIIIZZ;
            mixedStreamConfigDefaultMixedStreamConfig.roomID = c641780Ozd.LIZLLL;
            mixedStreamConfigDefaultMixedStreamConfig.userID = c641780Ozd.LJFF;
            MixedStreamVideoConfig mixedStreamVideoConfig = new MixedStreamVideoConfig();
            mixedStreamVideoConfig.bitrate = c640660OxpLIZ.LIZJ;
            mixedStreamVideoConfig.fps = c640660OxpLIZ.LIZLLL;
            mixedStreamVideoConfig.height = c640660OxpLIZ.LIZIZ;
            mixedStreamVideoConfig.width = c640660OxpLIZ.LIZ;
            C641020OyP c641020OyP2 = this.LIZ;
            if (c641020OyP2.LJJLIL) {
                mixedStreamConfigDefaultMixedStreamConfig.controlConfig.pushStreamMode = c641020OyP2.LJJLJ;
            }
            if (c640660OxpLIZ.LJFF == Config.VideoCodec.BYTEVC1) {
                mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_BYTEVC1;
            } else {
                mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_H264;
            }
            mixedStreamVideoConfig.videoCodec = mixedStreamVideoCodecType;
            mixedStreamVideoConfig.gop = (int) c640660OxpLIZ.LJ;
            mixedStreamVideoConfig.enableBframe = c640660OxpLIZ.LJII.booleanValue();
            mixedStreamConfigDefaultMixedStreamConfig.videoConfig = mixedStreamVideoConfig;
            MixedStreamAudioConfig mixedStreamAudioConfig = new MixedStreamAudioConfig();
            mixedStreamAudioConfig.channels = c640660OxpLIZ.LJIIJ;
            mixedStreamAudioConfig.sampleRate = c640660OxpLIZ.LIZ();
            if (c640660OxpLIZ.LJIIL == Config.AudioProfile.HE) {
                mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_HEV1;
            } else {
                mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_LC;
            }
            mixedStreamAudioConfig.audioProfile = mixedStreamAudioProfile;
            mixedStreamAudioConfig.bitrate = c640660OxpLIZ.LJIIJJI;
            mixedStreamConfigDefaultMixedStreamConfig.audioConfig = mixedStreamAudioConfig;
            HumanOrientation humanOrientation = new HumanOrientation();
            C641800Ozf c641800Ozf = this.LJIJJLI.LIZ;
            humanOrientation.forward = new Orientation(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
            C641800Ozf c641800Ozf2 = this.LJIJJLI.LIZIZ;
            humanOrientation.right = new Orientation(c641800Ozf2.LIZ, c641800Ozf2.LIZIZ, c641800Ozf2.LIZJ);
            C641800Ozf c641800Ozf3 = this.LJIJJLI.LIZJ;
            humanOrientation.up = new Orientation(c641800Ozf3.LIZ, c641800Ozf3.LIZIZ, c641800Ozf3.LIZJ);
            MixedStreamSpatialAudioConfig mixedStreamSpatialAudioConfig = new MixedStreamSpatialAudioConfig();
            mixedStreamSpatialAudioConfig.enableSpatialRender = this.LJIJJ;
            C641810Ozg c641810Ozg = this.LJIJI;
            mixedStreamSpatialAudioConfig.audienceSpatialPosition = new Position(c641810Ozg.LIZ, c641810Ozg.LIZIZ, c641810Ozg.LIZJ);
            mixedStreamSpatialAudioConfig.audienceSpatialOrientation = humanOrientation;
            mixedStreamConfigDefaultMixedStreamConfig.spatialAudioConfig = mixedStreamSpatialAudioConfig;
            MixedStreamSyncControlConfig mixedStreamSyncControlConfig = new MixedStreamSyncControlConfig();
            if (this.LJJIII) {
                if (TextUtils.isEmpty(this.LIZ.LJJJJI)) {
                    mixedStreamSyncStrategy2 = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
                } else {
                    mixedStreamSyncStrategy2 = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_AUDIO_PRECISE_SYNC;
                }
                mixedStreamSyncControlConfig.syncStrategy = mixedStreamSyncStrategy2;
                C641020OyP c641020OyP3 = this.LIZ;
                mixedStreamSyncControlConfig.maxCacheTimeMs = c641020OyP3.LJJLJLI;
                if (c641020OyP3.LJJIJIIJI == Config.MixStreamType.RTC_CLIENT_MIX) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                mixedStreamSyncControlConfig.videoNeedSdkMix = z3;
                mixedStreamSyncControlConfig.baseUserID = c641020OyP3.LJJJJI;
                mixedStreamSyncControlConfig.baseStreamStartDelayMs = c641020OyP3.LJJJJLL;
                mixedStreamConfigDefaultMixedStreamConfig.syncControlConfig = mixedStreamSyncControlConfig;
            } else {
                C641020OyP c641020OyP4 = this.LIZ;
                Config.ChorusCharacter chorusCharacter = c641020OyP4.LJJJIL;
                if (chorusCharacter != Config.ChorusCharacter.NO_USE) {
                    mixedStreamSyncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_SIMPLEX_MODE_SYNC;
                } else {
                    mixedStreamSyncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
                }
                mixedStreamSyncControlConfig.syncStrategy = mixedStreamSyncStrategy;
                mixedStreamSyncControlConfig.maxCacheTimeMs = c641020OyP4.LJJLJLI;
                if (c641020OyP4.LJJIJIIJI == Config.MixStreamType.RTC_CLIENT_MIX) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                mixedStreamSyncControlConfig.videoNeedSdkMix = z2;
                if (chorusCharacter == Config.ChorusCharacter.MAIN_SINGER) {
                    str = this.LJIIIIZZ.LJFF;
                } else {
                    str = c641020OyP4.LJJJJI;
                }
                mixedStreamSyncControlConfig.baseUserID = str;
                mixedStreamConfigDefaultMixedStreamConfig.syncControlConfig = mixedStreamSyncControlConfig;
            }
            VideoEncoderConfig videoEncoderConfig = this.LJIJ;
            if (videoEncoderConfig != null) {
                int i2 = videoEncoderConfig.width;
                if (i2 > 0 && (i = videoEncoderConfig.height) > 0) {
                    MixedStreamVideoConfig mixedStreamVideoConfig2 = mixedStreamConfigDefaultMixedStreamConfig.videoConfig;
                    mixedStreamVideoConfig2.width = i2;
                    mixedStreamVideoConfig2.height = i;
                }
                int i3 = videoEncoderConfig.maxBitrate;
                if (i3 > 0) {
                    mixedStreamConfigDefaultMixedStreamConfig.videoConfig.bitrate = i3;
                }
                int i4 = videoEncoderConfig.frameRate;
                if (i4 > 0) {
                    mixedStreamConfigDefaultMixedStreamConfig.videoConfig.fps = i4;
                }
            }
            if (z) {
                c640660OxpLIZ.LJIILL = System.currentTimeMillis();
            }
            mixedStreamConfigDefaultMixedStreamConfig.backgroundColor = String.format("#%06x", Integer.valueOf(c640660OxpLIZ.LJIIIIZZ));
            return mixedStreamConfigDefaultMixedStreamConfig;
        }
        return null;
    }

    public final C640920OyF LIZ(Config.MixStreamType mixStreamType, Boolean bool) {
        if (mixStreamType == Config.MixStreamType.SERVER_MIX) {
            return new C640910OyE(this.LIZIZ, this, this.LJIL, this.LIZ, false);
        }
        LiveCore liveCoreLIZ = null;
        if (mixStreamType != Config.MixStreamType.RTC_CLIENT_MIX && mixStreamType != Config.MixStreamType.CLIENT_MIX) {
            return null;
        }
        C640560Oxf c640560Oxf = new C640560Oxf(this.LIZIZ, this);
        if (bool.booleanValue()) {
            C639920Owd c639920Owd = this.LJIILIIL;
            if (c639920Owd != null) {
                liveCoreLIZ = c639920Owd.LIZ();
            }
            c640560Oxf.LIZJ = new C626810ObU(liveCoreLIZ);
        }
        return c640560Oxf;
    }

    public final void LJFF(List<C641740OzZ> list, MixedStreamConfig mixedStreamConfig) {
        double d;
        MixedStreamMediaType mixedStreamMediaType;
        int size = list.size();
        MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = new MixedStreamLayoutRegionConfig[size];
        for (int i = 0; i < size; i++) {
            C641740OzZ c641740OzZ = list.get(i);
            if (!TextUtils.isEmpty(c641740OzZ.LIZIZ) || !TextUtils.isEmpty(c641740OzZ.LJJ)) {
                String str = c641740OzZ.LIZIZ;
                double d2 = c641740OzZ.LIZLLL;
                double d3 = c641740OzZ.LJ;
                double d4 = c641740OzZ.LJFF;
                double d5 = c641740OzZ.LJI;
                int i2 = c641740OzZ.LJIIL;
                if (c641740OzZ.LJIIJJI) {
                    d = 0.0d;
                } else {
                    d = 1.0d;
                }
                MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfigLJIIIZ = LJIIIZ(str, d2, d3, d4, d5, i2, d, c641740OzZ.LJIJI, c641740OzZ.LJIJJLI, c641740OzZ.LJJ, c641740OzZ.LJJI, c641740OzZ.LJJIFFI, c641740OzZ.LJIJJ, c641740OzZ.LJJII);
                if (c641740OzZ.LJIIJ) {
                    mixedStreamMediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_VIDEO_ONLY;
                } else {
                    mixedStreamMediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_AUDIO_AND_VIDEO;
                }
                mixedStreamLayoutRegionConfigLJIIIZ.mediaType = mixedStreamMediaType;
                mixedStreamLayoutRegionConfigLJIIIZ.cornerRadius = c641740OzZ.LJIJ;
                int i3 = c641740OzZ.LJIILLIIL;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            mixedStreamLayoutRegionConfigLJIIIZ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                        } else {
                            mixedStreamLayoutRegionConfigLJIIIZ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_ADAPTIVE;
                        }
                    } else {
                        mixedStreamLayoutRegionConfigLJIIIZ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_FIT;
                    }
                } else {
                    mixedStreamLayoutRegionConfigLJIIIZ.renderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                }
                mixedStreamLayoutRegionConfigLJIIIZ.spatialPosition = new Position(c641740OzZ.LJIILIIL, c641740OzZ.LJIILJJIL, c641740OzZ.LJIILL);
                mixedStreamLayoutRegionConfigLJIIIZ.applySpatialAudio = c641740OzZ.LJIIZILJ;
                mixedStreamLayoutRegionConfigLJIIIZ.streamType = c641740OzZ.LJIL;
                mixedStreamLayoutRegionConfigArr[i] = mixedStreamLayoutRegionConfigLJIIIZ;
            }
        }
        mixedStreamConfig.regions = mixedStreamLayoutRegionConfigArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003b, code lost:
    
        if (r5 != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r2.LJIILIIL != r4.LJIILIIL) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r2.LJIILJJIL != r4.LJIILJJIL) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
    
        if (r2.LJIILL == r4.LJIILL) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
    
        r5 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.util.List<X.C641740OzZ> r9, java.util.List<X.C641740OzZ> r10) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641100OyX.LIZIZ(java.util.List, java.util.List):boolean");
    }

    public final MixedStreamConfig LJI(C0CCD c0ccd, boolean z) {
        MixedStreamVideoCodecType mixedStreamVideoCodecType;
        MixedStreamAudioProfile mixedStreamAudioProfile;
        MixedStreamSyncStrategy mixedStreamSyncStrategy;
        boolean z2;
        int i;
        MixedStreamSyncStrategy mixedStreamSyncStrategy2;
        boolean z3;
        String str;
        if (c0ccd != null) {
            String str2 = c0ccd.LIZIZ;
            if (c0ccd.LIZ != Config.MixStreamType.NONE) {
                C641020OyP c641020OyP = this.LIZ;
                if (c641020OyP.LJIIJJI == Config.Character.ANCHOR && c641020OyP.LIZ() != null && !TextUtils.isEmpty(str2)) {
                    C640660Oxp c640660OxpLIZ = this.LIZ.LIZ();
                    MixedStreamConfig mixedStreamConfigDefaultMixedStreamConfig = MixedStreamConfig.defaultMixedStreamConfig();
                    MixedStreamAudioEffectConfig mixedStreamAudioEffectConfig = new MixedStreamAudioEffectConfig();
                    mixedStreamConfigDefaultMixedStreamConfig.audioEffectConfig = mixedStreamAudioEffectConfig;
                    mixedStreamAudioEffectConfig.mAudioEffectType = c640660OxpLIZ.LJIIZILJ;
                    C641780Ozd c641780Ozd = this.LJIIIIZZ;
                    mixedStreamConfigDefaultMixedStreamConfig.roomID = c641780Ozd.LIZLLL;
                    mixedStreamConfigDefaultMixedStreamConfig.userID = c641780Ozd.LJFF;
                    MixedStreamVideoConfig mixedStreamVideoConfig = new MixedStreamVideoConfig();
                    mixedStreamVideoConfig.bitrate = c640660OxpLIZ.LIZJ;
                    mixedStreamVideoConfig.fps = c640660OxpLIZ.LIZLLL;
                    mixedStreamVideoConfig.height = c640660OxpLIZ.LIZIZ;
                    mixedStreamVideoConfig.width = c640660OxpLIZ.LIZ;
                    if (c640660OxpLIZ.LJFF == Config.VideoCodec.BYTEVC1) {
                        mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_BYTEVC1;
                    } else {
                        mixedStreamVideoCodecType = MixedStreamVideoCodecType.MIXED_STREAM_VIDEO_CODEC_TYPE_H264;
                    }
                    mixedStreamVideoConfig.videoCodec = mixedStreamVideoCodecType;
                    mixedStreamVideoConfig.gop = (int) c640660OxpLIZ.LJ;
                    mixedStreamVideoConfig.enableBframe = c640660OxpLIZ.LJII.booleanValue();
                    mixedStreamConfigDefaultMixedStreamConfig.videoConfig = mixedStreamVideoConfig;
                    MixedStreamAudioConfig mixedStreamAudioConfig = new MixedStreamAudioConfig();
                    mixedStreamAudioConfig.channels = c640660OxpLIZ.LJIIJ;
                    mixedStreamAudioConfig.sampleRate = c640660OxpLIZ.LIZ();
                    if (c640660OxpLIZ.LJIIL == Config.AudioProfile.HE) {
                        mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_HEV1;
                    } else {
                        mixedStreamAudioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_LC;
                    }
                    mixedStreamAudioConfig.audioProfile = mixedStreamAudioProfile;
                    mixedStreamAudioConfig.bitrate = c640660OxpLIZ.LJIIJJI;
                    mixedStreamConfigDefaultMixedStreamConfig.audioConfig = mixedStreamAudioConfig;
                    MixedStreamSyncControlConfig mixedStreamSyncControlConfig = new MixedStreamSyncControlConfig();
                    if (!this.LJJIII && !c0ccd.LIZLLL.LJIIJ.booleanValue()) {
                        C641020OyP c641020OyP2 = this.LIZ;
                        Config.ChorusCharacter chorusCharacter = c641020OyP2.LJJJIL;
                        if (chorusCharacter != Config.ChorusCharacter.NO_USE) {
                            mixedStreamSyncStrategy2 = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_SIMPLEX_MODE_SYNC;
                        } else {
                            mixedStreamSyncStrategy2 = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
                        }
                        mixedStreamSyncControlConfig.syncStrategy = mixedStreamSyncStrategy2;
                        mixedStreamSyncControlConfig.maxCacheTimeMs = c641020OyP2.LJJLJLI;
                        if (c0ccd.LIZ == Config.MixStreamType.RTC_CLIENT_MIX) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        mixedStreamSyncControlConfig.videoNeedSdkMix = z3;
                        if (chorusCharacter == Config.ChorusCharacter.MAIN_SINGER) {
                            str = this.LJIIIIZZ.LJFF;
                        } else {
                            str = c641020OyP2.LJJJJI;
                        }
                        mixedStreamSyncControlConfig.baseUserID = str;
                        mixedStreamConfigDefaultMixedStreamConfig.syncControlConfig = mixedStreamSyncControlConfig;
                    } else {
                        if (TextUtils.isEmpty(c0ccd.LIZLLL.LJIIIIZZ)) {
                            mixedStreamSyncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_NO_SYNC;
                        } else {
                            mixedStreamSyncStrategy = MixedStreamSyncStrategy.MIXED_STREAM_SYNC_STRATEGY_AUDIO_PRECISE_SYNC;
                        }
                        mixedStreamSyncControlConfig.syncStrategy = mixedStreamSyncStrategy;
                        mixedStreamSyncControlConfig.maxCacheTimeMs = this.LIZ.LJJLJLI;
                        if (c0ccd.LIZ == Config.MixStreamType.RTC_CLIENT_MIX) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        mixedStreamSyncControlConfig.videoNeedSdkMix = z2;
                        String str3 = c0ccd.LIZLLL.LJIIIIZZ;
                        if (str3 != null && !str3.equals("")) {
                            C641190Oyg c641190Oyg = c0ccd.LIZLLL;
                            mixedStreamSyncControlConfig.baseUserID = c641190Oyg.LJIIIIZZ;
                            mixedStreamSyncControlConfig.baseStreamType = c641190Oyg.LJIIIZ;
                            mixedStreamSyncControlConfig.baseRoomID = c641190Oyg.LJII;
                            mixedStreamSyncControlConfig.baseStreamStartDelayMs = c641190Oyg.LJIIJJI;
                        }
                        mixedStreamConfigDefaultMixedStreamConfig.syncControlConfig = mixedStreamSyncControlConfig;
                    }
                    VideoEncoderConfig videoEncoderConfig = this.LJIJ;
                    if (videoEncoderConfig != null) {
                        int i2 = videoEncoderConfig.width;
                        if (i2 > 0 && (i = videoEncoderConfig.height) > 0) {
                            MixedStreamVideoConfig mixedStreamVideoConfig2 = mixedStreamConfigDefaultMixedStreamConfig.videoConfig;
                            mixedStreamVideoConfig2.width = i2;
                            mixedStreamVideoConfig2.height = i;
                        }
                        int i3 = videoEncoderConfig.maxBitrate;
                        if (i3 > 0) {
                            mixedStreamConfigDefaultMixedStreamConfig.videoConfig.bitrate = i3;
                        }
                        int i4 = videoEncoderConfig.frameRate;
                        if (i4 > 0) {
                            mixedStreamConfigDefaultMixedStreamConfig.videoConfig.fps = i4;
                        }
                    }
                    if (z) {
                        c640660OxpLIZ.LJIILL = System.currentTimeMillis();
                    }
                    mixedStreamConfigDefaultMixedStreamConfig.backgroundColor = String.format("#%06x", Integer.valueOf(c640660OxpLIZ.LJIIIIZZ));
                    return mixedStreamConfigDefaultMixedStreamConfig;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void LJIIJ(MixedStreamTaskEvent mixedStreamTaskEvent, int i, int i2) {
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_SUCCESS) {
            this.LJIILL.LJJLJLI(this.LJIIIZ, 401, i, Integer.valueOf(i2));
        }
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_FAILED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch to server mix failed, postprocess error code: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            this.LIZLLL.LJIIIIZZ(8304, strRelease);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("switch to server mix failed, error_msg");
            sb2.append(strRelease);
            AVLog.iod("StreamMixManager", StringBuilderCache.release(sb2));
            this.LJIILL.LJJLJLI(this.LJIIIZ, 401, 8304L, Integer.valueOf(i2));
            Config.MixStreamType mixStreamType = this.LJIIJJI;
            if (mixStreamType != Config.MixStreamType.NONE) {
                this.LJIIIZ.LLLFZ(mixStreamType);
            }
        }
        this.LJIILLIIL = false;
    }

    public final void LIZLLL(boolean z, Map<String, Client.RTCWaterMarkRegion> map, MixedStreamConfig mixedStreamConfig) {
        if (map != null && map.size() != 0) {
            MixedStreamLayoutRegionConfig[] mixedStreamLayoutRegionConfigArr = mixedStreamConfig.regions;
            ArrayList arrayList = new ArrayList();
            for (MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig : mixedStreamLayoutRegionConfigArr) {
                arrayList.add(mixedStreamLayoutRegionConfig);
            }
            for (Map.Entry<String, Client.RTCWaterMarkRegion> entry : map.entrySet()) {
                MixedStreamRenderMode mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_HIDDEN;
                int i = C641470Oz8.LIZ[entry.getValue().LJI.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_ADAPTIVE;
                        }
                    } else {
                        mixedStreamRenderMode = MixedStreamRenderMode.MIXED_STREAM_RENDER_MODE_FIT;
                    }
                }
                MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfigLJIIIZ = LJIIIZ(entry.getKey(), entry.getValue().LIZ, entry.getValue().LIZIZ, entry.getValue().LIZJ, entry.getValue().LIZLLL, entry.getValue().LJ, entry.getValue().LJFF, "", null, null, false, false, 100, VideoSuperResolutionMode.OFF);
                mixedStreamLayoutRegionConfigLJIIIZ.mediaType = MixedStreamMediaType.MIXED_STREAM_MEDIA_TYPE_VIDEO_ONLY;
                mixedStreamLayoutRegionConfigLJIIIZ.renderMode = mixedStreamRenderMode;
                mixedStreamLayoutRegionConfigLJIIIZ.regionContentType = MixedStreamLayoutRegionType.MIXED_STREAM_LAYOUT_REGION_TYPE_IMAGE;
                if (z) {
                    mixedStreamLayoutRegionConfigLJIIIZ.imageWaterMarkConfig = new MixedStreamLayoutRegionImageWaterMarkConfig(entry.getValue().LJII.getWidth(), entry.getValue().LJII.getHeight());
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(entry.getValue().LJII.getByteCount());
                    entry.getValue().LJII.copyPixelsToBuffer(byteBufferAllocate);
                    mixedStreamLayoutRegionConfigLJIIIZ.imageWaterMark = byteBufferAllocate.array();
                }
                arrayList.add(mixedStreamLayoutRegionConfigLJIIIZ);
            }
            mixedStreamConfig.regions = (MixedStreamLayoutRegionConfig[]) arrayList.toArray(new MixedStreamLayoutRegionConfig[arrayList.size()]);
        }
    }

    public final void LJIIL(final List list, final Map map, final boolean z, final boolean z2) {
        int i;
        int i2;
        InterfaceC641520OzD interfaceC641520OzD;
        C641020OyP c641020OyP = this.LIZ;
        if (c641020OyP.LJIIJJI == Config.Character.ANCHOR && c641020OyP.LJJIJIIJI != Config.MixStreamType.NONE) {
            C640920OyF c640920OyF = this.LJIIJ;
            if (c640920OyF != null && c640920OyF.LIZ) {
                int i3 = c641020OyP.LIZ().LIZ;
                int i4 = this.LIZ.LIZ().LIZIZ;
                VideoEncoderConfig videoEncoderConfig = this.LJIJ;
                if (videoEncoderConfig == null || (i = videoEncoderConfig.width) <= 0 || (i2 = videoEncoderConfig.height) <= 0) {
                    i = i3;
                    i2 = i4;
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZ.LJJZZIII;
                for (Object obj : concurrentHashMap.keySet()) {
                    C0CCD c0ccd = (C0CCD) concurrentHashMap.get(obj);
                    final C640920OyF c640920OyF2 = (C640920OyF) ((ConcurrentHashMap) this.LJJIIJZLJL).get(obj);
                    if (c0ccd != null && c640920OyF2 != null && (interfaceC641520OzD = c0ccd.LIZJ) != null) {
                        final String strLIZIZ = interfaceC641520OzD.LIZIZ(i, i2, list);
                        C641190Oyg c641190Oyg = c0ccd.LIZLLL;
                        C641810Ozg c641810Ozg = c641190Oyg.LJ;
                        C641810Ozg c641810Ozg2 = c641190Oyg.LIZJ;
                        c641810Ozg.LIZ = c641810Ozg2.LIZ;
                        c641810Ozg.LIZIZ = c641810Ozg2.LIZIZ;
                        c641810Ozg.LIZJ = c641810Ozg2.LIZJ;
                        C641880Ozn c641880Ozn = c641190Oyg.LJFF;
                        C641880Ozn c641880Ozn2 = c641190Oyg.LIZLLL;
                        C641800Ozf c641800Ozf = c641880Ozn2.LIZ;
                        c641880Ozn.LIZ = new C641800Ozf(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
                        C641800Ozf c641800Ozf2 = c641880Ozn2.LIZIZ;
                        c641880Ozn.LIZIZ = new C641800Ozf(c641800Ozf2.LIZ, c641800Ozf2.LIZIZ, c641800Ozf2.LIZJ);
                        C641800Ozf c641800Ozf3 = c641880Ozn2.LIZJ;
                        c641880Ozn.LIZJ = new C641800Ozf(c641800Ozf3.LIZ, c641800Ozf3.LIZIZ, c641800Ozf3.LIZJ);
                        c641190Oyg.LIZIZ.booleanValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("This is LiveLink, mixType is :");
                        sb.append(this.LIZ.LJJIJIIJI.toString());
                        sb.append(", updateExtraMixStream mixStream result: sei");
                        sb.append(strLIZIZ);
                        sb.append(", region:");
                        sb.append(LJ(list));
                        AVLog.iow("StreamMixManager", StringBuilderCache.release(sb));
                        if (((ArrayList) list).isEmpty()) {
                            continue;
                        } else {
                            synchronized (this.LJJIIJ) {
                                c0ccd.LIZLLL.LIZ(list);
                            }
                            if (C640690Oxs.LIZJ() != null) {
                                C640690Oxs.LJFF(new Runnable() { // from class: X.0OyM
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c640920OyF2.LJFF(list, strLIZIZ, z, z2, map);
                                    }
                                });
                            }
                        }
                    }
                }
                return;
            }
            AVLog.iow("StreamMixManager", "updateExtraMixStream before startMixStream, return");
        }
    }

    public void onStreamMixEvent(String str, MixedStreamTaskEvent mixedStreamTaskEvent, final String str2, MixedStreamTaskErrorCode mixedStreamTaskErrorCode, int i) {
        if (str != null && !str.equals(this.LJIL) && ((ConcurrentHashMap) this.LJJIIJZLJL).containsKey(str)) {
            if (mixedStreamTaskEvent.value() == MixedStreamTaskEvent.STOP_FAILED.value() || mixedStreamTaskEvent.value() == MixedStreamTaskEvent.START_FAILED.value() || mixedStreamTaskEvent.value() == MixedStreamTaskEvent.UPDATE_FAILED.value()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("taskId: ");
                sb.append(str);
                sb.append(", extra stream mix failed: ");
                sb.append(mixedStreamTaskErrorCode);
                sb.append(", mixType: ");
                sb.append(i);
                sb.append(" msg : ");
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                this.LIZLLL.LJIIIIZZ(8305, strRelease);
                AVLog.iow("StreamMixManager", strRelease);
                this.LJIILL.LJJLJLI(this.LJIIIZ, 405, 0L, Integer.valueOf(mixedStreamTaskErrorCode.value()), Integer.valueOf(i), str);
            }
            if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_SUCCESS) {
                this.LJIILL.LJJLJLI(this.LJIIIZ, 406, mixedStreamTaskErrorCode.value(), Integer.valueOf(i), str);
                return;
            }
            return;
        }
        final int iValue = mixedStreamTaskErrorCode.value();
        final C640610Oxk c640610Oxk = this.LIZLLL;
        c640610Oxk.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oic
            public CallbackRunnable _d_p;
            public final /* synthetic */ int d = 0;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_stream_state_changed");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("error_code", iValue).put("message", str2).put("state", this.d);
                    c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$21", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
        if (mixedStreamTaskErrorCode == MixedStreamTaskErrorCode.MIX_IMAGE_FAIL) {
            this.LJIILL.LJJLJLI(this.LJIIIZ, 402, iValue, Integer.valueOf(i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("taskId: ");
            sb2.append(str);
            sb2.append(", image mix failed: ");
            sb2.append(iValue);
            sb2.append(", mixType: ");
            sb2.append(i);
            String strRelease2 = StringBuilderCache.release(sb2);
            this.LIZLLL.LJIIIIZZ(8305, strRelease2);
            AVLog.iod("StreamMixManager", strRelease2);
        }
        if (mixedStreamTaskErrorCode == MixedStreamTaskErrorCode.STREAM_SYNC_WORSE) {
            this.LJIILL.LJJLJLI(this.LJIIIZ, 403, iValue, Integer.valueOf(i));
        }
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_SUCCESS) {
            ((C641220Oyj) this.LJFF).LIZ();
            final boolean z = this.LJIIIZ.LJIILJJIL;
            if (this.LJIILLIIL) {
                LJIIJ(mixedStreamTaskEvent, iValue, i);
            }
            this.LJIILL.LJJLJLI(this.LJIIIZ, 404, iValue, Integer.valueOf(i), str);
            if (this.LJIIIZ.LJJIZ) {
                C641020OyP c641020OyP = this.LIZ;
                if (c641020OyP.LJL && this.LJI != null && !z) {
                    c641020OyP.LIZ.post(new Runnable() { // from class: X.0Oy0
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2;
                            C641100OyX c641100OyX = this.b;
                            if (c641100OyX.LJIIIZ.LJJIZ && c641100OyX.LIZ.LJL && !z) {
                                AVLog.iod("StreamMixManager", "Received onStreamPublished callback, let livecore to stop push stream");
                                C641100OyX c641100OyX2 = this.b;
                                boolean z3 = true;
                                c641100OyX2.LJIIIZ.LJIILJJIL = true;
                                Runnable runnable = c641100OyX2.LJI;
                                if (runnable != null) {
                                    runnable.run();
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("startLiveTranscoding liveCore is null: ");
                                if (this.b.LJIILIIL.LIZ() == null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb3.append(z2);
                                AVLog.iod("AudioDeviceModule", StringBuilderCache.release(sb3));
                                C641100OyX c641100OyX3 = this.b;
                                if (c641100OyX3.LIZ.LJIIZILJ && c641100OyX3.LJIILIIL.LIZ() != null && this.b.LJIILIIL.LIZ().getADM() != null) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("startLiveTranscoding mix stream type: ");
                                    sb4.append(this.b.LIZ.LJJIJIIJI);
                                    AVLog.iow("AudioDeviceModule", StringBuilderCache.release(sb4));
                                    AudioDeviceModule adm = this.b.LJIILIIL.LIZ().getADM();
                                    if (this.b.LIZ.LJJIJIIJI == Config.MixStreamType.SERVER_MIX) {
                                        z3 = false;
                                    }
                                    adm.enableAudioPushStream(z3);
                                }
                                this.b.LJI = null;
                            }
                        }
                    });
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (mixedStreamTaskEvent == MixedStreamTaskEvent.START_FAILED) {
            if (this.LJIILLIIL) {
                LJIIJ(mixedStreamTaskEvent, iValue, i);
            } else {
                this.LJII.onError(8300);
            }
        }
    }

    public C641100OyX(C641090OyW c641090OyW, C641020OyP c641020OyP, RTCEngine rTCEngine, C640610Oxk c640610Oxk, InterfaceC640380OxN interfaceC640380OxN, IRTCEngineEventHandler iRTCEngineEventHandler, C641780Ozd c641780Ozd, C640670Oxq c640670Oxq, InterfaceC316300CLh interfaceC316300CLh, C641990Ozy c641990Ozy) {
        VideoEncoderConfig videoEncoderConfig;
        this.LJIIIZ = c641090OyW;
        this.LIZ = c641020OyP;
        this.LIZIZ = rTCEngine;
        this.LIZLLL = c640610Oxk;
        this.LJFF = interfaceC640380OxN;
        this.LJII = iRTCEngineEventHandler;
        this.LJIIIIZZ = c641780Ozd;
        this.LJIIL = c640670Oxq;
        C639920Owd c639920Owd = c640670Oxq.LIZIZ;
        this.LJIILIIL = c639920Owd;
        this.LJIILL = interfaceC316300CLh;
        this.LJIILLIIL = false;
        this.LJIIJJI = Config.MixStreamType.NONE;
        this.LJIIZILJ = c641990Ozy;
        this.LJIL = c641780Ozd.LJIIJ;
        this.LJIIJ = LIZ(c641020OyP.LJJIJIIJI, Boolean.valueOf(c641020OyP.LJLIIIL));
        if (c641020OyP.LJJIJIIJI == Config.MixStreamType.SERVER_MIX && (videoEncoderConfig = c641990Ozy.LJIILIIL.LJII) != null && videoEncoderConfig != C641720OzX.LIZ) {
            this.LJIJ = videoEncoderConfig;
        }
        if (c641020OyP.LJIIZILJ && c641020OyP.LJIIJJI != Config.Character.ANCHOR && c639920Owd.LIZ() != null && c639920Owd.LIZ().getADM() != null) {
            c639920Owd.LIZ().getADM().enableAudioPushStream(false);
        }
    }

    public final MixedStreamLayoutRegionConfig LJIIIZ(String str, double d, double d2, double d3, double d4, int i, double d5, String str2, C641730OzY c641730OzY, String str3, boolean z, boolean z2, int i2, VideoSuperResolutionMode videoSuperResolutionMode) {
        int i3;
        int i4;
        C640660Oxp c640660OxpLIZ = this.LIZ.LIZ();
        int i5 = c640660OxpLIZ.LIZ;
        int i6 = c640660OxpLIZ.LIZIZ;
        VideoEncoderConfig videoEncoderConfig = this.LJIJ;
        if (videoEncoderConfig != null && (i3 = videoEncoderConfig.width) > 0 && (i4 = videoEncoderConfig.height) > 0) {
            i6 = i4;
            i5 = i3;
        }
        MixedStreamLayoutRegionConfig mixedStreamLayoutRegionConfig = new MixedStreamLayoutRegionConfig();
        mixedStreamLayoutRegionConfig.userID = str;
        double d6 = i5;
        mixedStreamLayoutRegionConfig.locationX = (int) (d * d6);
        double d7 = i6;
        mixedStreamLayoutRegionConfig.locationY = (int) (d2 * d7);
        mixedStreamLayoutRegionConfig.width = (int) (d6 * d3);
        mixedStreamLayoutRegionConfig.height = (int) (d7 * d4);
        mixedStreamLayoutRegionConfig.zOrder = i;
        mixedStreamLayoutRegionConfig.alpha = d5;
        mixedStreamLayoutRegionConfig.ignoreRtcSei = z2;
        mixedStreamLayoutRegionConfig.videoEnhancement = z;
        mixedStreamLayoutRegionConfig.volume = i2;
        if (videoSuperResolutionMode != null) {
            mixedStreamLayoutRegionConfig.superResolutionMode = videoSuperResolutionMode.value();
        }
        if (str != null && str.equals(this.LJIIIIZZ.LJFF)) {
            mixedStreamLayoutRegionConfig.isLocalUser = true;
        }
        if (c641730OzY != null) {
            SourceCrop sourceCrop = new SourceCrop();
            sourceCrop.locationX = c641730OzY.LIZ;
            sourceCrop.locationY = c641730OzY.LIZIZ;
            sourceCrop.heightProportion = c641730OzY.LIZLLL;
            sourceCrop.widthProportion = c641730OzY.LIZJ;
            mixedStreamLayoutRegionConfig.sourceCrop = sourceCrop;
        }
        if (TextUtils.isEmpty(str3)) {
            if (!TextUtils.isEmpty(str2)) {
                mixedStreamLayoutRegionConfig.roomID = str2;
            } else if (!TextUtils.isEmpty(this.LJIILJJIL)) {
                mixedStreamLayoutRegionConfig.roomID = this.LJIILJJIL;
                return mixedStreamLayoutRegionConfig;
            }
            return mixedStreamLayoutRegionConfig;
        }
        mixedStreamLayoutRegionConfig.wtnStreamID = str3;
        return mixedStreamLayoutRegionConfig;
    }
}
