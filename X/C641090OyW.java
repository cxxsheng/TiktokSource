package X;

import O.O;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS351S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.livertc.RTCEngineProxy;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livelinksdk.statistic.RemoteUserStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreExecutorContextCreateParameter;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.VideoColorRange;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.IWTNStreamEventHandler;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.audio.ISpatialAudio;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioRenderType;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.AudioSampleRate;
import com.ss.bytertc.engine.data.AudioSourceType;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.ForwardStreamInfo;
import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.MuteState;
import com.ss.bytertc.engine.data.Orientation;
import com.ss.bytertc.engine.data.Position;
import com.ss.bytertc.engine.data.PositionInfo;
import com.ss.bytertc.engine.data.PublishState;
import com.ss.bytertc.engine.data.PublishStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoSourceType;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx;
import com.ss.bytertc.engine.live.ChorusCacheSyncMode;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.LocalAudioStats;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.MediaStreamType;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.type.StreamRemoveReason;
import com.ss.bytertc.engine.type.SubtitleConfig;
import com.ss.bytertc.engine.utils.IAudioFrame;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OyW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C641090OyW implements Client {
    public final C639920Owd LIZ;
    public final C640670Oxq LIZIZ;
    public final RTCEngineProxy LIZJ;
    public final C641990Ozy LIZLLL;
    public C641780Ozd LJ;
    public C641780Ozd LJFF;
    public Client.RtcBusinessType LJI;
    public C640610Oxk LJII;
    public final C641220Oyj LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public C641020OyP LJIIJJI;
    public final C641100OyX LJIIL;
    public RunnableC641160Oyd LJIILIIL;
    public boolean LJIILJJIL;
    public final InterfaceC639850OwW LJIILL;
    public final InterfaceC639960Owh LJIILLIIL;
    public final InterfaceC639900Owb LJIIZILJ;
    public final InterfaceC639970Owi LJIJ;
    public C640090Owu LJIJI;
    public C640040Owp LJJ;
    public C640000Owl LJJI;
    public C0P0R LJJIFFI;
    public boolean LJJIJIIJIL;
    public InterfaceC640760Oxz LJJIL;
    public boolean LJJIZ;
    public boolean LJJJ;
    public final C626850ObY LJJJI;
    public PrivacyCertManager.RunnableWithCert LJJJIL;
    public JSONObject LJJJJIZL;
    public boolean LJJJJJ;
    public final boolean LJJJJLI;
    public final String LJJJJZI;
    public InterfaceC316300CLh LJJJZ;
    public final C639860OwX LJJL;
    public Map<String, Client.RTCWaterMarkRegion> LJJLIIIIJ;
    public JSONObject LJJLIIIJ;
    public RTCRoomImpl LJJLIIIJILLIZJL;
    public final String LJJLIIIJJI;
    public final int LJJLJLI;
    public final VideoPixelFormat LJJZ;
    public RTCRoomEx LJJZZI;
    public final IWTNStream LJJZZIII;
    public boolean LJL;
    public boolean LJLI;
    public final List<String> LJLIIIL;
    public String LJLIIL;
    public boolean LJLIL;
    public boolean LJLILLLLZI;
    public String LJLJI;
    public Client.ChorusRole LJLJJI;
    public int LJLJJL;
    public int LJLJJLL;
    public int LJLJL;
    public int LJLJLJ;
    public int LJLJLLL;
    public int LJLL;
    public final List<WeakReference<LiveCore.ILiveCoreVideoFrameAvailableListener>> LJLLI;
    public volatile C1G0W LJLLILLLL;
    public C641480Oz9 LJLLJ;
    public final C0P0Q LJLLL;
    public final C640450OxU LJLLLL;
    public AbstractC641380Oyz LJLLLLLL;
    public IRTCRoomEventHandlerEx LJLZ;
    public IRTCRoomEventHandler LJZ;
    public IRTCEngineEventHandlerEx LJZI;
    public IRTCEngineEventHandler LJZL;
    public final C640400OxP LL;
    public C640860Oy9 LLD;
    public C640050Owq LLF;
    public final Map<String, C640280OxD> LJIJJ = new ConcurrentHashMap();
    public boolean LJIJJLI = true;
    public boolean LJIL = false;
    public boolean LJJII = false;
    public int LJJIII = AudioSampleRate.AUDIO_SAMPLE_RATE_48000.value();
    public int LJJIIJ = AudioChannel.AUDIO_CHANNEL_STEREO.value();
    public final Map<String, Long> LJJIIJZLJL = new ConcurrentHashMap();
    public final AtomicLong LJJIIZ = new AtomicLong();
    public final List<String> LJJIIZI = new ArrayList();
    public final Map<String, Boolean> LJJIJ = new ConcurrentHashMap();
    public final Map<String, Boolean> LJJIJIIJI = new ConcurrentHashMap();
    public long LJJIJIL = 0;
    public volatile boolean LJJIJL = false;
    public int LJJIJLIJ = 0;
    public String LJJJJ = "";
    public String LJJJJI = "";
    public final AtomicBoolean LJJJJJL = new AtomicBoolean(false);
    public boolean LJJJJL = false;
    public InterfaceC640360OxL LJJJJLL = null;
    public boolean LJJJJZ = true;
    public boolean LJJJLIIL = false;
    public IInputVideoStream LJJJLL = null;
    public boolean LJJJLZIJ = false;
    public Boolean LJJLI = Boolean.FALSE;
    public boolean LJJLIIIJJIZ = false;
    public Set<String> LJJLIIIJL = new HashSet();
    public final Map<String, HandlerThread> LJJLIIIJLJLI = new ConcurrentHashMap();
    public final Map<String, Handler> LJJLIIIJLLLLLLLZ = new ConcurrentHashMap();
    public boolean LJJLIIJ = false;
    public volatile C637090Os4 LJJLIL = null;
    public volatile boolean LJJLJ = false;
    public volatile int LJJLL = 0;

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJZL() {
        this.LJLIL = true;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJZI() {
        return this.LJJJJL;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final C641990Ozy LLI() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCRoomEx LLL() {
        return this.LJJZZI;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final C641020OyP getConfig() {
        return this.LJIIJJI;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCRoom getRtcRoom() {
        return this.LJJLIIIJILLIZJL;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final String getRtcRoomId() {
        return this.LJJLIIIJJI;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void stop() {
        stop(false);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJFF() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ok3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startPushData()");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,TimeStamp:");
                sb2.append(System.currentTimeMillis());
                c640610Oxk.LJI("startPushData", StringBuilderCache.release(sb2));
                C641090OyW c641090OyW = this.a;
                if (!c641090OyW.LJJIZ) {
                    AVLog.iow("ClientImpl", "client not joinChannel before startPushData!");
                    return;
                }
                if (c641090OyW.LJJJ) {
                    AVLog.iow("ClientImpl", "client already push data, need not call again");
                    return;
                }
                c641090OyW.LIZIZ.getClass();
                C641090OyW c641090OyW2 = this.a;
                if (c641090OyW2.LJIIJJI.LJIILLIIL && c641090OyW2.LJJJJZ) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("LiveRtcEngine.enableLocalAudio(");
                sb3.append(z);
                sb3.append(")");
                AVLog.iow("ClientImpl", StringBuilderCache.release(sb3));
                this.a.LLIIZ("location: startPushData", z);
                this.a.LJJJ = true;
            }
        });
    }

    public final boolean LJIJJ() {
        Client.ChorusRole chorusRole = this.LJLJJI;
        if (chorusRole != Client.ChorusRole.VICE_SINGER && chorusRole != Client.ChorusRole.SILENT_VICE_SINGER) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJILLIZJL() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Orp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("joinChannel()");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,TimeStamp:");
                sb2.append(System.currentTimeMillis());
                c640610Oxk.LJI("joinChannel", StringBuilderCache.release(sb2));
                C641090OyW c641090OyW = this.a;
                if (c641090OyW.LJJIZ) {
                    AVLog.iow("ClientImpl", "client already started, joinChannel again, why?");
                    return;
                }
                c641090OyW.LJJIZ = true;
                c641090OyW.LJJJLZIJ = false;
                C640670Oxq c640670Oxq = c641090OyW.LIZIZ;
                if (c640670Oxq != null) {
                    AVLog.iod("InteractEngineImpl", "joinChannel");
                    C639860OwX c639860OwX = c640670Oxq.LJII;
                    if (c639860OwX != null && !c639860OwX.h) {
                        LiveCore liveCore = c639860OwX.a;
                        if (liveCore != null) {
                            liveCore.addTextureFrameAvailableListener(c639860OwX);
                            c639860OwX.a.addAudioFrameAvailableListener(c639860OwX);
                        }
                        c639860OwX.h = true;
                    }
                }
                C640610Oxk c640610Oxk2 = this.a.LJII;
                c640610Oxk2.getClass();
                C640690Oxs.LJ(new RunnableC636930Oro(c640610Oxk2, System.currentTimeMillis()));
                this.a.LJIJJLI();
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJJIZ() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.a;
                if (c641090OyW.LJJLIIIJILLIZJL != null) {
                    c641090OyW.LJII.LJI("stopForwardStreamToRooms", "");
                    this.a.LJJLIIIJILLIZJL.stopForwardStreamToRooms();
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIJ() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                c640610Oxk.LJI("enableRtcPhoneListener", StringBuilderCache.release(sb));
                final C641990Ozy c641990Ozy = this.a.LIZLLL;
                ScheduledExecutorService scheduledExecutorService = c641990Ozy.LJFF;
                if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                    c641990Ozy.LJFF.execute(new Runnable() { // from class: X.0P0S
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TelephonyManager telephonyManager;
                            C641990Ozy c641990Ozy2 = c641990Ozy;
                            Context context = c641990Ozy2.LJIIL;
                            if (context != null && c641990Ozy2.LJIIJ != null && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                                C642770P2y c642770P2y = c641990Ozy.LJIIJ;
                                if (!HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                                    Object[] objArr = {c642770P2y, 32};
                                    if (!HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
                                        extraInfo.setHashTokenValue(-306223419);
                                        extraInfo.psm = 0;
                                        if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                                            return;
                                        }
                                    }
                                }
                                telephonyManager.listen(c642770P2y, 32);
                            }
                        }
                    });
                }
                C641090OyW c641090OyW = this.a;
                c641090OyW.LIZLLL.LJIIZILJ = c641090OyW.LJII;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJJLL() {
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP != null) {
            return c641020OyP.LIZIZ();
        }
        return false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final boolean LJJZZI() {
        C641990Ozy c641990Ozy = this.LIZLLL;
        if (c641990Ozy != null) {
            return c641990Ozy.LJIIJJI();
        }
        return false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIIIL() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                c640610Oxk.LJI("disableRtcPhoneListener", StringBuilderCache.release(sb));
                C641990Ozy c641990Ozy = this.a.LIZLLL;
                ScheduledExecutorService scheduledExecutorService = c641990Ozy.LJFF;
                if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                    c641990Ozy.LJFF.execute(new C0P0T(c641990Ozy));
                }
                this.a.LIZLLL.LJIIZILJ = null;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJLLL() {
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            return rTCRoomImpl.stopSubtitle();
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLJ() {
        C640690Oxs.LJFF(new RunnableC640810Oy4(this));
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFZ() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.a;
                if (c641090OyW.LJJLIIIJILLIZJL != null) {
                    c641090OyW.LJII.LJI("pauseForwardStreamToAllRooms", "");
                    this.a.LJJLIIIJILLIZJL.pauseForwardStreamToAllRooms();
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final NetworkTimeInfo LLIIIZ() {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy.getNetworkTimeInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIILZL() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C640920OyF c640920OyF;
                C641100OyX c641100OyX = this.a.LJIIL;
                if (c641100OyX != null && (c640920OyF = c641100OyX.LJIIJ) != null) {
                    c640920OyF.LIZ();
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILIL() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.a;
                if (c641090OyW.LJJLIIIJILLIZJL != null) {
                    c641090OyW.LJII.LJI("resumeForwardStreamToAllRooms", "");
                    this.a.LJJLIIIJILLIZJL.resumeForwardStreamToAllRooms();
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIZ() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oz7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJJZZI != null) {
                    AVLog.iod("ClientImpl", "unPublishExtRtcRoomAudioStream");
                    this.a.LJJZZI.unpublishStream(StreamIndex.STREAM_INDEX_3RD, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final ISimilaritySingScoringManager LLJJJJLIIL() {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy.getSimilaritySingScoringManager();
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void dispose() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispose ");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,TimeStamp:");
                sb2.append(System.currentTimeMillis());
                c640610Oxk.LJI("dispose", StringBuilderCache.release(sb2));
                C641090OyW c641090OyW = this.a;
                C640670Oxq c640670Oxq = c641090OyW.LIZIZ;
                synchronized (c640670Oxq.LJIIIIZZ) {
                    ArrayList<Client> arrayList = c640670Oxq.LJIIIIZZ;
                    if (arrayList != null && !arrayList.isEmpty()) {
                        boolean zRemove = c640670Oxq.LJIIIIZZ.remove(c641090OyW);
                        if (zRemove) {
                            C641090OyW c641090OyW2 = this.a;
                            c641090OyW2.LJIIIZ = true;
                            c641090OyW2.LJIIJ = true;
                            c641090OyW2.LJJJ = false;
                            AVLog.debugTrace(new Object[0]);
                            C641090OyW c641090OyW3 = this.a;
                            c641090OyW3.LJJIL = null;
                            IWTNStream iWTNStream = c641090OyW3.LJJZZIII;
                            if (iWTNStream != null) {
                                iWTNStream.setWTNStreamEventHandler(null);
                            }
                            this.a.LJII = new C640610Oxk(new C641780Ozd(), new C641020OyP(), null);
                            C641090OyW c641090OyW4 = this.a;
                            c641090OyW4.LJJIFFI = null;
                            c641090OyW4.LLF = null;
                            c641090OyW4.LLD = null;
                            if (c641090OyW4.LJIIJJI.LJIIJJI == Config.Character.GUEST) {
                                c641090OyW4.LIZIZ.LIZIZ();
                            }
                            C641990Ozy c641990Ozy = this.a.LIZLLL;
                            if (c641990Ozy != null) {
                                RTCRoomImpl rTCRoomImpl = c641990Ozy.LJIJ;
                                if (rTCRoomImpl != null) {
                                    rTCRoomImpl.destroy();
                                    c641990Ozy.LJIJ = null;
                                }
                                this.a.LJJLIIIJILLIZJL = null;
                            }
                        }
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final RTCEngine getRtcEngine() {
        C641990Ozy c641990Ozy = this.LIZLLL;
        if (c641990Ozy != null) {
            return c641990Ozy.LJIIIIZZ();
        }
        return null;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void pause() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ok0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pause ");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,TimeStamp:");
                sb2.append(System.currentTimeMillis());
                c640610Oxk.LJI("pause", StringBuilderCache.release(sb2));
                this.a.LJJJJZ = false;
                AVLog.debugTrace(new Object[0]);
                C641090OyW c641090OyW = this.a;
                if (!c641090OyW.LJIIJJI.LJIILL) {
                    c641090OyW.LLIIZ("location: pause", false);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void resume() {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ok1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" resume ");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.a.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,TimeStamp:");
                sb2.append(System.currentTimeMillis());
                c640610Oxk.LJI("resume", StringBuilderCache.release(sb2));
                this.a.LJJJJZ = true;
                AVLog.debugTrace(new Object[0]);
                C641090OyW c641090OyW = this.a;
                if (!c641090OyW.LJIIJJI.LJIILL) {
                    c641090OyW.LLIIZ("location: resume", true);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void start() {
        C640690Oxs.LJFF(new RunnableC640800Oy3(this));
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int stopNetworkDetection() {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy.stopNetworkDetection();
        }
        return 0;
    }

    public final void LJIILJJIL() {
        this.LJJJLZIJ = true;
        LiveCore liveCoreLIZ = this.LIZ.LIZ();
        if (liveCoreLIZ == null) {
            return;
        }
        liveCoreLIZ.addSeiField("app_data", null, -1);
        liveCoreLIZ.addSeiField("canvas", null, -1);
        liveCoreLIZ.addSeiField("source", null, -1);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJLJLI() {
        this.LJII.LJI("removeAllWaterMarks", "");
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Client.RTCWaterMarkRegion> map = this.a.LJJLIIIIJ;
                if (map != null) {
                    ((HashMap) map).clear();
                    this.a.LJJIJIIJI(true, true);
                }
            }
        });
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJLLLLLLLZ() {
        this.LJII.LJI("composeCurrentWaterMarks", "");
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.a;
                if (c641090OyW.LJJLIIIIJ != null) {
                    c641090OyW.LJJIJIIJI(true, true);
                }
            }
        });
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJZ() {
        AVLog.iod("ClientImpl", "multi_chorus_livelink stopChorusCacheSync ");
        this.LJII.LJI("stopChorusCacheSync", "");
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C641090OyW c641090OyW = this.a;
                    c641090OyW.LJJLIIJ = false;
                    c641090OyW.LIZJ.stopChorusCacheSync();
                    Set<String> set = this.a.LJJLIIIJL;
                    if (set != null && ((HashSet) set).size() > 0) {
                        Iterator it = ((HashSet) this.a.LJJLIIIJL).iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (((ConcurrentHashMap) this.a.LJIJJ).containsKey(str)) {
                                RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.a.LJJLIIIJJI, str, StreamIndex.STREAM_INDEX_MAIN);
                                RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
                                C641090OyW c641090OyW2 = this.a;
                                remoteVideoSinkConfig.pixelFormat = c641090OyW2.LJJZ;
                                c641090OyW2.LIZJ.setRemoteVideoSink(remoteStreamKey, (IVideoSink) ((ConcurrentHashMap) c641090OyW2.LJIJJ).get(str), remoteVideoSinkConfig);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("multi_chorus_livelink setRemoteVideoSink to origin, interactId: ");
                                sb.append(str);
                                AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                            }
                        }
                        ((HashSet) this.a.LJJLIIIJL).clear();
                    }
                    if (((ConcurrentHashMap) this.a.LJJLIIIJLJLI).size() > 10) {
                        C641090OyW c641090OyW3 = this.a;
                        c641090OyW3.getClass();
                        C640690Oxs.LJFF(new RunnableC435760Gw7(c641090OyW3));
                    }
                }
            });
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLL() {
        if (this.LJI == Client.RtcBusinessType.PK_CLOUD_GAME) {
            this.LJLILLLLZI = false;
        }
        this.LJI = null;
        this.LJL = false;
        this.LJLI = false;
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oz0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomEx rTCRoomEx = this.a.LJJZZI;
                if (rTCRoomEx == null) {
                    return;
                }
                rTCRoomEx.leaveRoom();
                this.a.LJJZZI.destroy();
                C641090OyW c641090OyW = this.a;
                c641090OyW.LJJZZI = null;
                ((ArrayList) c641090OyW.LJLIIIL).clear();
                C641090OyW c641090OyW2 = this.a;
                c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 1002, 0L, new Object[0]);
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLLILLLL() {
        this.LJII.LJI("stopChorus", "");
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OyA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C641090OyW c641090OyW = this.a;
                    C641020OyP c641020OyP = c641090OyW.LJIIJJI;
                    c641020OyP.LJJJIL = Config.ChorusCharacter.NO_USE;
                    if (c641020OyP.LJJJJ) {
                        c641090OyW.LJJZ();
                    } else {
                        c641090OyW.LJJJLIIL = false;
                        c641090OyW.LJJIJIIJI(true, true);
                    }
                }
            });
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLD() {
        if (this.LJLL == -1) {
            return;
        }
        this.LJLL = -1;
        this.LJII.LJI("disableAudioAEDReport", "");
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngine rtcEngine = this.a.getRtcEngine();
                if (rtcEngine != null) {
                    rtcEngine.enableAudioAEDReport(-1);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIIL() {
        if (this.LJLJLLL == -1) {
            return;
        }
        this.LJLJLLL = -1;
        this.LJII.LJI("disableAudioAVDReport", "");
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngine rtcEngine = this.a.getRtcEngine();
                if (rtcEngine != null) {
                    rtcEngine.enableAudioVADReport(-1);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void disableRemoteOrientation() {
        this.LJII.LJI("disableRemoteOrientation", "start");
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.a.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    ISpatialAudio spatialAudio = rTCRoomImpl.getSpatialAudio();
                    if (spatialAudio != null) {
                        spatialAudio.disableRemoteOrientation();
                    } else {
                        AVLog.iow("ClientImpl", "getSpatialAudio return null");
                    }
                }
            }
        });
    }

    public static void LJ() {
        PrivacyCertManager.CertUnit certUnitPopCert = PrivacyCertManager.getInstance().popCert(1);
        if (certUnitPopCert == null) {
            return;
        }
        try {
            certUnitPopCert.check();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "chaucapcer", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "ClientImpl", O.C("Method \"", certUnitPopCert.methodName, "\" check audio cert failed."), e);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZLLL() {
        AVLog.debugTrace(new Object[0]);
        boolean zLJJIJIIJI = LJJIJIIJI(true, false);
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(" mixStreamDone: ");
        sb.append(zLJJIJIIJI);
        c640610Oxk.LJI("invalidateSei", StringBuilderCache.release(sb));
    }

    public final void LJIL() {
        if (this.LJJLL < this.LJJLJLI) {
            this.LJJLL++;
            return;
        }
        this.LJJLL = 0;
        C640610Oxk c640610Oxk = this.LJII;
        if (c640610Oxk == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        c640610Oxk.LJI("pushCustomExternalVideoFrame", StringBuilderCache.release(sb));
    }

    public final void LJJIIJ() {
        if (this.LJJIFFI == null && !this.LJJII) {
            this.LIZJ.disableAudioFrameCallback(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD);
            this.LIZJ.registerAudioFrameObserver(null);
        } else {
            this.LIZJ.enableAudioFrameCallback(AudioFrameCallbackMethod.AUDIO_FRAME_CALLBACK_RECORD, new AudioFormat(AudioSampleRate.fromId(this.LJJIII), AudioChannel.fromId(this.LJJIIJ)));
            this.LIZJ.registerAudioFrameObserver(this.LJLLL);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final InterfaceC644820PAv LLJJJJJIL() {
        if (this.LJJLIL == null) {
            synchronized (C637090Os4.class) {
                if (this.LJJLIL == null) {
                    this.LJJLIL = new C637090Os4();
                    this.LJJLIL.LIZLLL = this.LJII;
                    this.LJJLIL.LJ = this.LJJLJLI;
                }
            }
        }
        return this.LJJLIL;
    }

    public final synchronized void LJIILIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current video sink wrappers count:");
        sb.append(((ConcurrentHashMap) this.LJIJJ).size());
        sb.append(",[");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        for (C640280OxD c640280OxD : ((ConcurrentHashMap) this.LJIJJ).values()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("release ");
            sb2.append(c640280OxD);
            AVLog.iow("ClientImpl", StringBuilderCache.release(sb2));
            c640280OxD.LIZIZ();
        }
        ((ConcurrentHashMap) this.LJIJJ).clear();
    }

    public final JSONObject LJIIZILJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : ((ConcurrentHashMap) this.LJIJJ).entrySet()) {
                jSONObject2.put("Height", ((C640280OxD) entry.getValue()).f1941m);
                jSONObject2.put("Width", ((C640280OxD) entry.getValue()).l);
                jSONObject.put((String) entry.getKey(), jSONObject2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "grtdow1res10", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLIZIL() throws JSONException {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isRealtimeChorusScene: ");
        sb.append(this.LJLIL);
        c640610Oxk.LJI("stopRealTimeChorus", StringBuilderCache.release(sb));
        if (!this.LJLIL) {
            return;
        }
        if (this.LJLJJI == Client.ChorusRole.LEADER_SINGER || LJIJJ() || this.LJIIJJI.LJIIJJI == Config.Character.ANCHOR) {
            LJLL();
            LLIZ();
            LJJIJ(this.LJLIIL, true, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
        }
        this.LJLJJI = Client.ChorusRole.UNKNOWN;
        LLILLL(false);
        C640690Oxs.LJFF(new RunnableC641290Oyq(this, false));
        LJJIIZI(false);
        LJJIJIIJIL(false);
        LJLLLL(this.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
        C641100OyX c641100OyX = this.LJIIL;
        if (c641100OyX != null) {
            c641100OyX.LJJIII = false;
        }
        this.LJLIL = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    @Override // com.bytedance.android.livelinksdk.Client
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject getDebugInfo() throws org.json.JSONException {
        /*
            r6 = this;
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            X.0OyP r0 = r6.LJIIJJI
            if (r0 == 0) goto L20
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r1 = r0.LJJIJIIJI     // Catch: org.json.JSONException -> L3e
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r0 = com.bytedance.android.livelinksdk.model.Config.MixStreamType.NONE     // Catch: org.json.JSONException -> L3e
            if (r1 == r0) goto L20
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r0 = com.bytedance.android.livelinksdk.model.Config.MixStreamType.SERVER_MIX     // Catch: org.json.JSONException -> L3e
            if (r1 != r0) goto L16
            java.lang.String r1 = "server_mix"
            goto L22
        L16:
            com.bytedance.android.livelinksdk.model.Config$MixStreamType r0 = com.bytedance.android.livelinksdk.model.Config.MixStreamType.CLIENT_MIX     // Catch: org.json.JSONException -> L3e
            if (r1 != r0) goto L1d
            java.lang.String r1 = "client_mix"
            goto L22
        L1d:
            java.lang.String r1 = "rtc_client_mix"
            goto L22
        L20:
            java.lang.String r1 = "none"
        L22:
            java.lang.String r0 = "MixStreamType"
            r5.put(r0, r1)     // Catch: org.json.JSONException -> L3e
            java.lang.String r1 = "RtcDownResolution"
            org.json.JSONObject r0 = r6.LJIIZILJ()     // Catch: org.json.JSONException -> L3e
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L3e
            java.lang.String r1 = "PreviewResolution"
            org.json.JSONObject r0 = r6.LJJLIIIJ     // Catch: org.json.JSONException -> L3e
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L3e
            java.lang.String r1 = "ClientAddition"
            r0 = 0
            r5.put(r1, r0)     // Catch: org.json.JSONException -> L3e
            return r5
        L3e:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.liv6.cli1"
            java.lang.String r0 = "gdei"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641090OyW.getDebugInfo():org.json.JSONObject");
    }

    public final void LJIILL() {
        InterfaceC639960Owh interfaceC639960Owh = this.LJIILLIIL;
        if (interfaceC639960Owh != null && this.LJIJ != null) {
            int iLIZJ = ((C639940Owf) interfaceC639960Owh).LIZJ();
            ((C639940Owf) this.LJIILLIIL).LIZIZ();
            InterfaceC639970Owi interfaceC639970Owi = this.LJIJ;
            int i = ((C639930Owe) interfaceC639970Owi).LIZJ;
            interfaceC639970Owi.getClass();
            if (iLIZJ != i) {
                InterfaceC316300CLh interfaceC316300CLh = this.LJJJZ;
                if (interfaceC316300CLh != null) {
                    interfaceC316300CLh.LJJZ(this, -1, 0L, new Exception("External AudioClient and AudioSink should have same sample rate."));
                    return;
                }
                return;
            }
            AVLog.iow("ClientImpl", "LiveRtcEngine.setExternalAudioSource(true) and LiveRtcEngine.setExternalAudioSink(true)");
            this.LIZJ.setAudioRenderType(AudioRenderType.AUDIO_RENDER_TYPE_EXTERNAL);
            this.LIZJ.setAudioSourceType(AudioSourceType.AUDIO_SOURCE_TYPE_EXTERNAL);
            C639940Owf c639940Owf = (C639940Owf) this.LJIILLIIL;
            c639940Owf.getClass();
            AVLog.d("InteractAudioClientFactory", "Create audio client ");
            C640040Owp c640040Owp = new C640040Owp(c639940Owf.LIZIZ, c639940Owf.LIZJ);
            C639860OwX c639860OwX = c639940Owf.LIZ;
            synchronized (c639860OwX.j) {
                if (!((ArrayList) c639860OwX.l).contains(c640040Owp)) {
                    ((ArrayList) c639860OwX.l).add(c640040Owp);
                }
            }
            this.LJJ = c640040Owp;
            c640040Owp.a = this.LLF;
            this.LJJI = new C640000Owl(this.LJIJ, this.LIZLLL);
            return;
        }
        AVLog.iow("ClientImpl", "LiveRtcEngine.setExternalAudioSource(false) and LiveRtcEngine.setExternalAudioSink(false)");
        this.LIZJ.setAudioRenderType(AudioRenderType.AUDIO_RENDER_TYPE_INTERNAL);
        this.LIZJ.setAudioSourceType(AudioSourceType.AUDIO_SOURCE_TYPE_INTERNAL);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C641740OzZ> LJIILLIIL() {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641090OyW.LJIILLIIL():java.util.List");
    }

    public final void LJIJJLI() throws JSONException {
        int i;
        VideoEncoderConfig videoEncoderConfig;
        InterfaceC316300CLh interfaceC316300CLh;
        int videoEncoderConfig2;
        MuteState muteState;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "c.b.a.liv6.cli1";
        C640610Oxk c640610Oxk = this.LJII;
        String sDKVersion = RTCEngine.getSDKVersion();
        String sDKVersion2 = RTCEngine.getSDKVersion();
        String version = LiveCore.getVersion();
        c640610Oxk.LIZLLL = sDKVersion;
        c640610Oxk.LJFF = sDKVersion2;
        c640610Oxk.LJ = version;
        if (this.LJIIJJI.LJJIJLIJ) {
            this.LIZJ.setAudioRoute(AudioRoute.AUDIO_ROUTE_SPEAKERPHONE);
        }
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.setUserVisibility(this.LJIIJJI.LJJJJIZL);
        }
        C641020OyP c641020OyP = this.LJIIJJI;
        int i2 = c641020OyP.LJJ;
        if (i2 > 0) {
            this.LIZJ.enableAudioPropertiesReport(new AudioPropertiesConfig(i2, false, c641020OyP.LJJI));
        }
        this.LJJII = this.LJIIJJI.LJIJJ;
        LJIILL();
        LJJIIJ();
        LLIIZ("location: joinChannelInternal", false);
        if (this.LIZLLL != null) {
            C640610Oxk c640610Oxk2 = this.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteState:");
            MuteState muteState2 = MuteState.MUTE_STATE_OFF;
            sb.append(muteState2);
            c640610Oxk2.LJIILJJIL("muteLocalAudio", StringBuilderCache.release(sb), "location: joinChannelInternal");
            if (Boolean.valueOf(this.LJIIJJI.LJJJJL).booleanValue()) {
                this.LIZLLL.LJIILJJIL(muteState2);
            }
            if (this.LJIIJJI.LJJJJJ) {
                C640610Oxk c640610Oxk3 = this.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("muteState:");
                if (this.LJIJJLI) {
                    muteState = muteState2;
                } else {
                    muteState = MuteState.MUTE_STATE_ON;
                }
                sb2.append(muteState);
                c640610Oxk3.LJIILJJIL("muteAllRemoteAudio", StringBuilderCache.release(sb2), "location: joinChannelInternal");
                C641990Ozy c641990Ozy = this.LIZLLL;
                if (!this.LJIJJLI) {
                    muteState2 = MuteState.MUTE_STATE_ON;
                }
                c641990Ozy.LJIILIIL(muteState2);
            }
        }
        boolean z = true;
        if (this.LJIIJJI.LJIIJ == Config.Type.VIDEO) {
            if (this.LJIILL != null) {
                if (this.LJJJJL) {
                    this.LJII.LJIILJJIL("unpublishStream", "mediaType: video", "location: joinChannelInternal");
                    RTCRoomImpl rTCRoomImpl2 = this.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl2 != null) {
                        rTCRoomImpl2.publishStreamVideo(false);
                    }
                } else {
                    this.LJII.LJIILJJIL("publishStream", "mediaType: video", "location: joinChannelInternal");
                    RTCRoomImpl rTCRoomImpl3 = this.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl3 != null) {
                        rTCRoomImpl3.publishStreamVideo(true);
                    }
                }
                this.LJII.LJIILJJIL("resumeAllSubscribedStream", "mediaType: video", "location: joinChannelInternal");
                RTCRoomImpl rTCRoomImpl4 = this.LJJLIIIJILLIZJL;
                if (rTCRoomImpl4 != null && this.LJIIJJI.LJJJJJL) {
                    rTCRoomImpl4.resumeAllSubscribedStreamVideo();
                }
                this.LIZJ.setVideoSourceType(StreamIndex.STREAM_INDEX_MAIN, VideoSourceType.VIDEO_SOURCE_TYPE_EXTERNAL);
                C640090Owu c640090OwuLIZ = ((C639830OwU) this.LJIILL).LIZ();
                this.LJIJI = c640090OwuLIZ;
                c640090OwuLIZ.b = this.LLD;
                c640090OwuLIZ.c = false;
            } else {
                throw new AndroidRuntimeException("External video capturer should be set.");
            }
        }
        if (this.LJIIJJI != null && LJJLL()) {
            i = 1;
        } else {
            i = 0;
        }
        LJJI(this.LIZLLL.LIZLLL(new C0CUK(i)));
        C640880OyB c640880OyB = this.LJIIJJI.LJIILIIL;
        VideoEncoderConfig videoEncoderConfig3 = new VideoEncoderConfig(c640880OyB.LIZ, c640880OyB.LIZIZ, c640880OyB.LJ, c640880OyB.LJFF, 0);
        C641990Ozy c641990Ozy2 = this.LIZLLL;
        if (c641990Ozy2.LIZ == 0 && (videoEncoderConfig2 = c641990Ozy2.LJIILL.setVideoEncoderConfig(videoEncoderConfig3)) < 0) {
            InterfaceC316300CLh interfaceC316300CLh2 = this.LJJJZ;
            if (interfaceC316300CLh2 != null) {
                interfaceC316300CLh2.LJJZ(this, -1, videoEncoderConfig2, new Exception("setVideoResolution failed"));
                return;
            }
            return;
        }
        C0P00 c0p00 = this.LIZLLL.LJIILIIL;
        if (c0p00.LIZLLL != 0) {
            videoEncoderConfig = c0p00.LJ;
        } else {
            videoEncoderConfig = c0p00.LJ;
        }
        if (videoEncoderConfig != null && videoEncoderConfig.width > 0 && videoEncoderConfig.height > 0) {
            int i3 = videoEncoderConfig.frameRate;
            if (i3 <= 0) {
                i3 = c640880OyB.LJ;
            }
            int i4 = videoEncoderConfig.maxBitrate;
            if (i4 <= 0) {
                i4 = c640880OyB.LJFF;
            }
            this.LJIIJJI.LJIIJ(new C640880OyB(videoEncoderConfig.width, videoEncoderConfig.height, i3, i4));
        }
        String str = this.LJ.LIZLLL;
        if ((str == null || str.equals("0")) && (interfaceC316300CLh = this.LJJJZ) != null) {
            interfaceC316300CLh.LJJZ(this, -1, 0L, new Exception("channel name illegal"));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.LJIILLIIL == null) {
                z = false;
            }
            jSONObject.put("external_audio", z);
            if (!this.LJIIJJI.LJIILLIIL) {
                jSONObject.put("enable_local_audio", false);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "jocha2int1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("linker_session_id", this.LJIIJJI.LJJJJZ);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jocha2int1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        int iLJIIL = this.LIZLLL.LJIIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.LJII.LJIIJJI(iLJIIL, this.LJ.LIZ, this.LIZLLL.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (iLJIIL < 0) {
            AVLog.iow("ClientImpl", "joinChannel() failed= code:" + iLJIIL);
            InterfaceC316300CLh interfaceC316300CLh3 = this.LJJJZ;
            if (interfaceC316300CLh3 != null) {
                interfaceC316300CLh3.LJJZ(this, -1, iLJIIL, new Exception("joinChannel failed"));
            }
        }
    }

    public final void LJJIIJZLJL() throws JSONException {
        boolean z;
        int i;
        VideoEncoderConfig videoEncoderConfig;
        InterfaceC316300CLh interfaceC316300CLh;
        InterfaceC316300CLh interfaceC316300CLh2;
        boolean z2;
        int videoEncoderConfig2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "c.b.a.liv6.cli1";
        this.LJIILJJIL = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start() ");
        sb.append(this);
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.LJII;
        String sDKVersion = RTCEngine.getSDKVersion();
        String sDKVersion2 = RTCEngine.getSDKVersion();
        String version = LiveCore.getVersion();
        c640610Oxk.LIZLLL = sDKVersion;
        c640610Oxk.LJFF = sDKVersion2;
        c640610Oxk.LJ = version;
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.setUserVisibility(true);
        }
        C641020OyP c641020OyP = this.LJIIJJI;
        int i2 = c641020OyP.LJJ;
        if (i2 > 0) {
            this.LIZJ.enableAudioPropertiesReport(new AudioPropertiesConfig(i2, false, c641020OyP.LJJI));
        }
        this.LJJII = this.LJIIJJI.LJIJJ;
        LJIILL();
        LJJIIJ();
        if (this.LJIIJJI.LJIILLIIL && this.LJJJJZ) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveRtcEngine.enableLocalAudio(");
        sb2.append(z);
        sb2.append(")");
        AVLog.iow("ClientImpl", StringBuilderCache.release(sb2));
        LLIIZ("location: startInternal", z);
        if (this.LIZLLL != null) {
            C640610Oxk c640610Oxk2 = this.LJII;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("muteState:");
            MuteState muteState = MuteState.MUTE_STATE_OFF;
            sb3.append(muteState);
            c640610Oxk2.LJIILJJIL("muteLocalAudio", StringBuilderCache.release(sb3), "location: startInternal");
            this.LIZLLL.LJIILJJIL(muteState);
            C640610Oxk c640610Oxk3 = this.LJII;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("muteState:");
            sb4.append(muteState);
            c640610Oxk3.LJIILJJIL("muteAllRemoteAudio", StringBuilderCache.release(sb4), "location: startInternal");
            this.LIZLLL.LJIILIIL(muteState);
        }
        if (this.LJIIJJI.LJIIJ == Config.Type.VIDEO) {
            if (this.LJIILL != null) {
                if (this.LJJJJL) {
                    this.LJII.LJIILJJIL("unpublishStream", "mediaType: video", "location: startInternal");
                    RTCRoomImpl rTCRoomImpl2 = this.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl2 != null) {
                        rTCRoomImpl2.publishStreamVideo(false);
                    }
                } else {
                    this.LJII.LJIILJJIL("publishStream", "mediaType: video", "location: startInternal");
                    RTCRoomImpl rTCRoomImpl3 = this.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl3 != null) {
                        rTCRoomImpl3.publishStreamVideo(true);
                    }
                }
                this.LJII.LJIILJJIL("resumeAllSubscribedStream", "mediaType: video", "location: startInternal");
                RTCRoomImpl rTCRoomImpl4 = this.LJJLIIIJILLIZJL;
                if (rTCRoomImpl4 != null) {
                    rTCRoomImpl4.resumeAllSubscribedStreamVideo();
                }
                this.LIZJ.setVideoSourceType(StreamIndex.STREAM_INDEX_MAIN, VideoSourceType.VIDEO_SOURCE_TYPE_EXTERNAL);
                C640090Owu c640090OwuLIZ = ((C639830OwU) this.LJIILL).LIZ();
                this.LJIJI = c640090OwuLIZ;
                c640090OwuLIZ.b = this.LLD;
                c640090OwuLIZ.c = false;
            } else {
                throw new AndroidRuntimeException("External video capturer should be set.");
            }
        } else {
            AVLog.iow("ClientImpl", "LiveRtcEngine.enableLocalVideo(false)");
        }
        if (this.LJIIJJI != null && LJJLL()) {
            i = 1;
        } else {
            i = 0;
        }
        LJJI(this.LIZLLL.LIZLLL(new C0CUK(i)));
        C640880OyB c640880OyB = this.LJIIJJI.LJIILIIL;
        VideoEncoderConfig videoEncoderConfig3 = new VideoEncoderConfig(c640880OyB.LIZ, c640880OyB.LIZIZ, c640880OyB.LJ, c640880OyB.LJFF, 0);
        C641990Ozy c641990Ozy = this.LIZLLL;
        if (c641990Ozy.LIZ == 0 && (videoEncoderConfig2 = c641990Ozy.LJIILL.setVideoEncoderConfig(videoEncoderConfig3)) < 0) {
            InterfaceC316300CLh interfaceC316300CLh3 = this.LJJJZ;
            if (interfaceC316300CLh3 != null) {
                interfaceC316300CLh3.LJJZ(this, -1, videoEncoderConfig2, new Exception("setVideoResolution failed"));
                return;
            }
            return;
        }
        C0P00 c0p00 = this.LIZLLL.LJIILIIL;
        if (c0p00.LIZLLL != 0) {
            videoEncoderConfig = c0p00.LJ;
        } else {
            videoEncoderConfig = c0p00.LJ;
        }
        if (videoEncoderConfig != null && videoEncoderConfig.width > 0 && videoEncoderConfig.height > 0) {
            int i3 = videoEncoderConfig.frameRate;
            if (i3 <= 0) {
                i3 = c640880OyB.LJ;
            }
            int i4 = videoEncoderConfig.maxBitrate;
            if (i4 <= 0) {
                i4 = c640880OyB.LJFF;
            }
            this.LJIIJJI.LJIIJ(new C640880OyB(videoEncoderConfig.width, videoEncoderConfig.height, i3, i4));
        }
        this.LJII.LJIILIIL();
        String str = this.LJ.LIZLLL;
        if ((str == null || str.equals("0")) && (interfaceC316300CLh = this.LJJJZ) != null) {
            interfaceC316300CLh.LJJZ(this, -1, 0L, new Exception("channel name illegal"));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (this.LJIILLIIL != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            jSONObject.put("external_audio", z2);
            if (!z) {
                jSONObject.put("enable_local_audio", false);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "stint1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("linker_session_id", this.LJIIJJI.LJJJJZ);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "stint1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        int iLJIIL = this.LIZLLL.LJIIL(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        this.LJII.LJIIJJI(iLJIIL, this.LJ.LIZ, this.LIZLLL.LJI(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (iLJIIL < 0 && (interfaceC316300CLh2 = this.LJJJZ) != null) {
            interfaceC316300CLh2.LJJZ(this, -1, iLJIIL, new Exception("joinChannel failed"));
        }
        C641020OyP c641020OyP2 = this.LJIIJJI;
        if (c641020OyP2.LJJLIIIJL) {
            this.LJJJJJ = true;
            if (c641020OyP2.LJJIJIIJI != Config.MixStreamType.RTC_CLIENT_MIX) {
                this.LJIIL.LIZJ();
            }
        } else {
            this.LJIIL.LIZJ();
        }
        InterfaceC640760Oxz interfaceC640760Oxz = this.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZIZ();
        }
        this.LJJJ = true;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLII(boolean z) {
        this.LJJLI = Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIIILZ(boolean z) {
        this.LJIIJJI.LJJIZ = z;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJJJ(List<C641940Ozt> list) {
        LJLLL(list, "");
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFF(boolean z) {
        this.LJLIL = z;
        this.LJIIL.LJJIII = z;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIIII(List<C641940Ozt> list) {
        LLIIIJ(list, "");
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLILZ(JSONObject jSONObject) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            rTCEngineProxy.setRuntimeParameters(jSONObject);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZ(final String str) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(str);
                C640610Oxk c640610Oxk = this.b.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", message ");
                sb.append(str);
                c640610Oxk.LJI("sendRoomMessage", StringBuilderCache.release(sb));
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    rTCRoomImpl.sendRoomMessage(str);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJII(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oz3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.b;
                c641090OyW.LJJJJL = z;
                C640610Oxk c640610Oxk = c641090OyW.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mute ");
                sb.append(z);
                c640610Oxk.LJI("muteLocalVideoStream", StringBuilderCache.release(sb));
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    if (z) {
                        rTCRoomImpl.publishStreamVideo(false);
                    } else {
                        rTCRoomImpl.publishStreamVideo(true);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIIIZZ(final String str) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AVLog.debugTrace(str);
                C640610Oxk c640610Oxk = this.b.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", config ");
                sb.append(str);
                c640610Oxk.LJI("updateRtcExtInfo", StringBuilderCache.release(sb));
                C641090OyW c641090OyW = this.b;
                C641020OyP c641020OyP = c641090OyW.LJIIJJI;
                String str2 = str;
                c641020OyP.LIZLLL = str2;
                C641990Ozy c641990Ozy = c641090OyW.LIZLLL;
                c641990Ozy.getClass();
                if (str2 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        String strOptString = jSONObject.optString("rtc_business_id");
                        if (strOptString != null && !strOptString.isEmpty()) {
                            c641990Ozy.LJ.LJIIIZ = strOptString;
                            c641990Ozy.LJIILL.setBusinessId(strOptString);
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("rtc.scene_tag", strOptString);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.livertc.RTCEngineWrapper", "updateRtcExtInfo", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            c641990Ozy.LJIILL.setRuntimeParameters(jSONObject2);
                        }
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_video_param");
                        if (jSONObjectOptJSONObject != null) {
                            C0P00 c0p00 = c641990Ozy.LJIILIIL;
                            if (c0p00 != null) {
                                c0p00.LIZ(jSONObjectOptJSONObject);
                                C0P00 c0p002 = c641990Ozy.LJIILIIL;
                                c641990Ozy.LIZ = c0p002.LIZLLL;
                                c641990Ozy.LIZIZ = c0p002.LJ;
                            }
                            c641990Ozy.LIZJ();
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.liv6.livertc.RTCEngineWrapper", "updateRtcExtInfo", "org/json/JSONException", ProfileManager.VERSION);
                        LogUtil.e("LiveRtcEngine", "update rtc info happen exception rtcExtInfo:".concat(str2), e2);
                    }
                }
                C641090OyW c641090OyW2 = this.b;
                c641090OyW2.LJ = c641090OyW2.LIZLLL.LJIIIZ();
                C641090OyW c641090OyW3 = this.b;
                c641090OyW3.LJJI(c641090OyW3.LJ.LJIIIZ);
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIJ(final Config.InteractMode interactMode) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJIIJJI.LJIILJJIL = interactMode;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIL(SubtitleConfig subtitleConfig) {
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            return rTCRoomImpl.startSubtitle(subtitleConfig);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLI(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C641090OyW c641090OyW = this.b;
                final boolean z2 = z;
                if (c641090OyW.LIZ != null) {
                    C640690Oxs.LJFF(new Runnable() { // from class: X.0OyQ
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean b = true;

                        @Override // java.lang.Runnable
                        public final void run() {
                            MuteState muteState;
                            MuteState muteState2;
                            MuteState muteState3;
                            MuteState muteState4;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("enableAllRemoteRender, canRender: ");
                            sb.append(z2);
                            sb.append(", enableAllSubscribeRemoteVideo: ");
                            sb.append(this.b);
                            sb.append(this);
                            AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                            C640610Oxk c640610Oxk = c641090OyW.LJII;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("canRender: ");
                            sb2.append(z2);
                            sb2.append(" , enableAllSubscribeRemoteVideo: ");
                            sb2.append(this.b);
                            sb2.append(this);
                            sb2.append(" ,TimeStamp:");
                            sb2.append(System.currentTimeMillis());
                            c640610Oxk.LJI("enableAllRemoteRender", StringBuilderCache.release(sb2));
                            if (this.b) {
                                C641090OyW c641090OyW2 = c641090OyW;
                                c641090OyW2.LJIJJLI = z2;
                                for (C640280OxD c640280OxD : ((ConcurrentHashMap) c641090OyW2.LJIJJ).values()) {
                                    boolean z3 = z2;
                                    c640280OxD.f = z3;
                                    C639910Owc c639910Owc = c640280OxD.g;
                                    if (c639910Owc != null) {
                                        c639910Owc.LJ(z3);
                                    }
                                    c640280OxD.d = true;
                                    c640280OxD.r = true;
                                }
                                C641090OyW c641090OyW3 = c641090OyW;
                                if (c641090OyW3.LIZLLL != null) {
                                    C640610Oxk c640610Oxk2 = c641090OyW3.LJII;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("muteState:");
                                    if (z2) {
                                        muteState3 = MuteState.MUTE_STATE_OFF;
                                    } else {
                                        muteState3 = MuteState.MUTE_STATE_ON;
                                    }
                                    sb3.append(muteState3);
                                    c640610Oxk2.LJIILJJIL("muteAllRemoteAudio", StringBuilderCache.release(sb3), "location:enableAllRemoteRender");
                                    C641990Ozy c641990Ozy = c641090OyW.LIZLLL;
                                    if (z2) {
                                        muteState4 = MuteState.MUTE_STATE_OFF;
                                    } else {
                                        muteState4 = MuteState.MUTE_STATE_ON;
                                    }
                                    c641990Ozy.LJIILIIL(muteState4);
                                    return;
                                }
                                return;
                            }
                            C641090OyW c641090OyW4 = c641090OyW;
                            c641090OyW4.LJIJJLI = z2;
                            for (C640280OxD c640280OxD2 : ((ConcurrentHashMap) c641090OyW4.LJIJJ).values()) {
                                boolean z4 = z2;
                                c640280OxD2.f = z4;
                                C639910Owc c639910Owc2 = c640280OxD2.g;
                                if (c639910Owc2 != null) {
                                    c639910Owc2.LJ(z4);
                                }
                                c640280OxD2.d = true;
                                c640280OxD2.r = true;
                            }
                            C641090OyW c641090OyW5 = c641090OyW;
                            if (c641090OyW5.LIZLLL != null) {
                                C640610Oxk c640610Oxk3 = c641090OyW5.LJII;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("muteState:");
                                if (z2) {
                                    muteState = MuteState.MUTE_STATE_OFF;
                                } else {
                                    muteState = MuteState.MUTE_STATE_ON;
                                }
                                sb4.append(muteState);
                                c640610Oxk3.LJIILJJIL("muteAllRemoteAudio", StringBuilderCache.release(sb4), "location:enableAllRemoteRender");
                                C641990Ozy c641990Ozy2 = c641090OyW.LIZLLL;
                                if (z2) {
                                    muteState2 = MuteState.MUTE_STATE_OFF;
                                } else {
                                    muteState2 = MuteState.MUTE_STATE_ON;
                                }
                                c641990Ozy2.LJIILIIL(muteState2);
                            }
                            C641090OyW c641090OyW6 = c641090OyW;
                            if (c641090OyW6.LJJLIIIJILLIZJL != null) {
                                if (!z2) {
                                    c641090OyW6.LJII.LJIILJJIL("pauseAllSubscribedStream", "mediaType:video", "location:enableAllRemoteRender");
                                    c641090OyW.LJJLIIIJILLIZJL.pauseAllSubscribedStreamVideo();
                                } else {
                                    c641090OyW6.LJII.LJIILJJIL("resumeAllSubscribedStream", "mediaType:video", "location:enableAllRemoteRender");
                                    c641090OyW.LJJLIIIJILLIZJL.resumeAllSubscribedStreamVideo();
                                }
                            }
                        }
                    });
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJJI(int i) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy.startNetworkDetection(true, i, false, 0);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLJJL(float f) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            return rTCEngineProxy.setNetBandwidthCompetitionBackgroupLoss(f);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLZ(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(Boolean.valueOf(z));
                C640610Oxk c640610Oxk = this.b.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", mute ");
                sb.append(z);
                c640610Oxk.LJI("muteAllRemoteVideoStreams", StringBuilderCache.release(sb));
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    if (z) {
                        rTCRoomImpl.pauseAllSubscribedStreamVideo();
                    } else {
                        rTCRoomImpl.resumeAllSubscribedStreamVideo();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLF(final int i) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                if (rTCEngineProxy != null) {
                    rTCEngineProxy.setPlaybackVolume(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFII(final List<String> list) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641100OyX c641100OyX = this.b.LJIIL;
                if (c641100OyX != null) {
                    List<String> list2 = list;
                    C640920OyF c640920OyF = c641100OyX.LJIIJ;
                    if (c640920OyF != null) {
                        c640920OyF.LJI(list2);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLL(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0P08
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                if (rTCEngineProxy != null) {
                    if (z) {
                        rTCEngineProxy.setAudioScenario(AudioScenarioType.CHORUS);
                    } else {
                        rTCEngineProxy.setAudioScenario(AudioScenarioType.GAMESTREAMING);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZLL(final AudioContentTypeConfig audioContentTypeConfig) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngineEx rTCEngineEx;
                RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                if (rTCEngineProxy != null) {
                    StreamIndex streamIndex = StreamIndex.STREAM_INDEX_3RD;
                    AudioContentTypeConfig audioContentTypeConfig2 = audioContentTypeConfig;
                    if (rTCEngineProxy.LIZ && (rTCEngineEx = RTCEngineProxy.LIZIZ) != null) {
                        rTCEngineEx.setAudioContentType(streamIndex, audioContentTypeConfig2);
                    }
                }
                if (this.b.LJJZZI != null) {
                    AVLog.iod("ClientImpl", "publishExtRtcRoomAudioStream");
                    this.b.LJJZZI.publishStream(StreamIndex.STREAM_INDEX_3RD, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJ(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomEx rTCRoomEx = this.b.LJJZZI;
                if (rTCRoomEx != null) {
                    rTCRoomEx.setUserVisibility(z);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJI(final AbstractC641380Oyz abstractC641380Oyz) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.b;
                AbstractC641380Oyz abstractC641380Oyz2 = abstractC641380Oyz;
                if (abstractC641380Oyz2 == null) {
                    abstractC641380Oyz2 = new AbstractC641380Oyz() { // from class: X.0Ozb
                    };
                }
                c641090OyW.LJLLLLLL = abstractC641380Oyz2;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIII(final Map<String, Integer> map) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.b;
                if (c641090OyW.LIZJ == null) {
                    AVLog.ioe("ClientImpl", "setExRtcRoomRemoteAudioPlaybackVolume failed, cause: mRtcEngine is null");
                    return;
                }
                if (c641090OyW.LJJZZI == null) {
                    AVLog.ioe("ClientImpl", "setExRtcRoomRemoteAudioPlaybackVolume failed, cause: mRtcRoomEx is null");
                    return;
                }
                Map map2 = map;
                if (map2 != null && map2.size() > 0) {
                    for (Map.Entry entry : map.entrySet()) {
                        C641090OyW c641090OyW2 = this.b;
                        AVLog.iod("ClientImpl", String.format("setExRtcRoomRemoteAudioPlaybackVolume success, userId: %s, volume: %s, result: %s", entry.getKey(), entry.getValue(), Integer.valueOf(c641090OyW2.LIZJ.setRemoteAudioPlaybackVolume(new RemoteStreamKey(c641090OyW2.LJJZZI.getRoomId(), (String) entry.getKey(), StreamIndex.STREAM_INDEX_3RD), ((Integer) entry.getValue()).intValue()))));
                    }
                    return;
                }
                AVLog.ioe("ClientImpl", "setExRtcRoomRemoteAudioPlaybackVolume failed, cause: volumes is null");
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJZ(final InterfaceC316300CLh interfaceC316300CLh) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OxX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(interfaceC316300CLh);
                this.b.LJJJZ = interfaceC316300CLh;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFZ(final Config.MixStreamType mixStreamType) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxx
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:70:0x01dc  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 531
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC640740Oxx.run():void");
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIIIIL(final C640750Oxy c640750Oxy) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJJIL = c640750Oxy;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void sendSdkControlMsg(final String str) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0ObL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(str);
                this.b.LJII.LJI("sendSdkControlMsg", "issueJson: " + str);
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (!jSONObject.isNull("type") && "push".equals(JSONObjectProtectorUtils.getString(jSONObject, "type"))) {
                        this.b.LJJIII(JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_COMMAND), new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "params")));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$29", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.ioe("ClientImpl", "sendSdkControlMsg error:" + e);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setAudioScenario(final int i) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0P09
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioScenarioType audioScenarioType;
                int i2 = i;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                return;
                            } else {
                                audioScenarioType = AudioScenarioType.CHORUS;
                            }
                        } else {
                            audioScenarioType = AudioScenarioType.GAMESTREAMING;
                        }
                    } else {
                        audioScenarioType = AudioScenarioType.CHATROOM;
                    }
                } else {
                    audioScenarioType = AudioScenarioType.DEFAULT;
                }
                RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                if (rTCEngineProxy != null) {
                    rTCEngineProxy.setAudioScenario(audioScenarioType);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setUserVisibility(final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    rTCRoomImpl.setUserVisibility(z);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void stop(boolean z) {
        C640690Oxs.LJFF(new RunnableC640790Oy2(this, z));
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void updateSdkParams(final String str) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxh
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:41:0x00bb A[PHI: r0
              0x00bb: PHI (r0v16 int) = (r0v15 int), (r0v17 int) binds: [B:38:0x00b5, B:40:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r13 = this;
                    java.lang.String r7 = "fps"
                    java.lang.String r8 = "height"
                    java.lang.String r9 = "defaultBitrate"
                    java.lang.String r10 = "width"
                    java.lang.String r11 = "mixOnClient"
                    java.lang.String r6 = "PushBase"
                    java.lang.String r4 = "1"
                    java.lang.String r3 = "ru"
                    java.lang.String r2 = "c.b.a.liv6.ClientImpl$28"
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L30
                    java.lang.String r0 = r2     // Catch: org.json.JSONException -> L30
                    r1.<init>(r0)     // Catch: org.json.JSONException -> L30
                    org.json.JSONObject r5 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r6)     // Catch: org.json.JSONException -> L30
                    boolean r0 = r5.isNull(r11)     // Catch: org.json.JSONException -> L30
                    if (r0 != 0) goto L36
                    X.0OyW r0 = r13.b     // Catch: org.json.JSONException -> L30
                    X.0Oxq r1 = r0.LIZIZ     // Catch: org.json.JSONException -> L30
                    if (r1 == 0) goto L36
                    org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r5, r11)     // Catch: org.json.JSONException -> L30
                    r1.LJIIJJI = r0     // Catch: org.json.JSONException -> L30
                    goto L36
                L30:
                    r1 = move-exception
                    java.lang.String r0 = "org/json/JSONException"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
                L36:
                    java.lang.String r12 = "update Sdk Params:"
                    java.lang.String r0 = r2
                    java.lang.String r11 = O.O.C(r12, r0)
                    r5 = 4
                    java.lang.String r1 = "ClientImpl"
                    r0 = 0
                    com.ss.avframework.utils.AVLog.logKibana(r5, r1, r11, r0)
                    java.lang.String r0 = r2
                    java.lang.String r0 = O.O.C(r12, r0)
                    com.ss.avframework.utils.AVLog.iod(r1, r0)
                    X.0OyW r0 = r13.b
                    X.0OyP r0 = r0.LJIIJJI
                    X.0Oxp r5 = r0.LIZ()
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lbf
                    java.lang.String r0 = r2     // Catch: java.lang.Exception -> Lbf
                    r1.<init>(r0)     // Catch: java.lang.Exception -> Lbf
                    org.json.JSONObject r6 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getJSONObject(r1, r6)     // Catch: java.lang.Exception -> Lbf
                    boolean r0 = r6.isNull(r10)     // Catch: java.lang.Exception -> Lbf
                    if (r0 != 0) goto L8e
                    boolean r0 = r6.isNull(r8)     // Catch: java.lang.Exception -> Lbf
                    if (r0 != 0) goto L8e
                    int r10 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r6, r10)     // Catch: java.lang.Exception -> Lbf
                    int r8 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r6, r8)     // Catch: java.lang.Exception -> Lbf
                    X.0OyW r0 = r13.b     // Catch: java.lang.Exception -> Lbf
                    X.0OyP r1 = r0.LJIIJJI     // Catch: java.lang.Exception -> Lbf
                    boolean r0 = r1.LJLI     // Catch: java.lang.Exception -> Lbf
                    if (r0 != 0) goto L83
                    com.bytedance.android.livelinksdk.model.Config$MixStreamType r1 = r1.LJJIJIIJI     // Catch: java.lang.Exception -> Lbf
                    com.bytedance.android.livelinksdk.model.Config$MixStreamType r0 = com.bytedance.android.livelinksdk.model.Config.MixStreamType.RTC_CLIENT_MIX     // Catch: java.lang.Exception -> Lbf
                    if (r1 == r0) goto L8e
                L83:
                    int r0 = r5.LIZ     // Catch: java.lang.Exception -> Lbf
                    if (r0 != r10) goto L8b
                    int r0 = r5.LIZIZ     // Catch: java.lang.Exception -> Lbf
                    if (r0 == r8) goto L8e
                L8b:
                    r5.LJ(r10, r8)     // Catch: java.lang.Exception -> Lbf
                L8e:
                    boolean r0 = r6.isNull(r9)     // Catch: java.lang.Exception -> Lbf
                    if (r0 != 0) goto La0
                    int r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r6, r9)     // Catch: java.lang.Exception -> Lbf
                    r0 = 10000(0x2710, float:1.4013E-41)
                    if (r1 <= r0) goto La0
                    r0 = 5000(0x1388, float:7.006E-42)
                    r5.LIZJ = r0     // Catch: java.lang.Exception -> Lbf
                La0:
                    boolean r0 = r6.isNull(r7)     // Catch: java.lang.Exception -> Lbf
                    if (r0 != 0) goto Lc5
                    int r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r6, r7)     // Catch: java.lang.Exception -> Lbf
                    if (r1 <= 0) goto Lc5
                    r0 = 60
                    if (r1 > r0) goto Lc5
                    int r0 = r5.LIZLLL     // Catch: java.lang.Exception -> Lbf
                    if (r0 == r1) goto Lc5
                    r0 = 5
                    if (r1 < r0) goto Lbb
                    r0 = 50
                    if (r1 <= r0) goto Lbc
                Lbb:
                    r1 = r0
                Lbc:
                    r5.LIZLLL = r1     // Catch: java.lang.Exception -> Lbf
                    goto Lc5
                Lbf:
                    r1 = move-exception
                    java.lang.String r0 = "java/lang/Exception"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
                Lc5:
                    X.0OyW r2 = r13.b
                    r1 = 1
                    r0 = 0
                    r2.LJJIJIIJI(r1, r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC640580Oxh.run():void");
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LIZIZ(String str) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null && rTCEngineProxy.getWTNStream() != null) {
            return this.LIZJ.getWTNStream().startPlayWTN(str, "", false, false);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LIZJ(final boolean z) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(z);
        c640610Oxk.LJI("enableSpatialAudioRender", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    ISpatialAudio spatialAudio = rTCRoomImpl.getSpatialAudio();
                    if (spatialAudio != null) {
                        spatialAudio.enableSpatialAudio(z);
                    } else {
                        AVLog.iow("ClientImpl", "getPositionAudioRender result is null, why");
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJI(String str) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null && rTCEngineProxy.getWTNStream() != null) {
            return this.LIZJ.getWTNStream().stopPlayWTN(str);
        }
        return -1;
    }

    public final boolean LJIJ(String str) {
        if (((ConcurrentHashMap) this.LJJIJ).containsKey(str)) {
            return ((Boolean) ((ConcurrentHashMap) this.LJJIJ).get(str)).booleanValue();
        }
        return false;
    }

    public final boolean LJIJI(String str) {
        if (((ConcurrentHashMap) this.LJJIJIIJI).containsKey(str)) {
            return ((Boolean) ((ConcurrentHashMap) this.LJJIJIIJI).get(str)).booleanValue();
        }
        return false;
    }

    public final void LJJI(String str) {
        InterfaceC640760Oxz interfaceC640760Oxz = this.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(this, this.LJJJJZI, 36, str);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLI(boolean z) {
        AVLog.iod("ClientImpl", String.format("enableExtRtcRoomLocalAudioPropertiesReport: %s", Boolean.valueOf(z)));
        this.LJLI = z;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFF(final boolean z) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(z);
        c640610Oxk.LJI("enableAudioOriginalLevelReport", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Owx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LIZJ != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rtc.enable_audio_original_level_report", z);
                        this.b.LIZJ.setRuntimeParameters(jSONObject);
                        this.b.LJJIJIIJIL = z;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$84", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIJI(String str) {
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP != null && c641020OyP.LIZ() != null) {
            this.LJIIJJI.LIZ().LJIIZILJ = str;
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJIJIIJIL(final C641840Ozj c641840Ozj) {
        this.LJII.LJI("updateSelfPosition", c641840Ozj.toString());
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    ISpatialAudio spatialAudio = rTCRoomImpl.getSpatialAudio();
                    if (spatialAudio != null) {
                        C641800Ozf c641800Ozf = c641840Ozj.LIZIZ.LIZ;
                        Orientation orientation = new Orientation(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
                        C641800Ozf c641800Ozf2 = c641840Ozj.LIZIZ.LIZIZ;
                        Orientation orientation2 = new Orientation(c641800Ozf2.LIZ, c641800Ozf2.LIZIZ, c641800Ozf2.LIZJ);
                        C641800Ozf c641800Ozf3 = c641840Ozj.LIZIZ.LIZJ;
                        HumanOrientation humanOrientation = new HumanOrientation(orientation, orientation2, new Orientation(c641800Ozf3.LIZ, c641800Ozf3.LIZIZ, c641800Ozf3.LIZJ));
                        C641810Ozg c641810Ozg = c641840Ozj.LIZ;
                        spatialAudio.updateSelfPosition(new PositionInfo(new Position(c641810Ozg.LIZ, c641810Ozg.LIZIZ, c641810Ozg.LIZJ), humanOrientation));
                        return;
                    }
                    AVLog.iow("ClientImpl", "getSpatialAudio return null");
                }
            }
        });
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJL(boolean z) {
        VideoSourceType videoSourceType;
        if (getRtcEngine() != null) {
            if (z) {
                videoSourceType = VideoSourceType.VIDEO_SOURCE_TYPE_INTERNAL;
            } else {
                videoSourceType = VideoSourceType.VIDEO_SOURCE_TYPE_EXTERNAL;
            }
            getRtcEngine().setVideoSourceType(StreamIndex.STREAM_INDEX_MAIN, videoSourceType);
            this.LJJJJJL.set(z);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIIIL(final boolean z) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable: ");
        sb.append(z);
        c640610Oxk.LJI("setEnableRtcAudioDiagnosis", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ok2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJIIJJI.LJIJJ = z;
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLIL(final String str) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(str);
        c640610Oxk.LJI("stopExtraStreamMixTask", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oy1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, C0CCD> map = this.b.LJIIJJI.LJJZZIII;
                if (map != null) {
                    ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                    if (concurrentHashMap.containsKey(str)) {
                        concurrentHashMap.remove(str);
                    }
                }
                C641100OyX c641100OyX = this.b.LJIIL;
                String str2 = str;
                C640920OyF c640920OyF = (C640920OyF) ((ConcurrentHashMap) c641100OyX.LJJIIJZLJL).remove(str2);
                ((ConcurrentHashMap) c641100OyX.LIZ.LJJZZIII).remove(str2);
                if (c640920OyF != null) {
                    c640920OyF.LJ();
                }
                C640610Oxk c640610Oxk2 = c641100OyX.LIZLLL;
                if (c640610Oxk2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("");
                    sb2.append(c641100OyX);
                    c640610Oxk2.LJI("disableExtraLiveTranscoding", StringBuilderCache.release(sb2));
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLILZJ(boolean z) {
        AVLog.iod("ClientImpl", String.format("enableExtRtcRoomMixedStream: %s", Boolean.valueOf(z)));
        this.LJL = z;
        LJJIJIIJI(false, false);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setRuntimeParameters(String str) {
        try {
            final JSONObject jSONObject = new JSONObject(str);
            C640690Oxs.LJFF(new Runnable() { // from class: X.0Owz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.setRuntimeParameters(jSONObject);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "serunpar2", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIJJI(final String str) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(", rtc.audio_scene_id ");
        sb.append(str);
        c640610Oxk.LJI("updateSceneId", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oww
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (this.b.LIZJ != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("rtc.audio_scene_id", str);
                        this.b.LIZJ.setRuntimeParameters(jSONObject);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$26", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
    }

    public final void LJJ(boolean z) {
        if (!this.LJIIJJI.LJJIIZ) {
            if (z) {
                LJJIJIIJI(false, false);
                return;
            }
            return;
        }
        if (z) {
            this.LJJIJL = true;
            if (this.LJIIJJI.LJJIJIIJI == Config.MixStreamType.SERVER_MIX) {
                LJJIJIIJI(false, false);
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.LJJIJL || jCurrentTimeMillis - this.LJJIJIL < this.LJIIJJI.LJJIIJZLJL || !LJJLL()) {
            return;
        }
        LJJIJIIJI(false, false);
        this.LJJIJIL = jCurrentTimeMillis;
        this.LJJIJL = false;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJJLIIIJL(final String str) {
        if (str != null && !str.isEmpty()) {
            C640610Oxk c640610Oxk = this.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("waterMarkId: ");
            sb.append(str);
            c640610Oxk.LJI("removeWaterMarkWithId", StringBuilderCache.release(sb));
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OzH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, Client.RTCWaterMarkRegion> map = this.b.LJJLIIIIJ;
                    if (map != null && map.containsKey(str)) {
                        this.b.LJJLIIIIJ.remove(str);
                    }
                }
            });
            return 0;
        }
        AVLog.ioe("ClientImpl", "removeWaterMarkWithId region param error, waterMarkId invalid");
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIL(final int i) {
        if (this.LJLL == i) {
            return;
        }
        this.LJLL = i;
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interval: ");
        sb.append(i);
        c640610Oxk.LJI("enableAudioAEDReport", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngine rtcEngine = this.b.getRtcEngine();
                if (rtcEngine != null) {
                    rtcEngine.enableAudioAEDReport(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLILLLLZI(final int i) {
        if (this.LJLJLLL == i) {
            return;
        }
        this.LJLJLLL = i;
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interval: ");
        sb.append(i);
        c640610Oxk.LJI("enableAudioVADReport", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OzS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngine rtcEngine = this.b.getRtcEngine();
                if (rtcEngine != null) {
                    rtcEngine.enableAudioVADReport(i);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJZ(ChorusCacheSyncMode chorusCacheSyncMode) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink startChorusCacheSync ChorusCacheSyncMode: ");
        sb.append(chorusCacheSyncMode);
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ChorusCacheSyncMode: ");
        sb2.append(chorusCacheSyncMode);
        c640610Oxk.LJI("startChorusCacheSync", StringBuilderCache.release(sb2));
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new RunnableC641340Oyv(this, chorusCacheSyncMode));
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIL(boolean z) throws JSONException {
        int i;
        if (!LJIJJ()) {
            return;
        }
        if (z) {
            i = 2;
        } else {
            i = 0;
        }
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rtc.chorus_ref_time_mode", i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "sevicsin3ref3timod1", "java/lang/Exception", ProfileManager.VERSION);
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Owy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCEngineProxy rTCEngineProxy = this.b.LIZJ;
                if (rTCEngineProxy != null) {
                    rTCEngineProxy.setRuntimeParameters(jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZ(boolean z) throws JSONException {
        if (this.LIZJ != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("is_competition", z);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rtc.net_bandwidth_competition", jSONObject);
                AVLog.ioi("ClientImpl", O.C("setNetBandwidthCompetitionStatus json: ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)));
                this.LIZJ.setRuntimeParameters(jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "setNetBandwidthCompetitionStatus", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIZLLLIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        ((CopyOnWriteArrayList) this.LJLLI).add(new WeakReference(iLiveCoreVideoFrameAvailableListener));
        C640610Oxk c640610Oxk = this.LJII;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",listener=");
            sb.append(iLiveCoreVideoFrameAvailableListener);
            sb.append(",TimeStamp:");
            sb.append(System.currentTimeMillis());
            c640610Oxk.LJI("addLocalTextureFrameAvailableListener", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJI(boolean z) {
        this.LJJLJ = z;
        C640610Oxk c640610Oxk = this.LJII;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",enable=");
            sb.append(z);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            c640610Oxk.LJI("enablePushCustomExternalVideoFrame", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILJIL(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOnlyConsumeAllRemoteSei ");
        sb.append(this);
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(this);
        sb2.append("onlyConsumeSei");
        sb2.append(z);
        c640610Oxk.LJI("setOnlyConsumeAllRemoteSei", StringBuilderCache.release(sb2));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OrU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.b;
                c641090OyW.LJIL = z;
                for (C640280OxD c640280OxD : ((ConcurrentHashMap) c641090OyW.LJIJJ).values()) {
                    if (c640280OxD != null) {
                        c640280OxD.e = z;
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLII(boolean z) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable :");
        sb.append(z);
        c640610Oxk.LJI("setLocalVideoDenoiseMode", StringBuilderCache.release(sb));
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null) {
            if (z) {
                return rTCEngineProxy.setVideoDenoiser(VideoDenoiseMode.VIDEO_DENOISE_MODE_AUTO);
            }
            return rTCEngineProxy.setVideoDenoiser(VideoDenoiseMode.VIDEO_DENOISE_MODE_OFF);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int removeRemotePosition(final String str) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid ");
        sb.append(str);
        c640610Oxk.LJI("removeRemotePosition", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.b.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    ISpatialAudio spatialAudio = rTCRoomImpl.getSpatialAudio();
                    if (spatialAudio != null) {
                        spatialAudio.removeRemotePosition(str);
                    } else {
                        AVLog.iow("ClientImpl", "getSpatialAudio return null");
                    }
                }
            }
        });
        return 0;
    }

    public final void LJJIIZI(boolean z) {
        Client.ChorusRole chorusRole;
        Client.ChorusRole chorusRole2;
        final AudioEncodeConfig audioEncodeConfig = new AudioEncodeConfig();
        final StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
        if (z && ((chorusRole = this.LJLJJI) == (chorusRole2 = Client.ChorusRole.LEADER_SINGER) || chorusRole == Client.ChorusRole.VICE_SINGER)) {
            audioEncodeConfig.encMode = 1;
            audioEncodeConfig.packetSize = 20;
            audioEncodeConfig.useInbandfec = 1;
            audioEncodeConfig.useDtx = 0;
            int i = this.LJLJLJ;
            if (i == 0 || i == 1 || i == -1) {
                audioEncodeConfig.useInbandfec = i;
            }
            int i2 = this.LJLJJL;
            if (i2 == 10) {
                audioEncodeConfig.packetSize = i2;
            }
            audioEncodeConfig.codecType = 1;
            audioEncodeConfig.encBitrate = 64000;
            int i3 = this.LJLJJLL;
            if (i3 > 0) {
                audioEncodeConfig.encBitrate = i3;
            }
            audioEncodeConfig.channelNum = 1;
            int i4 = this.LJLJL;
            if (i4 > 0) {
                audioEncodeConfig.channelNum = i4;
            }
            if (chorusRole == chorusRole2) {
                streamIndex = StreamIndex.STREAM_INDEX_3RD;
            }
        }
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OzK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.c.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.LIZ(streamIndex, audioEncodeConfig);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(boolean r7) throws org.json.JSONException {
        /*
            r6 = this;
            r3 = 0
            if (r7 == 0) goto L22
            com.bytedance.android.livelinksdk.Client$ChorusRole r2 = r6.LJLJJI
            com.bytedance.android.livelinksdk.Client$ChorusRole r0 = com.bytedance.android.livelinksdk.Client.ChorusRole.LEADER_SINGER
            r1 = 2
            if (r2 != r0) goto L12
            r1 = 1
            r3 = 2
        Lc:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            goto L24
        L12:
            com.bytedance.android.livelinksdk.Client$ChorusRole r0 = com.bytedance.android.livelinksdk.Client.ChorusRole.VICE_SINGER
            if (r2 != r0) goto L18
            r3 = 2
            goto Lc
        L18:
            com.bytedance.android.livelinksdk.Client$ChorusRole r0 = com.bytedance.android.livelinksdk.Client.ChorusRole.SILENT_VICE_SINGER
            if (r2 == r0) goto Lc
            com.bytedance.android.livelinksdk.Client$ChorusRole r0 = com.bytedance.android.livelinksdk.Client.ChorusRole.CHORUS_AUDIENCE
            if (r2 != r0) goto L22
            r1 = 3
            goto Lc
        L22:
            r1 = 0
            goto Lc
        L24:
            java.lang.String r0 = "rtc.chorus_ref_time_mode"
            r5.put(r0, r3)     // Catch: java.lang.Exception -> L2f
            java.lang.String r0 = "rtc.set_realtime_chorus_role"
            r5.put(r0, r1)     // Catch: java.lang.Exception -> L2f
            goto L3b
        L2f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.liv6.cli1"
            java.lang.String r0 = "urol1andtimod1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L3b:
            X.0Ox0 r0 = new X.0Ox0
            r0.<init>()
            X.C640690Oxs.LJFF(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641090OyW.LJJIJIIJIL(boolean):void");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILZIL(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        Iterator it = ((CopyOnWriteArrayList) this.LJLLI).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() != null && reference.get() == iLiveCoreVideoFrameAvailableListener) {
                ((CopyOnWriteArrayList) this.LJLLI).remove(reference);
                C640610Oxk c640610Oxk = this.LJII;
                if (c640610Oxk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(this);
                    sb.append(",listener=");
                    sb.append(iLiveCoreVideoFrameAvailableListener);
                    sb.append(",TimeStamp:");
                    sb.append(System.currentTimeMillis());
                    c640610Oxk.LJI("removeLocalTextureFrameSeiAvailableListener", StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLI(boolean z) {
        final AudioEncodeConfig audioEncodeConfig = new AudioEncodeConfig();
        final StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
        if (z) {
            audioEncodeConfig.encMode = 1;
            audioEncodeConfig.packetSize = 20;
            audioEncodeConfig.useInbandfec = 1;
            audioEncodeConfig.useDtx = 0;
            int i = this.LJLJLJ;
            if (i == 0 || i == 1 || i == -1) {
                audioEncodeConfig.useInbandfec = i;
            }
            int i2 = this.LJLJJL;
            if (i2 == 10) {
                audioEncodeConfig.packetSize = i2;
            }
            audioEncodeConfig.codecType = 1;
            audioEncodeConfig.encBitrate = 64000;
            int i3 = this.LJLJJLL;
            if (i3 > 0) {
                audioEncodeConfig.encBitrate = i3;
            }
            audioEncodeConfig.channelNum = 1;
            int i4 = this.LJLJL;
            if (i4 > 0) {
                audioEncodeConfig.channelNum = i4;
            }
        }
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OzM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.c.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.LIZ(streamIndex, audioEncodeConfig);
                    }
                }
            });
        }
    }

    public final void LJJIIZ(boolean z) throws JSONException {
        final long jCurrentTimeMillis;
        long j;
        final String str;
        final String str2;
        IInputVideoStream originInputVideoStream;
        C640090Owu c640090Owu;
        TransmitHandler transmitHandler;
        this.LJIIJ = true;
        this.LJJJ = false;
        AVLog.debugTrace(new Object[0]);
        this.LJJLJ = false;
        if (this.LJJLIL != null) {
            this.LJJLIL.LJFF(false);
            this.LJJLIL.release();
        }
        ((CopyOnWriteArrayList) this.LJLLI).clear();
        if (this.LJLLILLLL != null) {
            C1G0W c1g0w = this.LJLLILLLL;
            if (c1g0w.LJIJI && (transmitHandler = c1g0w.LJJIIJZLJL) != null) {
                AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new ARunnableS351S0100000_15(c1g0w, 12));
            }
            this.LJLLILLLL = null;
            this.LJLLJ = null;
        }
        this.LJIIIIZZ.LJFF(null);
        if (this.LJIIJJI.LJIIJ == Config.Type.VIDEO && this.LJIILL != null && (c640090Owu = this.LJIJI) != null) {
            synchronized (c640090Owu) {
                C640090Owu c640090Owu2 = this.LJIJI;
                c640090Owu2.c = false;
                c640090Owu2.b = null;
                ((C639830OwU) this.LJIILL).LIZIZ(c640090Owu2);
                this.LJIJI = null;
            }
        }
        Iterator it = ((ConcurrentHashMap) this.LJJIIJZLJL).keySet().iterator();
        while (true) {
            jCurrentTimeMillis = 0;
            if (!it.hasNext()) {
                break;
            }
            Long l = (Long) ((ConcurrentHashMap) this.LJJIIJZLJL).get(it.next());
            if (l != null) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - l.longValue();
                if (jCurrentTimeMillis2 > 0) {
                    this.LJJIIZ.addAndGet(jCurrentTimeMillis2);
                }
            }
        }
        ((ConcurrentHashMap) this.LJJIIJZLJL).clear();
        C640040Owp c640040Owp = this.LJJ;
        if (c640040Owp != null) {
            synchronized (c640040Owp) {
                C640040Owp c640040Owp2 = this.LJJ;
                c640040Owp2.d = false;
                c640040Owp2.a = null;
                ((C639940Owf) this.LJIILLIIL).LIZ(c640040Owp2);
                this.LJJ = null;
            }
        }
        C640000Owl c640000Owl = this.LJJI;
        if (c640000Owl != null) {
            synchronized (c640000Owl) {
                this.LJJI.LIZIZ();
                this.LJJI.LIZ();
                this.LJJI = null;
            }
        }
        this.LJJIFFI = null;
        this.LJJII = false;
        LJJIIJ();
        this.LJJIJIIJIL = false;
        if (this.LIZLLL != null) {
            C640610Oxk c640610Oxk = this.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("muteState:");
            MuteState muteState = MuteState.MUTE_STATE_ON;
            sb.append(muteState);
            c640610Oxk.LJIILJJIL("muteLocalAudio", StringBuilderCache.release(sb), "location: stopInternal");
            this.LIZLLL.LJIILJJIL(muteState);
            C640610Oxk c640610Oxk2 = this.LJII;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("muteState:");
            sb2.append(muteState);
            c640610Oxk2.LJIILJJIL("muteAllRemoteAudio", StringBuilderCache.release(sb2), "location: stopInternal");
            this.LIZLLL.LJIILIIL(muteState);
        }
        LLIIZ("location: stopInternal", false);
        ((HashMap) this.LJJLIIIIJ).clear();
        this.LJIIL.LJIIJJI();
        C641100OyX c641100OyX = this.LJIIL;
        for (C640920OyF c640920OyF : ((ConcurrentHashMap) c641100OyX.LJJIIJZLJL).values()) {
            if (c640920OyF != null) {
                c640920OyF.LJ();
            }
        }
        ((ConcurrentHashMap) c641100OyX.LJJIIJZLJL).clear();
        C640690Oxs.LJFF(new RunnableC435760Gw7(this));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Check remote yuv color range average cost ");
        C626850ObY c626850ObY = this.LJJJI;
        int i = c626850ObY.LIZJ;
        if (i > 0) {
            j = c626850ObY.LIZLLL / i;
        } else {
            j = 0;
        }
        sb3.append(j);
        sb3.append("ms per frame");
        AVLog.iow("ClientImpl", StringBuilderCache.release(sb3));
        final C640610Oxk c640610Oxk3 = this.LJII;
        final long j2 = this.LJJIIZ.get();
        C626850ObY c626850ObY2 = this.LJJJI;
        int i2 = c626850ObY2.LIZ;
        if (i2 != 0) {
            if (i2 != 1) {
                str = "Unknown";
            } else {
                str = "VideoRange";
            }
        } else {
            str = "FullRange";
        }
        int iCheckYuv2RgbFormulaColorRange = VideoColorRange.checkYuv2RgbFormulaColorRange(c626850ObY2.LJ);
        if (iCheckYuv2RgbFormulaColorRange != 0) {
            if (iCheckYuv2RgbFormulaColorRange != 1) {
                str2 = "Unknown";
            } else {
                str2 = "VideoRange";
            }
        } else {
            str2 = "FullRange";
        }
        if (c640610Oxk3.LJI != 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - c640610Oxk3.LJI;
        }
        c640610Oxk3.LJIILLIIL(c640610Oxk3.LJIILL, "rtc_join_channel_stat");
        c640610Oxk3.LJIILLIIL(c640610Oxk3.LJIIZILJ, "rtc_subscribe_audio_stat");
        c640610Oxk3.LJIILLIIL(c640610Oxk3.LJIILLIIL, "rtc_subscribe_video_stat");
        c640610Oxk3.LJIILLIIL(c640610Oxk3.LJIJ, "rtc_video_first_frame_stat");
        c640610Oxk3.LJIILLIIL(c640610Oxk3.LJIJI, "rtc_audio_first_frame_stat");
        final long jCurrentTimeMillis3 = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Oip
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = c640610Oxk3.LIZ(jCurrentTimeMillis3, "rtc_leave_channel");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("elapsed", jCurrentTimeMillis).put("pull_streams_video_duration", j2).put("remote_video_color_range", str).put("transform_color_range", str2);
                    c640610Oxk3.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$10", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.leaveRoom();
        }
        LJLL();
        ((ArrayList) this.LJJIIZI).clear();
        ((ArrayList) this.LJLIIIL).clear();
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("LeaveChannel cost ");
        sb4.append(System.currentTimeMillis() - jCurrentTimeMillis4);
        sb4.append("ms");
        AVLog.iow("ClientImpl", StringBuilderCache.release(sb4));
        this.LJLLLL.LJJLJLI(this, 5, 0L, new Object[0]);
        InterfaceC640760Oxz interfaceC640760Oxz = this.LJJIL;
        if (interfaceC640760Oxz != null) {
            AVLog.iow("ClientImpl", "stopInternal onVideoPublishStateChanged UNPUBLISHED");
            C640750Oxy c640750Oxy = (C640750Oxy) interfaceC640760Oxz;
            c640750Oxy.LIZ(this, this.LJJJJZI, 35, "", "", Integer.valueOf(PublishState.UNPUBLISHED.value()), Integer.valueOf(PublishStateChangeReason.UNPUBLISH.value()));
            C640670Oxq c640670Oxq = c640750Oxy.LIZ;
            LiveCore liveCore = c640670Oxq.LJIILJJIL;
            if (liveCore != null && (originInputVideoStream = liveCore.getOriginInputVideoStream()) != null && !z) {
                VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
                videoMixerDescriptionFILL.setMode(2);
                originInputVideoStream.setMixerDescription(videoMixerDescriptionFILL);
            }
            LiveCore liveCore2 = c640670Oxq.LJIILJJIL;
            if (liveCore2 != null) {
                liveCore2.onInteractEvent(2, 0, new Object[0]);
                C641020OyP c641020OyP = c640670Oxq.LIZLLL;
                if (c641020OyP.LJL && c640670Oxq.LIZIZ.LIZJ == Config.MixStreamType.SERVER_MIX && c641020OyP.LJIIJJI == Config.Character.ANCHOR) {
                    c640670Oxq.LJIILJJIL.setShouldAutoReconnect(true);
                    c640670Oxq.LJIILJJIL.setEnableServerMix(false);
                    AVLog.ioe("ServerMixOpt", "interactStop setShouldAutoReconnect true");
                }
            }
        }
        LLILZ(false);
        if (this.LJIIJJI.LJJJ) {
            try {
                ILayerControl.ILayer localOriginLayer = this.LIZIZ.LIZIZ.LIZ().getLayerControl().getLocalOriginLayer();
                VideoMixer.VideoMixerDescription videoMixerDescriptionFILL2 = VideoMixer.VideoMixerDescription.FILL();
                videoMixerDescriptionFILL2.setMode(2);
                videoMixerDescriptionFILL2.setzOrder(0);
                localOriginLayer.updateDescription(videoMixerDescriptionFILL2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "stoint1", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logKibana(6, "ClientExt", "Stop interact without reset layour.", e);
            }
        }
        this.LJLILLLLZI = false;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("begin clearAllSinkWrappers [");
        sb5.append(this);
        sb5.append("]");
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb5));
        LJIILIIL();
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("end release [");
        sb6.append(this);
        sb6.append("]");
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb6));
        LIZLLL();
        if (LJJLL()) {
            LJIILJJIL();
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void setRemoteAudioPlaybackVolume(String str, int i) {
        LJLJI(str, i, "");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLIIIJJI(final String str, final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oym
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(str, Boolean.valueOf(z));
                C640610Oxk c640610Oxk = this.c.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", interactId ");
                sb.append(str);
                sb.append(", mute ");
                sb.append(z);
                c640610Oxk.LJI("muteRemoteVideoStream", StringBuilderCache.release(sb));
                RTCRoomImpl rTCRoomImpl = this.c.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    if (z) {
                        rTCRoomImpl.unsubscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
                    } else {
                        rTCRoomImpl.subscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
                    }
                }
                this.c.LJJIJIIJI(true, false);
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJJLJ(final StreamIndex streamIndex, final AudioEncodeConfig audioEncodeConfig) {
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OzL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.c.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.LIZ(streamIndex, audioEncodeConfig);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLIIL(final byte[] bArr, final StreamSycnInfoConfig streamSycnInfoConfig) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oz5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.c.LIZJ != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendStreamSyncInfo，data:");
                    sb.append(bArr.toString());
                    AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                    this.c.LIZJ.sendStreamSyncInfo(bArr, streamSycnInfoConfig);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LJLLL(List<C641940Ozt> list, final String str) {
        final ArrayList arrayList = new ArrayList(list);
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int iStartForwardStreamToRooms;
                C641090OyW c641090OyW = this.c;
                if (c641090OyW.LIZJ != null && c641090OyW.LJJIZ) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        if (it.hasNext()) {
                            C641940Ozt c641940Ozt = (C641940Ozt) it.next();
                            if (c641940Ozt.LIZIZ != null) {
                                try {
                                    String strOptString = new JSONObject(c641940Ozt.LIZIZ).optJSONObject("live_rtc_engine_config").optString("rtc_token");
                                    if (strOptString != null) {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strOptString;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$54", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                ForwardStreamInfo forwardStreamInfo = new ForwardStreamInfo(c641940Ozt.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("room_id", c641940Ozt.LIZ);
                                    jSONObject2.put("token", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    jSONArray.put(jSONObject2);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.liv6.ClientImpl$54", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                arrayList2.add(forwardStreamInfo);
                            }
                        } else {
                            try {
                                break;
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.liv6.ClientImpl$54", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                    }
                    jSONObject.put("rooms_info", jSONArray);
                    String str2 = str;
                    if (str2 != null && !str2.isEmpty()) {
                        jSONObject.put("room_group_id", str);
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    this.c.LJII.LJI("startForwardStreamToRooms", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    RTCRoomImpl rTCRoomImpl = this.c.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl != null && (iStartForwardStreamToRooms = rTCRoomImpl.startForwardStreamToRooms(arrayList2, str)) < 0) {
                        String str3 = "error code: " + iStartForwardStreamToRooms + ". Message: startForwardStreamToRooms failed";
                        C640610Oxk c640610Oxk = this.c.LJII;
                        if (c640610Oxk != null) {
                            c640610Oxk.LJIIIIZZ(iStartForwardStreamToRooms, str3);
                        }
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LL(final String str, final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OrT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setOnlyConsumeRemoteSei ");
                sb.append(this);
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                C640610Oxk c640610Oxk = this.c.LJII;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("");
                sb2.append(this);
                sb2.append(" ,interactId:");
                sb2.append(str);
                sb2.append(",onlyConsumeSei");
                sb2.append(z);
                c640610Oxk.LJI("setOnlyConsumeRemoteSei", StringBuilderCache.release(sb2));
                C640280OxD c640280OxD = (C640280OxD) ((ConcurrentHashMap) this.c.LJIJJ).get(str);
                if (c640280OxD != null) {
                    c640280OxD.e = z;
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLIIIJ(List<C641940Ozt> list, final String str) {
        final ArrayList arrayList = new ArrayList(list);
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int iUpdateForwardStreamToRooms;
                C641090OyW c641090OyW = this.c;
                if (c641090OyW.LIZJ != null && c641090OyW.LJJIZ) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    Iterator it = arrayList.iterator();
                    while (true) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        if (it.hasNext()) {
                            C641940Ozt c641940Ozt = (C641940Ozt) it.next();
                            if (c641940Ozt.LIZIZ != null) {
                                try {
                                    String strOptString = new JSONObject(c641940Ozt.LIZIZ).optJSONObject("live_rtc_engine_config").optString("rtc_token");
                                    if (strOptString != null) {
                                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = strOptString;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$56", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                ForwardStreamInfo forwardStreamInfo = new ForwardStreamInfo(c641940Ozt.LIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("room_id", c641940Ozt.LIZ);
                                    jSONObject2.put("token", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    jSONArray.put(jSONObject2);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.liv6.ClientImpl$56", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                arrayList2.add(forwardStreamInfo);
                            }
                        } else {
                            try {
                                break;
                            } catch (JSONException e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.liv6.ClientImpl$56", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            }
                        }
                    }
                    jSONObject.put("rooms_info", jSONArray);
                    String str2 = str;
                    if (str2 != null && !str2.isEmpty()) {
                        jSONObject.put("room_group_id", str);
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    this.c.LJII.LJI("updateForwardStreamToRooms", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    RTCRoomImpl rTCRoomImpl = this.c.LJJLIIIJILLIZJL;
                    if (rTCRoomImpl != null && (iUpdateForwardStreamToRooms = rTCRoomImpl.updateForwardStreamToRooms(arrayList2, str)) < 0) {
                        String str3 = "error code: " + iUpdateForwardStreamToRooms + ". Message: updateForwardStreamToRooms failed";
                        C640610Oxk c640610Oxk = this.c.LJII;
                        if (c640610Oxk != null) {
                            c640610Oxk.LJIIIIZZ(iUpdateForwardStreamToRooms, str3);
                        }
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIJLIL(final String str, final String str2) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(str, str2);
                C640610Oxk c640610Oxk = this.c.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", interactId ");
                sb.append(str);
                sb.append(", message ");
                sb.append(str2);
                c640610Oxk.LJI("sendUserMessage", StringBuilderCache.release(sb));
                RTCRoomImpl rTCRoomImpl = this.c.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    rTCRoomImpl.sendUserMessage(str, str2, MessageConfig.UNRELIABLE_ORDERED);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJ(final String str, final InterfaceC640360OxL interfaceC640360OxL) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OxJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641090OyW c641090OyW = this.c;
                c641090OyW.LJJJJLL = interfaceC640360OxL;
                C640280OxD c640280OxD = (C640280OxD) ((ConcurrentHashMap) c641090OyW.LJIJJ).get(str);
                if (c640280OxD != null) {
                    c640280OxD.i = true;
                    InterfaceC640360OxL interfaceC640360OxL2 = interfaceC640360OxL;
                    C640310OxG c640310OxG = c640280OxD.j;
                    if (c640310OxG != null) {
                        c640310OxG.LJIIJJI = interfaceC640360OxL2;
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJIJIL(final Client.ChorusSpatialAudioLayout chorusSpatialAudioLayout, final int i) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641100OyX c641100OyX = this.c.LJIIL;
                if (c641100OyX != null) {
                    Client.ChorusSpatialAudioLayout chorusSpatialAudioLayout2 = chorusSpatialAudioLayout;
                    int i2 = i;
                    C640920OyF c640920OyF = c641100OyX.LJIIJ;
                    if (c640920OyF != null) {
                        c640920OyF.LIZIZ(chorusSpatialAudioLayout2, i2);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLJLJ(final boolean z, final String str) {
        final String strLIZ;
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP.LJJLIIIJLJLI) {
            strLIZ = C02AB.LIZ(c641020OyP.LJJLIIIJLLLLLLLZ);
        } else {
            strLIZ = null;
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MuteState muteState;
                C640610Oxk c640610Oxk = this.d.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mute ");
                sb.append(z);
                c640610Oxk.LJII("muteLocalAudioStream", StringBuilderCache.release(sb), str, strLIZ);
                C641990Ozy c641990Ozy = this.d.LIZLLL;
                if (c641990Ozy != null) {
                    if (z) {
                        muteState = MuteState.MUTE_STATE_ON;
                    } else {
                        muteState = MuteState.MUTE_STATE_OFF;
                    }
                    c641990Ozy.LJIILJJIL(muteState);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIJI(final boolean z, final String str) {
        final String strLIZ;
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP.LJJLIIIJLJLI) {
            strLIZ = C02AB.LIZ(c641020OyP.LJJLIIIJLLLLLLLZ);
        } else {
            strLIZ = null;
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C641990Ozy c641990Ozy;
                MuteState muteState;
                AVLog.debugTrace(Boolean.valueOf(z));
                C640610Oxk c640610Oxk = this.d.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", enable ");
                sb.append(z);
                c640610Oxk.LJII("switchAudio", StringBuilderCache.release(sb), str, strLIZ);
                C641090OyW c641090OyW = this.d;
                if (c641090OyW.LIZJ != null && (c641990Ozy = c641090OyW.LIZLLL) != null) {
                    if (z) {
                        muteState = MuteState.MUTE_STATE_OFF;
                    } else {
                        muteState = MuteState.MUTE_STATE_ON;
                    }
                    c641990Ozy.LJIILJJIL(muteState);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLILII(String str, VideoCanvas videoCanvas) {
        RTCEngineProxy rTCEngineProxy = this.LIZJ;
        if (rTCEngineProxy != null && rTCEngineProxy.getWTNStream() != null) {
            return this.LIZJ.getWTNStream().setWTNRemoteVideoCanvas(str, videoCanvas);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILLJJLI(final boolean z, final String str) {
        final String strLIZ;
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP.LJJLIIIJLJLI) {
            strLIZ = C02AB.LIZ(c641020OyP.LJJLIIIJLLLLLLLZ);
        } else {
            strLIZ = null;
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MuteState muteState;
                AVLog.debugTrace(Boolean.valueOf(z));
                C640610Oxk c640610Oxk = this.d.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", mute ");
                sb.append(z);
                c640610Oxk.LJII("muteAllRemoteAudioStreams", StringBuilderCache.release(sb), str, strLIZ);
                C641990Ozy c641990Ozy = this.d.LIZLLL;
                if (c641990Ozy != null) {
                    if (z) {
                        muteState = MuteState.MUTE_STATE_ON;
                    } else {
                        muteState = MuteState.MUTE_STATE_OFF;
                    }
                    c641990Ozy.LJIILIIL(muteState);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJLLIL(final String str, final C641840Ozj c641840Ozj) {
        this.LJII.LJI("updateRemotePosition", c641840Ozj.toString());
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.c.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    ISpatialAudio spatialAudio = rTCRoomImpl.getSpatialAudio();
                    if (spatialAudio != null) {
                        C641800Ozf c641800Ozf = c641840Ozj.LIZIZ.LIZ;
                        Orientation orientation = new Orientation(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
                        C641800Ozf c641800Ozf2 = c641840Ozj.LIZIZ.LIZIZ;
                        Orientation orientation2 = new Orientation(c641800Ozf2.LIZ, c641800Ozf2.LIZIZ, c641800Ozf2.LIZJ);
                        C641800Ozf c641800Ozf3 = c641840Ozj.LIZIZ.LIZJ;
                        HumanOrientation humanOrientation = new HumanOrientation(orientation, orientation2, new Orientation(c641800Ozf3.LIZ, c641800Ozf3.LIZIZ, c641800Ozf3.LIZJ));
                        C641810Ozg c641810Ozg = c641840Ozj.LIZ;
                        spatialAudio.updateRemotePosition(str, new PositionInfo(new Position(c641810Ozg.LIZ, c641810Ozg.LIZIZ, c641810Ozg.LIZJ), humanOrientation));
                        return;
                    }
                    AVLog.iow("ClientImpl", "getSpatialAudio return null");
                }
            }
        });
        return 0;
    }

    public final void LJJIFFI(String str, boolean z) {
        AVLog.debugTrace(str, Boolean.valueOf(z));
        synchronized (this.LJLIIIL) {
            Iterator it = ((ArrayList) this.LJLIIIL).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(str)) {
                    it.remove();
                }
            }
            if (z) {
                ((ArrayList) this.LJLIIIL).add(str);
            }
        }
    }

    public final void LJJII(String str, boolean z) {
        AVLog.debugTrace(str, Boolean.valueOf(z));
        synchronized (this.LJJIIZI) {
            Iterator it = ((ArrayList) this.LJJIIZI).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(str)) {
                    it.remove();
                }
            }
            if (z) {
                ((ArrayList) this.LJJIIZI).add(str);
            }
        }
    }

    public final void LJJIII(String str, JSONObject jSONObject) {
        if ("switch_mix_type".equalsIgnoreCase(str) && !jSONObject.isNull("mix_type")) {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "mix_type");
            if ("server".equalsIgnoreCase(string)) {
                LLLFZ(Config.MixStreamType.SERVER_MIX);
            } else if ("client".equalsIgnoreCase(string)) {
                LLLFZ(Config.MixStreamType.CLIENT_MIX);
            } else {
                if (!"rtc_client".equalsIgnoreCase(string)) {
                    return;
                }
                LLLFZ(Config.MixStreamType.RTC_CLIENT_MIX);
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLFFF(String str, String str2) {
        RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.INTERACTIVE_PODCAST, false, false, false, false);
        C641780Ozd c641780Ozd = new C641780Ozd();
        this.LJFF = c641780Ozd;
        c641780Ozd.LIZ = str2;
        c641780Ozd.LIZLLL = str;
        c641780Ozd.LJFF = this.LJ.LJFF;
        LLJJJIL(rTCRoomConfig, c641780Ozd, null, null, Client.RtcBusinessType.PK_CLOUD_GAME, false);
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIIZ(String str, boolean z) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable state: ");
        sb.append(z);
        c640610Oxk.LJIILJJIL("enableLocalAudio", StringBuilderCache.release(sb), str);
        if (!this.LIZIZ.LIZIZ.LJII || (this.LJIILLIIL == null && this.LJIJ == null)) {
            if (z) {
                this.LIZJ.startAudioCapture();
            } else {
                this.LIZJ.stopAudioCapture();
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLIL(final boolean z, final boolean z2) {
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBase :");
        sb.append(z);
        sb.append(",onlySendPts :");
        sb.append(z2);
        c640610Oxk.LJI("startChorus", StringBuilderCache.release(sb));
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C641090OyW c641090OyW = this.c;
                    C641020OyP c641020OyP = c641090OyW.LJIIJJI;
                    boolean z3 = z2;
                    c641020OyP.LJJJJ = z3;
                    boolean z4 = z;
                    if (!z4 && z3) {
                        c641090OyW.LJZ(ChorusCacheSyncMode.CHORUS_CACHE_SYNC_MODE_RETRANSMITTER);
                        return;
                    }
                    if (z4) {
                        c641020OyP.LJJJIL = Config.ChorusCharacter.MAIN_SINGER;
                        if (c641020OyP.LJJIJIIJI == Config.MixStreamType.CLIENT_MIX && !z3) {
                            c641090OyW.LJJJLIIL = true;
                        }
                    } else {
                        c641020OyP.LJJJIL = Config.ChorusCharacter.OTHER_SINGER;
                    }
                    c641090OyW.LJJIJIIJI(true, true);
                }
            });
            return 0;
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJZIJLIL(final String str, final C0CCD c0ccd) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId=");
        sb.append(str);
        sb.append(", ");
        sb.append(c0ccd);
        this.LJII.LJI("startExtraStreamMixTask", StringBuilderCache.release(sb));
        C640690Oxs.LJFF(new Runnable() { // from class: X.0OyO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C640910OyE c640910OyE;
                C641990Ozy c641990Ozy;
                C641780Ozd c641780OzdLJIIIZ;
                int i;
                int i2;
                ((ConcurrentHashMap) this.c.LJIIJJI.LJJZZIII).put(str, c0ccd);
                C641100OyX c641100OyX = this.c.LJIIL;
                String str2 = str;
                C0CCD c0ccd2 = c0ccd;
                c641100OyX.getClass();
                Config.MixStreamType mixStreamType = c0ccd2.LIZ;
                Config.MixStreamType mixStreamType2 = Config.MixStreamType.SERVER_MIX;
                if (mixStreamType == mixStreamType2) {
                    c640910OyE = new C640910OyE(c641100OyX.LIZIZ, c641100OyX, str2, c641100OyX.LIZ, true);
                } else {
                    c640910OyE = null;
                }
                if (c640910OyE == null) {
                    AVLog.ioe("StreamMixManager", "Fail to start Extra Mix : mixer is null");
                    return;
                }
                ((ConcurrentHashMap) c641100OyX.LJJIIJZLJL).put(str2, c640910OyE);
                MixedStreamConfig mixedStreamConfigLJI = c641100OyX.LJI(c0ccd2, true);
                if (mixedStreamConfigLJI == null) {
                    C641020OyP c641020OyP = c641100OyX.LIZ;
                    if (c641020OyP.LJIIJJI != Config.Character.ANCHOR || c0ccd2.LIZ != mixStreamType2) {
                        return;
                    }
                    if (c641020OyP.LIZ() == null) {
                        AVLog.ioe("StreamMixManager", "Fail to init Extra Mix LiveTranscoding: MixStreamConfig is null");
                        return;
                    }
                    if (TextUtils.isEmpty(c0ccd2.LIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Fail to init Extra Mix LiveTranscoding: stream url is ");
                        sb2.append(c0ccd2.LIZIZ);
                        AVLog.ioe("StreamMixManager", StringBuilderCache.release(sb2));
                        return;
                    }
                    AVLog.ioe("StreamMixManager", "Fail to init Extra Mix LiveTranscoding: unknown reason");
                    return;
                }
                InterfaceC641520OzD interfaceC641520OzD = c0ccd2.LIZJ;
                if (interfaceC641520OzD == null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("ExtraStreamMixerConfig.getStreamMixer is null: interact mode ");
                    sb3.append(c641100OyX.LIZ.LJIILJJIL);
                    sb3.append(", character ");
                    sb3.append(c641100OyX.LIZ.LJIIJJI);
                    sb3.append(", mix type ");
                    sb3.append(c0ccd2.LIZ);
                    sb3.append(". Create client stack: ");
                    sb3.append(c641100OyX.LIZ.LJJJZ);
                    String strRelease = StringBuilderCache.release(sb3);
                    AVLog.ioe("StreamMixManager", strRelease);
                    AVLog.logKibana(6, "StreamMixManager", strRelease, null);
                    return;
                }
                int i3 = c641100OyX.LIZ.LIZ().LIZ;
                int i4 = c641100OyX.LIZ.LIZ().LIZIZ;
                VideoEncoderConfig videoEncoderConfig = c641100OyX.LJIJ;
                if (videoEncoderConfig != null && (i = videoEncoderConfig.width) > 0 && (i2 = videoEncoderConfig.height) > 0) {
                    i4 = i2;
                    i3 = i;
                }
                List<C641740OzZ> listLJIILLIIL = c641100OyX.LJIIIZ.LJIILLIIL();
                C641090OyW c641090OyW = c641100OyX.LJIIIZ;
                if (c641090OyW != null && (c641990Ozy = c641090OyW.LIZLLL) != null && c641990Ozy.LJIIIZ() != null && (c641780OzdLJIIIZ = c641100OyX.LJIIIZ.LIZLLL.LJIIIZ()) != null && c641780OzdLJIIIZ.LIZLLL != null) {
                    mixedStreamConfigLJI.roomID = c641100OyX.LJIIIZ.LIZLLL.LJIIIZ().LIZLLL;
                }
                String strLIZIZ = interfaceC641520OzD.LIZIZ(i3, i4, listLJIILLIIL);
                if (((ArrayList) listLJIILLIIL).isEmpty()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("startMixStream with empty regions, sei: ");
                    sb4.append(strLIZIZ);
                    sb4.append(", region is invalid");
                    AVLog.iow("StreamMixManager", StringBuilderCache.release(sb4));
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("startMixStream mixStream result: sei");
                sb5.append(strLIZIZ);
                sb5.append(", region:");
                sb5.append(C641100OyX.LJ(listLJIILLIIL));
                AVLog.iow("StreamMixManager", StringBuilderCache.release(sb5));
                c641100OyX.LJFF(listLJIILLIIL, mixedStreamConfigLJI);
                mixedStreamConfigLJI.userConfigExtraInfo = strLIZIZ;
                JSONObject jSONObject = c0ccd2.LIZLLL.LIZ;
                String str3 = c0ccd2.LIZIZ;
                if (jSONObject != null && !TextUtils.isEmpty(str3)) {
                    try {
                        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("stream-[0-9]+([0-9]{5})").matcher(str3);
                        if (matcher.find()) {
                            jSONObject.put("streamName", matcher.group());
                            mixedStreamConfigLJI.authInfo = jSONObject;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.mix5.StreamMixManager", "startExtraStreamMixTask", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    c0ccd2.LIZLLL.LIZ = null;
                }
                c640910OyE.LIZLLL(mixedStreamConfigLJI);
                C640610Oxk c640610Oxk = c641100OyX.LIZLLL;
                if (c640610Oxk == null) {
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("");
                sb6.append(c641100OyX);
                sb6.append(mixedStreamConfigLJI.toString());
                c640610Oxk.LJI("enableExtraLiveTranscoding", StringBuilderCache.release(sb6));
            }
        });
    }

    public static boolean LJIIL(Map map, HashSet hashSet) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
        boolean z = false;
        for (String str : concurrentHashMap.keySet()) {
            if (!hashSet.contains(str) && ((Boolean) concurrentHashMap.get(str)).booleanValue()) {
                concurrentHashMap.put(str, Boolean.FALSE);
                z = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" reset talk state ");
                AVLog.debugTrace(StringBuilderCache.release(sb));
            }
        }
        return z;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJLLLL(String str, final AudioAlignmentMode audioAlignmentMode) {
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAudioAlignment, main room ref or uid is null, uid: ");
            sb.append(str);
            AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
            return;
        }
        if (!TextUtils.isEmpty(this.LJJLIIIJJI)) {
            final RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.LJJLIIIJJI, str, StreamIndex.STREAM_INDEX_MAIN);
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OzE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.c.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.setAudioAlignmentProperty(remoteStreamKey, audioAlignmentMode);
                    }
                }
            });
        }
        if (audioAlignmentMode == AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF) {
            this.LJLJI = null;
        } else {
            this.LJLJI = this.LJLIIL;
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIFFJFJJ(String str, String str2) {
        this.LJII.LJI("setRealTimeChorusInfo", O.C("info: ", str, " config:", str2));
        this.LJFF = C642000Ozz.LIZ(str);
        if (!TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                this.LJLJJL = jSONObject.optInt("enc_packet_size");
                this.LJLJJLL = jSONObject.optInt("enc_bitrate");
                this.LJLJL = jSONObject.optInt("enc_channel");
                this.LJLJLJ = jSONObject.optInt("use_inband_fec", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "serea1ticho2i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        AVLog.iod("ClientImpl", O.C("setRealTimeChorusInfo: ", str, " config:", str2));
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Oz9] */
    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLIILII(String str, String str2) {
        if (this.LJIIJJI.LJIJJ && this.LJLLILLLL == null) {
            this.LJLLILLLL = new C1G0W(str, this.LJJIII, this.LJJIIJ, str2, this.LJIIJJI.LJIJJLI);
            final C1G0W c1g0w = this.LJLLILLLL;
            if (c1g0w.LJIJI) {
                c1g0w.LJIIL = new StringBuilder();
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("SAMICoreCEAudioMetrics");
                c1g0w.LJJIIJ = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(c1g0w.LJJIIJ.getLooper());
                QmiHandler.setName2(transmitHandler, "SAMICoreCEAudioMetrics_prepare_handler");
                TransmitHandler transmitHandler2 = transmitHandler;
                c1g0w.LJJIIJZLJL = transmitHandler2;
                transmitHandler2.post(new Runnable() { // from class: X.1G0U
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        byte[] bArr;
                        C1G0W c1g0w2 = c1g0w;
                        c1g0w2.getClass();
                        c1g0w2.LJIIIIZZ = new SAMICore();
                        SAMICoreExecutorContextCreateParameter sAMICoreExecutorContextCreateParameter = new SAMICoreExecutorContextCreateParameter();
                        sAMICoreExecutorContextCreateParameter.sampleRate = c1g0w2.LIZIZ;
                        sAMICoreExecutorContextCreateParameter.numChannel = c1g0w2.LIZJ;
                        sAMICoreExecutorContextCreateParameter.numberAudioData = 1;
                        sAMICoreExecutorContextCreateParameter.maxBlockSize = c1g0w2.LIZ;
                        try {
                            FileInputStream fileInputStream = new FileInputStream(c1g0w2.LJI);
                            bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sam1.SamiDataUtil", "readBinaryFile", "java/lang/Exception", ProfileManager.VERSION);
                            bArr = null;
                        }
                        sAMICoreExecutorContextCreateParameter.modelBuffer = bArr;
                        if (bArr != null) {
                            sAMICoreExecutorContextCreateParameter.modelLen = bArr.length;
                            sAMICoreExecutorContextCreateParameter.configInfo = c1g0w2.LIZLLL;
                            sAMICoreExecutorContextCreateParameter.bussinessInfo = "douyin_rtc";
                            int iSAMICoreCreateHandleByIdentify = c1g0w2.LJIIIIZZ.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_EngineExecutor_Common, sAMICoreExecutorContextCreateParameter);
                            if (iSAMICoreCreateHandleByIdentify != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Create DenoiseV2 handle failed, ret ");
                                sb.append(iSAMICoreCreateHandleByIdentify);
                                AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb));
                                return;
                            }
                            c1g0w2.LJII = true;
                            int iLIZIZ = c1g0w2.LIZIZ();
                            if (iLIZIZ != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("setSamiProperty failed, ret ");
                                sb2.append(iLIZIZ);
                                AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb2));
                                return;
                            }
                            SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
                            c1g0w2.LJIIIZ = sAMICoreBlock;
                            sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBuffer;
                            SAMICoreAudioBuffer sAMICoreAudioBuffer = new SAMICoreAudioBuffer();
                            c1g0w2.LJIIJ = sAMICoreAudioBuffer;
                            sAMICoreAudioBuffer.numberChannels = c1g0w2.LIZJ;
                            sAMICoreAudioBuffer.numberSamples = c1g0w2.LIZ;
                            sAMICoreAudioBuffer.isInterleave = 1;
                            c1g0w2.LJIIIZ.audioData = new SAMICoreAudioBuffer[]{sAMICoreAudioBuffer};
                            c1g0w2.LJJIII = true;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("AudioMetrics prepare success ");
                            sb3.append(c1g0w2.LJJIII);
                            AVLog.d("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb3));
                        }
                    }
                });
            }
            if (this.LJLLJ == null) {
                this.LJLLJ = new InterfaceC641770Ozc() { // from class: X.0Oz9
                    @Override // X.InterfaceC641770Ozc
                    public final String LIZ() {
                        C1G0W c1g0w2 = this.LIZ.LJLLILLLL;
                        if (c1g0w2 != null && c1g0w2.LJIIL != null) {
                            String string = c1g0w2.LJIIL.toString();
                            c1g0w2.LJJIIJZLJL.post(new ARunnableS351S0100000_15(c1g0w2, 11));
                            return string;
                        }
                        return "";
                    }
                };
            }
            this.LJIIIIZZ.LJFF(new WeakReference<>(this.LJLLJ));
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJIJIL(final JSONObject jSONObject, final Client.FrameType frameType) throws JSONException {
        if (jSONObject != null && frameType.ordinal() != 0) {
            if (this.LJIIJJI.LIZ != null && ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.LJIIJJI.LIZ.getLooper())) {
                this.LJIIJJI.LIZ.post(new Runnable() { // from class: X.0OzN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.c.LLJJIJIL(jSONObject, frameType);
                    }
                });
                return;
            }
            if (this.LJIIJJI.LJJIJIIJI == Config.MixStreamType.SERVER_MIX) {
                try {
                    if (this.LJJJJIZL == null) {
                        this.LJJJJIZL = jSONObject;
                    }
                    this.LJJJJIZL.put("dynamicLabel", "TTLive");
                    this.LJJJJIZL.put("frameType", frameType.ordinal());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "uaut1i", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (this.LJIIL.LJ) {
                    LJJIJIIJI(false, false);
                }
            }
            this.LJIIL.LIZJ = this.LJJJJIZL;
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLF(Boolean bool, String str) throws JSONException {
        C640920OyF c640920OyF;
        this.LJII.LJI("setLeaderSingerUid", String.format("mLeaderUid=%s,uid=%s", this.LJLIIL, str));
        if (!TextUtils.isEmpty(this.LJLIIL) && TextUtils.isEmpty(str) && LJIJJ()) {
            LLJLL(Client.ChorusRole.CHORUS_AUDIENCE, bool);
        }
        this.LJLIIL = str;
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.LJLJI)) {
            LJLLLL(this.LJLJI, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
        } else {
            String str2 = this.LJLIIL;
            if (str2 != this.LJLJI && this.LJLJJI == Client.ChorusRole.CHORUS_AUDIENCE) {
                LJLLLL(str2, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
            }
        }
        C641100OyX c641100OyX = this.LJIIL;
        if (c641100OyX != null && (c640920OyF = c641100OyX.LJIIJ) != null) {
            c640920OyF.LIZJ(str);
        }
        AVLog.iod("ClientImpl", String.format("setLeaderSingerUid mLeaderUid=%s,uid=%s", this.LJLIIL, str));
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIIL(C641890Ozo c641890Ozo, VideoSuperResolutionMode videoSuperResolutionMode) {
        StreamIndex streamIndex;
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("streamKey :");
        sb.append(c641890Ozo.toString());
        sb.append("mode :");
        sb.append(videoSuperResolutionMode.toString());
        c640610Oxk.LJI("setRemoteVideoSuperResolution", StringBuilderCache.release(sb));
        if (this.LIZJ != null) {
            String str = c641890Ozo.LIZ;
            String str2 = c641890Ozo.LIZIZ;
            if (c641890Ozo.LIZJ == Client.RTCStreamIndex.STREAM_INDEX_MAIN) {
                streamIndex = StreamIndex.STREAM_INDEX_MAIN;
            } else {
                streamIndex = StreamIndex.STREAM_INDEX_SCREEN;
            }
            return this.LIZJ.setRemoteVideoSuperResolution(new RemoteStreamKey(str, str2, streamIndex), videoSuperResolutionMode);
        }
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLLIILIL(final Config.ChorusCharacter chorusCharacter, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink updateMixedChorusRole role :");
        sb.append(chorusCharacter);
        sb.append(", main chorus id :");
        sb.append(str);
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
        C640610Oxk c640610Oxk = this.LJII;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("role :");
        sb2.append(chorusCharacter);
        sb2.append(", main chorus id :");
        sb2.append(str);
        c640610Oxk.LJI("updateMixedChorusRole", StringBuilderCache.release(sb2));
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OyC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C641090OyW c641090OyW = this.c;
                    C641020OyP c641020OyP = c641090OyW.LJIIJJI;
                    c641020OyP.LJJJIL = chorusCharacter;
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    c641020OyP.LJJJJI = str2;
                    c641090OyW.LJJIJIIJI(true, false);
                }
            });
            return 0;
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0114 A[Catch: all -> 0x0170, TryCatch #0 {, blocks: (B:32:0x0108, B:34:0x010c, B:35:0x0110, B:37:0x0114, B:38:0x011b, B:39:0x011f, B:41:0x0125, B:43:0x014b, B:42:0x0145), top: B:58:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125 A[Catch: all -> 0x0170, LOOP:0: B:39:0x011f->B:41:0x0125, LOOP_END, TryCatch #0 {, blocks: (B:32:0x0108, B:34:0x010c, B:35:0x0110, B:37:0x0114, B:38:0x011b, B:39:0x011f, B:41:0x0125, B:43:0x014b, B:42:0x0145), top: B:58:0x0108 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0145 A[Catch: all -> 0x0170, TryCatch #0 {, blocks: (B:32:0x0108, B:34:0x010c, B:35:0x0110, B:37:0x0114, B:38:0x011b, B:39:0x011f, B:41:0x0125, B:43:0x014b, B:42:0x0145), top: B:58:0x0108 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIJIIJI(boolean r15, final boolean r16) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641090OyW.LJJIJIIJI(boolean, boolean):boolean");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLL(Client.ChorusRole chorusRole, Boolean bool) throws JSONException {
        final boolean z = false;
        final boolean z2 = true;
        String str = String.format("isRealtimeChorusScene %b, from %s to %s", Boolean.valueOf(this.LJLIL), this.LJLJJI.toString(), chorusRole.toString());
        this.LJII.LJI("setRealTimeChorusRole", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRealTimeChorusRole ");
        sb.append(str);
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
        synchronized (this.LJLJJI) {
            if (this.LJLIL && this.LJLJJI != chorusRole) {
                this.LJLJJI = chorusRole;
                RTCRoomConfig rTCRoomConfig = new RTCRoomConfig(RoomProfile.CHORUS, false, false, true, false);
                if (chorusRole == Client.ChorusRole.LEADER_SINGER) {
                    if (!bool.booleanValue() || this.LJJZZI == null) {
                        LLJJJIL(rTCRoomConfig, this.LJFF, null, null, Client.RtcBusinessType.REAL_TIME_CHORUS, true);
                    }
                    AudioContentTypeConfig audioContentTypeConfig = new AudioContentTypeConfig();
                    audioContentTypeConfig.hasMic = true;
                    audioContentTypeConfig.hasScreenAudio = false;
                    audioContentTypeConfig.hasMediaPlayer = false;
                    LLILZLL(audioContentTypeConfig);
                    LJLLLL(this.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
                } else if (LJIJJ()) {
                    String str2 = this.LJLIIL;
                    final MediaStreamType mediaStreamType = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
                    LJJIJ(str2, false, mediaStreamType);
                    if (bool.booleanValue()) {
                        final String str3 = this.LJLIIL;
                        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oys
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RTCRoomEx rTCRoomEx = this.d.LJJZZI;
                                if (rTCRoomEx == null) {
                                    return;
                                }
                                if (z2) {
                                    rTCRoomEx.subscribeStream(str3, StreamIndex.STREAM_INDEX_3RD, mediaStreamType);
                                } else {
                                    rTCRoomEx.unsubscribeStream(str3, StreamIndex.STREAM_INDEX_3RD, mediaStreamType);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("updateSubRoomSubscribeByAnchor,  uid: ");
                                sb2.append(str3);
                                sb2.append("type: ");
                                sb2.append(mediaStreamType.toString());
                                AVLog.iod("ClientImpl", StringBuilderCache.release(sb2));
                            }
                        });
                    } else {
                        LLJJJIL(rTCRoomConfig, this.LJFF, null, null, Client.RtcBusinessType.REAL_TIME_CHORUS, false);
                    }
                    LLIZ();
                    LJLLLL(this.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
                } else if (chorusRole == Client.ChorusRole.CHORUS_AUDIENCE) {
                    if (bool.booleanValue()) {
                        rTCRoomConfig.isAutoSubscribeAudio = false;
                        if (this.LJJZZI == null) {
                            LLJJJIL(rTCRoomConfig, this.LJFF, null, null, Client.RtcBusinessType.REAL_TIME_CHORUS, false);
                        } else {
                            final String str4 = this.LJLIIL;
                            final MediaStreamType mediaStreamType2 = MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO;
                            C640690Oxs.LJFF(new Runnable() { // from class: X.0Oys
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RTCRoomEx rTCRoomEx = this.d.LJJZZI;
                                    if (rTCRoomEx == null) {
                                        return;
                                    }
                                    if (z) {
                                        rTCRoomEx.subscribeStream(str4, StreamIndex.STREAM_INDEX_3RD, mediaStreamType2);
                                    } else {
                                        rTCRoomEx.unsubscribeStream(str4, StreamIndex.STREAM_INDEX_3RD, mediaStreamType2);
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("updateSubRoomSubscribeByAnchor,  uid: ");
                                    sb2.append(str4);
                                    sb2.append("type: ");
                                    sb2.append(mediaStreamType2.toString());
                                    AVLog.iod("ClientImpl", StringBuilderCache.release(sb2));
                                }
                            });
                        }
                    } else {
                        LJLL();
                    }
                    LLIZ();
                    LJLLLL(this.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
                    LJJIJ(this.LJLIIL, true, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                }
                LLILLL(true);
                C640690Oxs.LJFF(new RunnableC641290Oyq(this, true));
                LJJIIZI(true);
                LJJIJIIJIL(true);
            }
        }
    }

    public final void LJJIJ(final String str, final boolean z, final MediaStreamType mediaStreamType) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RTCRoomImpl rTCRoomImpl = this.d.LJJLIIIJILLIZJL;
                if (rTCRoomImpl == null) {
                    return;
                }
                if (z) {
                    rTCRoomImpl.subscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, mediaStreamType);
                } else {
                    rTCRoomImpl.unsubscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, mediaStreamType);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMainRoomSubscribeState,  uid: ");
                sb.append(str);
                sb.append("type: ");
                sb.append(mediaStreamType.toString());
                AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILJILJ(final String str, final String str2, final boolean z) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iSubscribeStream;
                RTCRoomEx rTCRoomEx = this.d.LJJZZI;
                if (rTCRoomEx != null) {
                    if (z) {
                        iSubscribeStream = rTCRoomEx.unsubscribeStream(str, StreamIndex.STREAM_INDEX_3RD, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    } else {
                        iSubscribeStream = rTCRoomEx.subscribeStream(str, StreamIndex.STREAM_INDEX_3RD, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    }
                    AVLog.iod("ClientImpl", String.format("muteExRtcRoomRemoteAudioStream, interactId: %s, mute: %s, reason: %s, result: %s", str, Boolean.valueOf(z), str2, Integer.valueOf(iSubscribeStream)));
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJL(final Client.AudioFrameCallbackType audioFrameCallbackType, final int i, final C0P0R c0p0r) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyk
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 1;

            @Override // java.lang.Runnable
            public final void run() {
                C640610Oxk c640610Oxk = this.e.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", samle rate ");
                sb.append(i);
                sb.append(", channel count ");
                sb.append(this.b);
                sb.append(", observer ");
                sb.append(c0p0r);
                c640610Oxk.LJI("setAudioFrameObserver", StringBuilderCache.release(sb));
                C641090OyW c641090OyW = this.e;
                c641090OyW.LJJIFFI = c0p0r;
                c641090OyW.LJJIII = i;
                c641090OyW.LJJIIJ = this.b;
                AudioFrameCallbackMethod audioFrameCallbackMethodFromId = AudioFrameCallbackMethod.fromId(audioFrameCallbackType.value());
                C641090OyW c641090OyW2 = this.e;
                if (c641090OyW2.LJJIFFI == null && !c641090OyW2.LJJII) {
                    c641090OyW2.LIZJ.disableAudioFrameCallback(audioFrameCallbackMethodFromId);
                    this.e.LIZJ.registerAudioFrameObserver(null);
                } else {
                    c641090OyW2.LIZJ.enableAudioFrameCallback(audioFrameCallbackMethodFromId, new AudioFormat(AudioSampleRate.fromId(c641090OyW2.LJJIII), AudioChannel.fromId(this.e.LJJIIJ)));
                    C641090OyW c641090OyW3 = this.e;
                    c641090OyW3.LIZJ.registerAudioFrameObserver(c641090OyW3.LJLLL);
                }
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLIL(String str, C0CCD c0ccd, int i) {
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP != null) {
            ((ConcurrentHashMap) c641020OyP.LJJZZIII).put(str, c0ccd);
        }
        this.LJIIJJI.LJJJJLL = i;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LJIIIZ(final String str, final boolean z, final String str2) {
        final String strLIZ;
        C641020OyP c641020OyP = this.LJIIJJI;
        if (c641020OyP.LJJLIIIJLJLI) {
            strLIZ = C02AB.LIZ(c641020OyP.LJJLIIIJLLLLLLLZ);
        } else {
            strLIZ = null;
        }
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oyl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.debugTrace(str, Boolean.valueOf(z));
                C640610Oxk c640610Oxk = this.e.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(", interactId ");
                sb.append(str);
                sb.append(", mute ");
                sb.append(z);
                c640610Oxk.LJII("muteRemoteAudioStream", StringBuilderCache.release(sb), str2, strLIZ);
                RTCRoomImpl rTCRoomImpl = this.e.LJJLIIIJILLIZJL;
                if (rTCRoomImpl != null) {
                    if (z) {
                        rTCRoomImpl.unsubscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    } else {
                        rTCRoomImpl.subscribeStream(str, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    }
                }
                this.e.LJJIJIIJI(false, false);
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLLL(ByteBuffer byteBuffer, long j, Object... objArr) {
        if (this.LJJLJ) {
            LJIL();
            C640860Oy9 c640860Oy9 = this.LLD;
            if (c640860Oy9 != null) {
                c640860Oy9.LIZIZ(byteBuffer, 16, 16, j, true, objArr);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // com.bytedance.android.livelinksdk.Client
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJI(final java.lang.String r8, final int r9, final java.lang.String r10) {
        /*
            r7 = this;
            r4 = r10
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r2 = r7
            if (r0 != 0) goto L1f
            X.0OyP r1 = r2.LJIIJJI
            boolean r0 = r1.LJJLIIIJLJLI
            if (r0 == 0) goto L1f
            int r0 = r1.LJJLIIIJLLLLLLLZ
            java.lang.String r6 = X.C02AB.LIZ(r0)
        L14:
            X.0Oyn r1 = new X.0Oyn
            r5 = r9
            r3 = r8
            r1.<init>()
            X.C640690Oxs.LJFF(r1)
            return
        L1f:
            r6 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C641090OyW.LJLJI(java.lang.String, int, java.lang.String):void");
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJILLL(String str, IVideoSink iVideoSink, VideoPixelFormat videoPixelFormat) {
        if (this.LIZJ.getWTNStream() != null) {
            AVLog.ioi("ClientImpl", "setupRemoteVideoRender after receive onUserJoined");
            if (this.LIZJ != null) {
                RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
                remoteVideoSinkConfig.pixelFormat = videoPixelFormat;
                this.LIZJ.getWTNStream().setWTNRemoteVideoSink(str, iVideoSink, remoteVideoSinkConfig);
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final int LLJJLIIIJLLLLLLLZ(final String str, final Client.RTCWaterMarkRegion rTCWaterMarkRegion, long j) {
        int i;
        Bitmap bitmap;
        if (str != null && !str.isEmpty()) {
            if (rTCWaterMarkRegion == null) {
                AVLog.ioe("ClientImpl", "addWaterMarkWithId region param error, region is null");
                return -1;
            }
            double d = rTCWaterMarkRegion.LIZ;
            if (d >= 0.0d && d <= 1.0d) {
                double d2 = rTCWaterMarkRegion.LIZIZ;
                if (d2 >= 0.0d && d2 <= 1.0d) {
                    double d3 = rTCWaterMarkRegion.LIZJ;
                    if (d3 >= 0.0d && d3 <= 1.0d) {
                        double d4 = rTCWaterMarkRegion.LIZLLL;
                        if (d4 >= 0.0d && d4 <= 1.0d) {
                            double d5 = rTCWaterMarkRegion.LJFF;
                            if (d5 >= 0.0d && d5 <= 1.0d && (i = rTCWaterMarkRegion.LJ) >= 0 && i <= 100 && ((bitmap = rTCWaterMarkRegion.LJII) == null || bitmap.getConfig() == Bitmap.Config.ARGB_8888)) {
                                C640610Oxk c640610Oxk = this.LJII;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("waterMarkId: ");
                                sb.append(str);
                                sb.append(", params: ");
                                sb.append(rTCWaterMarkRegion.toString());
                                sb.append(", pts: ");
                                sb.append(j);
                                c640610Oxk.LJI("addWaterMarkWithId", StringBuilderCache.release(sb));
                                C640690Oxs.LJFF(new Runnable() { // from class: X.0Oz6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C641090OyW c641090OyW = this.c;
                                        if (c641090OyW.LJJLIIIIJ == null) {
                                            c641090OyW.LJJLIIIIJ = new HashMap();
                                        }
                                        if (this.c.LJJLIIIIJ.containsKey(str)) {
                                            Client.RTCWaterMarkRegion rTCWaterMarkRegion2 = rTCWaterMarkRegion;
                                            if (rTCWaterMarkRegion2.LJII == null) {
                                                rTCWaterMarkRegion2.LJII = this.c.LJJLIIIIJ.get(str).LJII;
                                            }
                                        }
                                        this.c.LJJLIIIIJ.put(str, rTCWaterMarkRegion);
                                    }
                                });
                                return 0;
                            }
                        }
                    }
                }
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addWaterMarkWithId region param error, region: ");
            sb2.append(rTCWaterMarkRegion.toString());
            AVLog.ioe("ClientImpl", StringBuilderCache.release(sb2));
            return -1;
        }
        AVLog.ioe("ClientImpl", "addWaterMarkWithId region param error, waterMarkId invalid");
        return -1;
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLILL(int i, int i2, int i3, int i4) throws JSONException {
        if (this.LIZJ != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("rate_kbps_min", i);
                jSONObject.put("rate_kbps_init", i2);
                jSONObject.put("rate_kbps_max", i3);
                jSONObject.put("rate_kbps_contain_screen_min", i4);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("contrains_param", jSONObject);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("rtc.net_bandwidth_competition", jSONObject2);
                AVLog.ioi("ClientImpl", O.C("setNetBandwidthCompetitionContrainsParam json: ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)));
                this.LIZJ.setRuntimeParameters(jSONObject3);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "setNetBandwidthCompetitionContrainsParam", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJLILLLLZIIL(final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5) {
        if (this.LIZJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RTCEngineProxy rTCEngineProxy = this.f.LIZJ;
                    if (rTCEngineProxy != null) {
                        rTCEngineProxy.setCellularEnhancement(new MediaTypeEnhancementConfig(z, z2, z3, z4, z5));
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLLFFI(final String str, final StreamIndex streamIndex, final int i, final int i2, final int i3) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Ozp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.f.LJJLIIIJILLIZJL == null) {
                    return;
                }
                this.f.LJJLIIIJILLIZJL.setRemoteVideoConfig(str, streamIndex, new RemoteVideoConfig(i, i2, i3));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setRemoteVideoConfig,  uid: ");
                sb.append(str);
                sb.append("streamIndex: ");
                sb.append(streamIndex);
                sb.append(" width: ");
                sb.append(i);
                sb.append(" height: ");
                sb.append(i2);
                AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJJIL(RTCRoomConfig rTCRoomConfig, C641780Ozd c641780Ozd, C644630PAc c644630PAc, C643370P5g c643370P5g, Client.RtcBusinessType rtcBusinessType, boolean z) {
        if (c641780Ozd != null && this.LIZJ != null) {
            this.LJI = rtcBusinessType;
            C640690Oxs.LJFF(new RunnableC641410Oz2(this, c641780Ozd, c644630PAc, rtcBusinessType, c643370P5g, z, rTCRoomConfig));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinExRTCRoom param error businessType = ");
        sb.append(rtcBusinessType);
        sb.append(" mRtcEngine: ");
        sb.append(this.LIZJ);
        AVLog.ioe("ClientImpl", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livelinksdk.Client
    public final void LLJJJ(EGLContext eGLContext, int i, boolean z, float[] fArr, int i2, int i3, long j, Object... objArr) {
        if (this.LJJLJ) {
            LJIL();
            C640860Oy9 c640860Oy9 = this.LLD;
            if (c640860Oy9 != null) {
                c640860Oy9.LIZ(eGLContext, i, z, fArr, i2, i3, j, true, objArr);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v24, types: [X.0P0Q] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0OxP] */
    public C641090OyW(C641990Ozy c641990Ozy, C641020OyP c641020OyP, C639830OwU c639830OwU, C639880OwZ c639880OwZ, C639940Owf c639940Owf, C639930Owe c639930Owe, C639860OwX c639860OwX, C640670Oxq c640670Oxq) throws JSONException {
        RTCEngineEx rTCEngineEx;
        this.LJJIJIIJIL = false;
        this.LJJJJJ = false;
        this.LJJLJLI = 10;
        VideoPixelFormat videoPixelFormat = VideoPixelFormat.I420;
        this.LJJZ = videoPixelFormat;
        this.LJL = false;
        this.LJLI = false;
        this.LJLIIIL = new ArrayList();
        this.LJLIL = false;
        this.LJLILLLLZI = false;
        this.LJLJJI = Client.ChorusRole.UNKNOWN;
        this.LJLJJL = 20;
        this.LJLJJLL = 64000;
        this.LJLJL = 1;
        this.LJLJLJ = 1;
        this.LJLJLLL = -1;
        this.LJLL = -1;
        this.LJLLI = new CopyOnWriteArrayList();
        this.LJLLL = new IAudioFrameObserver() { // from class: X.0P0Q
            public long LIZ;

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onCaptureMixedAudioFrame(IAudioFrame iAudioFrame) {
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onPlaybackAudioFrame(IAudioFrame iAudioFrame) {
                C0P0R c0p0r = this.LIZIZ.LJJIFFI;
                if (c0p0r != null) {
                    c0p0r.LIZIZ();
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onMixedAudioFrame(IAudioFrame iAudioFrame) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.LIZ > 20000) {
                    AVLog.w("ClientImpl", "onMixedAudioFrame");
                    this.LIZ = jCurrentTimeMillis;
                }
                C0P0R c0p0r = this.LIZIZ.LJJIFFI;
                if (c0p0r != null && c0p0r.LIZLLL()) {
                    ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                    iAudioFrame.data_size();
                    iAudioFrame.sample_rate().value();
                    iAudioFrame.channel().value();
                    iAudioFrame.timestamp_us();
                    c0p0r.LIZ(dataBuffer);
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRecordAudioFrame(IAudioFrame iAudioFrame) {
                TransmitHandler transmitHandler;
                C1G0W c1g0w = this.LIZIZ.LJLLILLLL;
                if (c1g0w != null) {
                    C641020OyP c641020OyP2 = this.LIZIZ.LJIIJJI;
                    if (c1g0w.LJIJI && c1g0w.LJJIII && !c641020OyP2.LJIL.contains(Integer.valueOf(c641020OyP2.LJIILJJIL.getValue()))) {
                        if (c1g0w.LJJIIZ == null) {
                            c1g0w.LJJIIZ = new ARunnableS181S0200000_50(c1g0w, iAudioFrame, 4);
                        }
                        if (ThreadMethodProxy.isAlive(c1g0w.LJJIIJ) && (transmitHandler = c1g0w.LJJIIJZLJL) != null) {
                            transmitHandler.post(c1g0w.LJJIIZ);
                        }
                    }
                }
                C0P0R c0p0r = this.LIZIZ.LJJIFFI;
                if (c0p0r != null && c0p0r.LJFF()) {
                    c0p0r.LJ(iAudioFrame.data_size(), iAudioFrame.sample_rate().value(), iAudioFrame.channel().value(), iAudioFrame.timestamp_us(), iAudioFrame.getDataBuffer());
                }
            }

            @Override // com.ss.bytertc.engine.IAudioFrameObserver
            public final void onRemoteUserAudioFrame(RemoteStreamKey remoteStreamKey, IAudioFrame iAudioFrame) {
                C0P0R c0p0r = this.LIZIZ.LJJIFFI;
                if (c0p0r != null && c0p0r.LJI() && remoteStreamKey != null) {
                    String str = remoteStreamKey.userId;
                    ByteBuffer dataBuffer = iAudioFrame.getDataBuffer();
                    iAudioFrame.data_size();
                    iAudioFrame.sample_rate().value();
                    iAudioFrame.channel().value();
                    iAudioFrame.timestamp_us();
                    c0p0r.LIZJ(str, dataBuffer);
                }
            }
        };
        C640450OxU c640450OxU = new C640450OxU(this);
        this.LJLLLL = c640450OxU;
        this.LJLLLLLL = new AbstractC641380Oyz() { // from class: X.0Oza
        };
        this.LJLZ = new IRTCRoomEventHandlerEx() { // from class: X.0Oyb
            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onStreamStateChanged(StreamKey streamKey, int i, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStreamStateChanged: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserUnpublishStream(RemoteStreamKey remoteStreamKey, MediaStreamType mediaStreamType, StreamRemoveReason streamRemoveReason) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserUnpublishStream: RemoteStreamKey: ");
                sb.append(remoteStreamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                if (remoteStreamKey.getStreamIndex() == StreamIndex.STREAM_INDEX_MAIN) {
                    String userId = remoteStreamKey.getUserId();
                    AVLog.debugTrace(userId, mediaStreamType);
                    this.LIZ.LJLLLLLL.LJIIIIZZ(userId, mediaStreamType, streamRemoveReason);
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO) {
                        C641090OyW c641090OyW = this.LIZ;
                        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 16, 0L, userId, Boolean.TRUE);
                        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamAudio", userId);
                    }
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO) {
                        C641090OyW c641090OyW2 = this.LIZ;
                        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 15, 0L, userId, Boolean.TRUE);
                        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamVideo", userId);
                        this.LIZ.LJJIJIIJI(true, false);
                    }
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH) {
                        C641090OyW c641090OyW3 = this.LIZ;
                        C640450OxU c640450OxU2 = c641090OyW3.LJLLLL;
                        Boolean bool = Boolean.TRUE;
                        c640450OxU2.LJJLJLI(c641090OyW3, 16, 0L, userId, bool);
                        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamAudio", userId);
                        C641090OyW c641090OyW4 = this.LIZ;
                        c641090OyW4.LJLLLL.LJJLJLI(c641090OyW4, 15, 0L, userId, bool);
                        this.LIZ.LJII.LJIIL(1, "onUserUnPublishStreamVideo", userId);
                        this.LIZ.LJJIJIIJI(true, false);
                    }
                }
                C641090OyW c641090OyW5 = this.LIZ;
                if (c641090OyW5.LJLIL && !TextUtils.isEmpty(c641090OyW5.LJLIIL) && remoteStreamKey.getUserId().equals(this.LIZ.LJLIIL)) {
                    C641090OyW c641090OyW6 = this.LIZ;
                    if (c641090OyW6.LJLJJI == Client.ChorusRole.CHORUS_AUDIENCE) {
                        c641090OyW6.LJLLLL(c641090OyW6.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_OFF);
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandlerEx
            public final void onUserPublishStream(RemoteStreamKey remoteStreamKey, boolean z, MediaStreamType mediaStreamType) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserPublishStream: RemoteStreamKey: ");
                sb.append(remoteStreamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                if (remoteStreamKey.getStreamIndex() == StreamIndex.STREAM_INDEX_MAIN) {
                    String userId = remoteStreamKey.getUserId();
                    this.LIZ.LJLLLLLL.LJII(userId, mediaStreamType);
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO) {
                        C641090OyW c641090OyW = this.LIZ;
                        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 16, 0L, userId, Boolean.FALSE);
                        this.LIZ.LJII.LJIIL(0, "onUserPublishStreamAudio", userId);
                    }
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO) {
                        C641090OyW c641090OyW2 = this.LIZ;
                        c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 15, 0L, userId, Boolean.FALSE);
                        this.LIZ.LJII.LJIIL(0, "onUserPublishStreamVideo", userId);
                        this.LIZ.LJJIJIIJI(true, false);
                    }
                    if (mediaStreamType == MediaStreamType.RTC_MEDIA_STREAM_TYPE_BOTH) {
                        C641090OyW c641090OyW3 = this.LIZ;
                        C640450OxU c640450OxU2 = c641090OyW3.LJLLLL;
                        Boolean bool = Boolean.FALSE;
                        c640450OxU2.LJJLJLI(c641090OyW3, 16, 0L, userId, bool);
                        this.LIZ.LJII.LJIIL(0, "onUserPublishStreamAudio", userId);
                        C641090OyW c641090OyW4 = this.LIZ;
                        c641090OyW4.LJLLLL.LJJLJLI(c641090OyW4, 15, 0L, userId, bool);
                        this.LIZ.LJII.LJIIL(0, "onUserPublishStreamVideo", userId);
                        this.LIZ.LJJIJIIJI(true, false);
                    }
                }
                C641090OyW c641090OyW5 = this.LIZ;
                if (c641090OyW5.LJLIL && !TextUtils.isEmpty(c641090OyW5.LJLIIL) && remoteStreamKey.getUserId().equals(this.LIZ.LJLIIL)) {
                    C641090OyW c641090OyW6 = this.LIZ;
                    if (c641090OyW6.LJLJJI == Client.ChorusRole.CHORUS_AUDIENCE) {
                        c641090OyW6.LJLLLL(c641090OyW6.LJLIIL, AudioAlignmentMode.AUDIO_ALIGNMENT_MODE_AUDIOMIXING);
                    }
                    C641090OyW c641090OyW7 = this.LIZ;
                    if (c641090OyW7.LJLJJI == Client.ChorusRole.VICE_SINGER) {
                        c641090OyW7.LJJIJ(c641090OyW7.LJLIIL, false, MediaStreamType.RTC_MEDIA_STREAM_TYPE_AUDIO);
                    }
                }
                if (z) {
                    if (!this.LIZ.LJJLI.booleanValue() && !remoteStreamKey.userId.isEmpty()) {
                        this.LIZ.LJJLIIIJILLIZJL.subscribeStream(remoteStreamKey.userId, StreamIndex.STREAM_INDEX_SCREEN, mediaStreamType);
                    } else {
                        this.LIZ.LJJLIIIJILLIZJL.unsubscribeStream(remoteStreamKey.userId, StreamIndex.STREAM_INDEX_SCREEN, mediaStreamType);
                    }
                }
            }
        };
        this.LJZ = new C641110OyY(this);
        this.LJZI = new IRTCEngineEventHandlerEx() { // from class: X.0Oya
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onSimulcastSubscribeFallback(StreamKey streamKey, RemoteStreamSwitch remoteStreamSwitch) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSimulcastSubscribeFallback: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                this.LIZ.LJLLLLLL.getClass();
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onLocalStreamStats(StreamIndex streamIndex, LocalStreamStats localStreamStats) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLocalStreamStats: StreamKey: ");
                sb.append(streamIndex.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                if (streamIndex == StreamIndex.STREAM_INDEX_MAIN) {
                    this.LIZ.LJLLLLLL.getClass();
                    C641220Oyj c641220Oyj = this.LIZ.LJIIIIZZ;
                    int i = localStreamStats.txQuality;
                    C641280Oyp c641280Oyp = c641220Oyj.LIZ;
                    if (c641280Oyp != null) {
                        synchronized (c641280Oyp) {
                            c641280Oyp.LJIIJ = i;
                        }
                    }
                    this.LIZ.LJIIIIZZ.LJ(localStreamStats.videoStats);
                    this.LIZ.LJIIIIZZ.LIZJ();
                    C641090OyW c641090OyW = this.LIZ;
                    InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
                    if (interfaceC640760Oxz != null) {
                        String str = c641090OyW.LJJJJZI;
                        ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, str, 12, str, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
                    }
                    C641090OyW c641090OyW2 = this.LIZ;
                    c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 12, 0L, c641090OyW2.LJJJJZI, Integer.valueOf(localStreamStats.txQuality), Integer.valueOf(localStreamStats.rxQuality));
                } else if (localStreamStats == null) {
                    return;
                }
                LocalAudioStats localAudioStats = localStreamStats.audioStats;
                if (localAudioStats != null) {
                    int i2 = localAudioStats.audioDeviceLoopDelay;
                    C641090OyW c641090OyW3 = this.LIZ;
                    InterfaceC316300CLh interfaceC316300CLh = c641090OyW3.LJJJZ;
                    if (interfaceC316300CLh != null) {
                        interfaceC316300CLh.LJJLJLI(c641090OyW3, 18, 0L, c641090OyW3.LJJJJZI, Integer.valueOf(i2));
                    }
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onRemoteStreamStats(StreamKey streamKey, RemoteStreamStats remoteStreamStats) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRemoteStreamStats: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                if (streamKey.getStreamIndex() == StreamIndex.STREAM_INDEX_MAIN) {
                    this.LIZ.LJLLLLLL.getClass();
                    RemoteUserStatistics remoteUserStatistics = this.LIZ.LJIIIIZZ.LIZIZ;
                    if (remoteUserStatistics != null) {
                        remoteUserStatistics.onRemoteVideoStats(remoteStreamStats);
                    }
                    RemoteUserStatistics remoteUserStatistics2 = this.LIZ.LJIIIIZZ.LIZIZ;
                    if (remoteUserStatistics2 != null) {
                        remoteUserStatistics2.onRemoteAudioStats(remoteStreamStats);
                    }
                    C641090OyW c641090OyW = this.LIZ;
                    InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
                    if (interfaceC640760Oxz != null) {
                        ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 12, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
                    }
                    C641090OyW c641090OyW2 = this.LIZ;
                    c641090OyW2.LJLLLL.LJJLJLI(c641090OyW2, 12, 0L, remoteStreamStats.uid, Integer.valueOf(remoteStreamStats.txQuality), Integer.valueOf(remoteStreamStats.rxQuality));
                    C641090OyW c641090OyW3 = this.LIZ;
                    c641090OyW3.LJLLLL.LJJLJLI(c641090OyW3, 1, remoteStreamStats.audioStats.jitterBufferDelay, new Object[0]);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onAudioFramePlayStateChanged(StreamKey streamKey, String str, FirstFramePlayState firstFramePlayState) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioFramePlayStateChanged: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onAudioFrameSendStateChanged(StreamKey streamKey, String str, FirstFrameSendState firstFrameSendState) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioFrameSendStateChanged: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onVideoFramePlayStateChanged(StreamKey streamKey, String str, FirstFramePlayState firstFramePlayState) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoFramePlayStateChanged: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onVideoFrameSendStateChanged(StreamKey streamKey, String str, FirstFrameSendState firstFrameSendState) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoFrameSendStateChanged: StreamKey: ");
                sb.append(streamKey.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onPerformanceAlarms(StreamIndex streamIndex, PerformanceAlarmMode performanceAlarmMode, PerformanceAlarmReason performanceAlarmReason, SourceWantedData sourceWantedData) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPerformanceAlarms: StreamKey: ");
                sb.append(streamIndex.toString());
                AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
                if (streamIndex == StreamIndex.STREAM_INDEX_MAIN) {
                    C641090OyW c641090OyW = this.LIZ;
                    InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
                    if (interfaceC640760Oxz != null) {
                        ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 12, Integer.valueOf(sourceWantedData.width), Integer.valueOf(sourceWantedData.height), Integer.valueOf(sourceWantedData.frameRate));
                    }
                    C641090OyW c641090OyW2 = this.LIZ;
                    C640450OxU c640450OxU2 = c641090OyW2.LJLLLL;
                    if (c640450OxU2 != null) {
                        c640450OxU2.LJJLJLI(c641090OyW2, 13, 0L, Integer.valueOf(sourceWantedData.width), Integer.valueOf(sourceWantedData.height), Integer.valueOf(sourceWantedData.frameRate));
                    }
                }
            }
        };
        this.LJZL = new C641120OyZ(this);
        IWTNStreamEventHandler iWTNStreamEventHandler = new IWTNStreamEventHandler() { // from class: X.0Oyh
            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStats(String str, RemoteAudioStats remoteAudioStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStats(String str, RemoteVideoStats remoteVideoStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteAudioFrame(final String str) {
                AVLog.debugTrace(str);
                AVLog.ioi("ClientImpl", "onFirstPublicStreamAudioFrame");
                this.LIZ.LJLLLLLL.getClass();
                C641090OyW c641090OyW = this.LIZ;
                c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 505, 0L, str);
                final C640610Oxk c640610Oxk = this.LIZ.LJII;
                c640610Oxk.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C640690Oxs.LJ(new Runnable() { // from class: X.0Ore
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_engine_callback");
                        if (jSONObjectLIZ == null) {
                            return;
                        }
                        try {
                            jSONObjectLIZ.put("callback_name", "onFirstPublicStreamAudioFrame").put("publicStreamId", str);
                            c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$39", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteVideoFrameDecoded(final String str, final VideoFrameInfo videoFrameInfo) {
                AVLog.debugTrace(str, videoFrameInfo.toString());
                AVLog.ioi("ClientImpl", "onFirstPublicStreamVideoFrameDecoded");
                this.LIZ.LJLLLLLL.getClass();
                C641090OyW c641090OyW = this.LIZ;
                c641090OyW.LJLLLL.LJJLJLI(c641090OyW, BuildConfig.VERSION_CODE, 0L, str, videoFrameInfo);
                final C640610Oxk c640610Oxk = this.LIZ.LJII;
                c640610Oxk.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C640690Oxs.LJ(new Runnable() { // from class: X.0Orh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_engine_callback");
                        if (jSONObjectLIZ == null) {
                            return;
                        }
                        try {
                            jSONObjectLIZ.put("callback_name", "onFirstPublicStreamVideoFrameDecoded").put("publicStreamId", str).put("videoInfo", videoFrameInfo.toString());
                            c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$38", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, DataMessageSourceType dataMessageSourceType) {
                this.LIZ.LJLLLLLL.getClass();
                C641090OyW c641090OyW = this.LIZ;
                c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 503, 0L, str, byteBuffer, Integer.valueOf(dataMessageSourceType.value()));
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPlayStateChanged(final String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i) {
                AVLog.debugTrace(str, Integer.valueOf(wTNPlayStateChangeReason.value()));
                final C640610Oxk c640610Oxk = this.LIZ.LJII;
                final int iValue = wTNPlayStateChangeReason.value();
                final int iValue2 = wTNPlayState2.value();
                c640610Oxk.getClass();
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C640690Oxs.LJ(new Runnable() { // from class: X.0Org
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ String b = "onWTNVideoSubscribeStateChanged";

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_engine_callback");
                        if (jSONObjectLIZ == null) {
                            return;
                        }
                        try {
                            jSONObjectLIZ.put("message", this.b).put("publicStreamId", str).put("stateCode", iValue2).put("errCode", iValue);
                            c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$36", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                        }
                    }
                });
                C641090OyW c641090OyW = this.LIZ;
                c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 502, 0L, str, Integer.valueOf(wTNPlayStateChangeReason.value()));
            }
        };
        this.LL = new InterfaceC640370OxM() { // from class: X.0OxP
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00fc  */
            @Override // X.InterfaceC640370OxM
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onFirstVideoRenderEvent(java.lang.String r32, int r33, int r34) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 534
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C640400OxP.onFirstVideoRenderEvent(java.lang.String, int, int):void");
            }
        };
        this.LLD = new C640860Oy9(this);
        this.LLF = new C640050Owq(this);
        AVLog.debugTrace(new Object[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<init> ");
        sb.append(this);
        sb.append(" rtcExtInfo:");
        sb.append(c641020OyP.LIZLLL);
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
        this.LIZ = c640670Oxq.LIZIZ;
        this.LJIIIZ = false;
        this.LJIIJ = false;
        this.LIZIZ = c640670Oxq;
        this.LJIIJJI = c641020OyP;
        this.LJJL = c639860OwX;
        this.LIZLLL = c641990Ozy;
        RTCEngineProxy rTCEngineProxyLJIIIIZZ = c641990Ozy.LJIIIIZZ();
        this.LIZJ = rTCEngineProxyLJIIIIZZ;
        c641990Ozy.LJIILL(c641020OyP.LIZLLL);
        C641990Ozy c641990Ozy2 = this.LIZLLL;
        IRTCEngineEventHandler iRTCEngineEventHandler = this.LJZL;
        c641990Ozy2.getClass();
        C643340P5d c643340P5d = new C643340P5d(iRTCEngineEventHandler, c641990Ozy2);
        c641990Ozy2.LJIIJJI = c643340P5d;
        c641990Ozy2.LJIILL.setRtcVideoEventHandler(c643340P5d);
        final IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx = this.LJZI;
        IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx2 = new IRTCEngineEventHandlerEx(iRTCEngineEventHandlerEx) { // from class: X.0P5f
            public final WeakReference<IRTCEngineEventHandlerEx> LIZ;

            public final IRTCEngineEventHandlerEx LIZ() {
                WeakReference<IRTCEngineEventHandlerEx> weakReference = this.LIZ;
                if (weakReference == null) {
                    return null;
                }
                return weakReference.get();
            }

            {
                this.LIZ = new WeakReference<>(iRTCEngineEventHandlerEx);
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onLocalStreamStats(StreamIndex streamIndex, LocalStreamStats localStreamStats) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onLocalStreamStats(streamIndex, localStreamStats);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onRemoteStreamStats(StreamKey streamKey, RemoteStreamStats remoteStreamStats) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onRemoteStreamStats(streamKey, remoteStreamStats);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onSimulcastSubscribeFallback(StreamKey streamKey, RemoteStreamSwitch remoteStreamSwitch) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onSimulcastSubscribeFallback(streamKey, remoteStreamSwitch);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onAudioFramePlayStateChanged(StreamKey streamKey, String str, FirstFramePlayState firstFramePlayState) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onAudioFramePlayStateChanged(streamKey, str, firstFramePlayState);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onAudioFrameSendStateChanged(StreamKey streamKey, String str, FirstFrameSendState firstFrameSendState) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onAudioFrameSendStateChanged(streamKey, str, firstFrameSendState);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onVideoFramePlayStateChanged(StreamKey streamKey, String str, FirstFramePlayState firstFramePlayState) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onVideoFramePlayStateChanged(streamKey, str, firstFramePlayState);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onVideoFrameSendStateChanged(StreamKey streamKey, String str, FirstFrameSendState firstFrameSendState) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onVideoFrameSendStateChanged(streamKey, str, firstFrameSendState);
                }
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx
            public final void onPerformanceAlarms(StreamIndex streamIndex, PerformanceAlarmMode performanceAlarmMode, PerformanceAlarmReason performanceAlarmReason, SourceWantedData sourceWantedData) {
                IRTCEngineEventHandlerEx iRTCEngineEventHandlerExLIZ = LIZ();
                if (iRTCEngineEventHandlerExLIZ != null) {
                    iRTCEngineEventHandlerExLIZ.onPerformanceAlarms(streamIndex, performanceAlarmMode, performanceAlarmReason, sourceWantedData);
                }
            }
        };
        RTCEngineProxy rTCEngineProxy = c641990Ozy.LJIILL;
        if (rTCEngineProxy != null && rTCEngineProxy.LIZ && (rTCEngineEx = RTCEngineProxy.LIZIZ) != null) {
            rTCEngineEx.setRtcVideoEventHandlerEx(iRTCEngineEventHandlerEx2);
        }
        IWTNStream wTNStream = rTCEngineProxyLJIIIIZZ.getWTNStream();
        this.LJJZZIII = wTNStream;
        if (wTNStream != null) {
            wTNStream.setWTNStreamEventHandler(iWTNStreamEventHandler);
        }
        C641780Ozd c641780OzdLJIIIZ = c641990Ozy.LJIIIZ();
        this.LJ = c641780OzdLJIIIZ;
        this.LJJJJZI = c641780OzdLJIIIZ.LJFF;
        this.LJII = new C640610Oxk(c641780OzdLJIIIZ, this.LJIIJJI, c640670Oxq);
        C641020OyP c641020OyP2 = this.LJIIJJI;
        C641220Oyj c641220Oyj = new C641220Oyj(c641020OyP2.LIZIZ, c641020OyP2);
        this.LJIIIIZZ = c641220Oyj;
        this.LJJLIIIJILLIZJL = c641990Ozy.LJ();
        C0P5Y c0p5y = new C0P5Y(this.LJZ);
        RTCRoomImpl rTCRoomImpl = this.LJJLIIIJILLIZJL;
        if (rTCRoomImpl != null) {
            rTCRoomImpl.setRTCRoomEventHandler(c0p5y);
            this.LJJLIIIJILLIZJL.setRTCRoomEventHandlerEx(new C0P2C(this.LJLZ));
        }
        this.LJIIL = new C641100OyX(this, c641020OyP, rTCEngineProxyLJIIIIZZ, this.LJII, c641220Oyj, this.LJZL, this.LJ, c640670Oxq, c640450OxU, c641990Ozy);
        this.LJIILL = c639830OwU;
        this.LJIILLIIL = c639940Owf;
        this.LJIIZILJ = c639880OwZ;
        this.LJIJ = c639930Owe;
        this.LJJJJLI = this.LJIIJJI.LJJIZ;
        this.LJJJI = new C626850ObY();
        this.LJJLIIIIJ = new HashMap();
        this.LJJLIIIJJI = this.LJ.LIZLLL;
        setAudioScenario(3);
        this.LJJLJLI = c641020OyP.LJJZ;
        this.LJJJJJ = false;
        if (c640670Oxq.LJIJ) {
            this.LJJZ = VideoPixelFormat.UNKNOWN;
        } else {
            this.LJJZ = videoPixelFormat;
        }
        if (c640670Oxq.LJIJI) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("rtc.audio_enable_pitch_vad", false);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.cli1", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.LIZJ.setRuntimeParameters(jSONObject);
        }
        this.LJJIJIIJIL = false;
    }
}
