package X;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter;
import com.bytedance.grecorder.audio.unity.UnityAudioSource;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.api.IRecorderListener;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.grecorder.codec.UnityMediaCodecEncoder;
import com.bytedance.grecorder.muxer.AndroidMP4Muxer;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.recorder.RecorderEvent;
import com.bytedance.scx.recorder.RecorderType;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799570woy implements InterfaceC1800180wpx {
    public static AndroidMP4Muxer LIZIZ;
    public static UnityMediaCodecEncoder LIZJ;
    public static AudioConfig LIZLLL;
    public static boolean LJFF;
    public static boolean LJI;
    public static boolean LJII;
    public static TransmitHandler LJIIIIZZ;
    public static final IAppContextAbility LJIIIZ;
    public static final C1799570woy LIZ = new C1799570woy();
    public static final Object LJ = new Object();

    public final void LIZJ() {
        C19802412Tb.LIZ("V1GameRecorder", "pauseRecording");
    }

    public final void LJ() {
        C19802412Tb.LIZ("V1GameRecorder", "resumeRecording");
    }

    public final void LIZIZ() {
        C19802412Tb.LIZ("V1GameRecorder", "onOrientationChanged");
        UnityRecorderAdapter.reset();
    }

    static {
        IAppContextAbility iAppContextAbilityLIZ = AppContextAbility.LIZ();
        Intrinsics.checkNotNull(iAppContextAbilityLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppContextAbility");
        LJIIIZ = iAppContextAbilityLIZ;
    }

    public final void LJI() {
        C19802412Tb.LIZ("V1GameRecorder", "stopRecord");
        if (LJFF) {
            LJFF = false;
            UnityRecorderAdapter.getInstance().disableUnityVoice();
            UnityRecorderAdapter.getInstance().stopRecord();
        }
    }

    public final void LIZLLL() {
        if (LJFF) {
            UnityRecorderAdapter unityRecorderAdapter = UnityRecorderAdapter.getInstance();
            if (unityRecorderAdapter != null) {
                unityRecorderAdapter.disableUnityVoice();
            }
            UnityRecorderAdapter unityRecorderAdapter2 = UnityRecorderAdapter.getInstance();
            if (unityRecorderAdapter2 != null) {
                unityRecorderAdapter2.stopRecord();
            }
        }
        AndroidMP4Muxer androidMP4Muxer = LIZIZ;
        if (androidMP4Muxer != null) {
            androidMP4Muxer.reset();
        }
        LIZJ = null;
        LIZIZ = null;
        LJIIIIZZ = null;
        C19802412Tb.LIZ("V1GameRecorder", BuildConfig.BUILD_TYPE);
    }

    public final void LIZ() {
        if (LJII) {
            return;
        }
        try {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "V1GameRecorder_init_mHandler");
            LJIIIIZZ = transmitHandler;
            RecorderLog.LIZLLL = true;
            RecorderLog.setLogger(new RecorderLog.ILogger() { // from class: X.0wp7
                @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
                public final int d(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C19802412Tb.LIZLLL(tag, msg);
                    return 0;
                }

                @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
                public final int e(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C19802412Tb.LIZIZ(tag, msg);
                    return 0;
                }

                @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
                public final int i(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C19802412Tb.LIZLLL(tag, msg);
                    return 0;
                }

                @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
                public final int v(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C19802412Tb.LIZLLL(tag, msg);
                    return 0;
                }

                @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
                public final int w(String tag, String msg, Throwable th) {
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    C19802412Tb.LJ(tag, msg);
                    return 0;
                }
            });
            C19802412Tb.LIZ("V1GameRecorder", "initGLRecorder - sdk version: " + Build.VERSION.SDK_INT);
            LJII = true;
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.rec1.V1GameRecorder", "in", "java/lang/Error", ProfileManager.VERSION);
            LJII = false;
            C19802412Tb.LIZJ("V1GameRecorder", "initGLRecorder", e);
            SCXMonitor.LIZIZ("initGLRecorder", e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.scx.rec1.V1GameRecorder", "in", "java/lang/Exception", ProfileManager.VERSION);
            LJII = false;
            C19802412Tb.LIZJ("V1GameRecorder", "initGLRecorder", e2);
            SCXMonitor.LIZIZ("initGLRecorder", e2);
        }
    }

    public final void LJFF(boolean z, final String filePath, final C1775550wCE c1775550wCE) throws JSONException {
        String parent;
        UnityRecorderV2 recorder;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!LJII) {
            c1775550wCE.onRecordError(-1000, "not initialized");
            return;
        }
        c1775550wCE.onRecordStart(RecorderType.V1.getValue(), null);
        if (TextUtils.isEmpty(filePath)) {
            parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(LJIIIZ.getApplicationContext()).getAbsolutePath();
        } else {
            parent = new File(filePath).getParent();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initGLRecorder - audioEnabled: true, videoOutputDir: ");
        sb.append(parent);
        C19802412Tb.LIZLLL("V1GameRecorder", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startRecord - tid: ");
        Looper looperMyLooper = Looper.myLooper();
        Objects.requireNonNull(looperMyLooper);
        sb2.append(ThreadMethodProxy.getLooperThread(looperMyLooper).getId());
        sb2.append(", mIsStart: ");
        sb2.append(LJFF);
        C19802412Tb.LIZ("V1GameRecorder", StringBuilderCache.release(sb2));
        if (!GRecorderSDK.isSupportRecord()) {
            C19802412Tb.LIZIZ("V1GameRecorder", "GameRecorder is not supported");
            return;
        }
        IAppContextAbility iAppContextAbility = LJIIIZ;
        Context applicationContext = iAppContextAbility.getApplicationContext();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("did", DeviceidManager.INSTANCE.tryGetDeviceId());
            jSONObject.put("channel", iAppContextAbility.getChannel());
            jSONObject.put("host_aid", String.valueOf(iAppContextAbility.getAppId()));
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "16.0.2.1");
            jSONObject.put("update_version_code", 16000201);
            jSONObject.put("game_name", iAppContextAbility.getAppName());
            C19802412Tb.LIZ("V1GameRecorder", "initJson: " + jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.rec1.V1GameRecorder", "gjp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C19802412Tb.LIZIZ("V1GameRecorder", "getJsonParams exception: " + e);
        }
        GRecorderSDK.init(applicationContext, jSONObject);
        AndroidMP4Muxer androidMP4Muxer = new AndroidMP4Muxer();
        LIZIZ = androidMP4Muxer;
        androidMP4Muxer.setSaveDir(parent);
        UnityRecorderV2 recorder2 = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder2 != null) {
            recorder2.setRecorderListener(new IRecorderListener() { // from class: X.0wp1
                @Override // com.bytedance.grecorder.base.api.IRecorderListener
                public final void onResume() {
                    InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                    if (interfaceC1775540wCD != null) {
                        interfaceC1775540wCD.onRecordEvent(RecorderEvent.ON_V1_RECORD_RESUME.getValue(), "onResume", null);
                    }
                }

                @Override // com.bytedance.grecorder.base.api.IRecorderListener
                public final void onStart() {
                    InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                    if (interfaceC1775540wCD != null) {
                        interfaceC1775540wCD.onRecordEvent(RecorderEvent.ON_V1_RECORD_START.getValue(), "onStart", null);
                    }
                }

                @Override // com.bytedance.grecorder.base.api.IRecorderListener
                public final void onStop() {
                    InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                    if (interfaceC1775540wCD != null) {
                        interfaceC1775540wCD.onRecordEvent(RecorderEvent.ON_V1_RECORD_STOP.getValue(), "onStop", null);
                    }
                }

                @Override // com.bytedance.grecorder.base.api.IRecorderListener
                public final void onError(int i, String str) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("recorder error - code: ");
                    sb3.append(i);
                    sb3.append(", msg: ");
                    sb3.append(str);
                    C19802412Tb.LIZIZ("V1GameRecorder", StringBuilderCache.release(sb3));
                    InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                    if (interfaceC1775540wCD != null) {
                        interfaceC1775540wCD.onRecordError(Integer.valueOf(i), str);
                    }
                    if (i != 8 && i != 999) {
                        return;
                    }
                    if (!C1799570woy.LJI) {
                        C1799570woy.LJI = true;
                        TransmitHandler transmitHandler = C1799570woy.LJIIIIZZ;
                        if (transmitHandler == null) {
                            return;
                        }
                        transmitHandler.postDelayed(new Runnable() { // from class: X.0wp6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C19802412Tb.LJ("V1GameRecorder", "retrying to start record...");
                                UnityRecorderAdapter.getInstance().startRecord();
                            }
                        }, 100L);
                        return;
                    }
                    boolean zIsStarted = UnityRecorderAdapter.getInstance().isStarted();
                    C1799570woy.LJFF = zIsStarted;
                    if (zIsStarted) {
                        return;
                    }
                    C19802412Tb.LIZIZ("V1GameRecorder", "start record failed");
                }
            });
        }
        UnityRecorderAdapter.getInstance().setStopListener(new UnityRecorderAdapter.StopListener() { // from class: X.0wou
            @Override // com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.StopListener
            public final void onSuccess(String str) {
                Long lValueOf;
                UnityRecorderAdapter.getInstance().disableUnityVoice();
                File file = new File(str);
                if (!file.exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(filePath);
                    sb3.append(" not exists.");
                    C19802412Tb.LIZIZ("V1GameRecorder", StringBuilderCache.release(sb3));
                    return;
                }
                String absolutePath = file.getAbsolutePath();
                InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                Long lValueOf2 = null;
                if (interfaceC1775540wCD != null) {
                    interfaceC1775540wCD.onRecordResult(null, absolutePath);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("stop record success - file path: ");
                sb4.append(absolutePath);
                sb4.append(", audio duration: ");
                AndroidMP4Muxer androidMP4Muxer2 = C1799570woy.LIZIZ;
                if (androidMP4Muxer2 != null) {
                    lValueOf = Long.valueOf(androidMP4Muxer2.getAudioPresentationTimeMs());
                } else {
                    lValueOf = null;
                }
                sb4.append(lValueOf);
                sb4.append(", video duration: ");
                AndroidMP4Muxer androidMP4Muxer3 = C1799570woy.LIZIZ;
                if (androidMP4Muxer3 != null) {
                    lValueOf2 = Long.valueOf(androidMP4Muxer3.getVideoPresentationTimeMs());
                }
                sb4.append(lValueOf2);
                C19802412Tb.LIZ("V1GameRecorder", StringBuilderCache.release(sb4));
            }

            @Override // com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.StopListener
            public final void onError(int i, String str) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("stop record failed - code: ");
                sb3.append(i);
                sb3.append(", msg: ");
                sb3.append(str);
                C19802412Tb.LIZIZ("V1GameRecorder", StringBuilderCache.release(sb3));
                InterfaceC1775540wCD interfaceC1775540wCD = c1775550wCE;
                if (interfaceC1775540wCD != null) {
                    interfaceC1775540wCD.onRecordError(Integer.valueOf(i), str);
                }
                UnityRecorderAdapter.getInstance().disableUnityVoice();
            }
        });
        if (LIZJ != null && (recorder = UnityRecorderAdapter.getInstance().getRecorder()) != null) {
            recorder.removeEncoder(LIZJ);
        }
        VideoConfig videoConfigCreateVideoConfig = VideoConfig.createVideoConfig(LJIIIZ.getApplicationContext(), 2);
        C19802412Tb.LIZLLL("V1GameRecorder", "setResolutionType - RESOLUTION_720P");
        if (videoConfigCreateVideoConfig != null) {
            videoConfigCreateVideoConfig.setIFrameInterval(1);
        }
        LIZLLL = null;
        UnityAudioSource unityAudioSource = UnityAudioSource.getInstance();
        AudioConfig audioConfig = new AudioConfig();
        LIZLLL = audioConfig;
        audioConfig.channelCount = 2;
        audioConfig.sampleRate = 48000;
        audioConfig.bitRate = 80000;
        C19802412Tb.LIZLLL("V1GameRecorder", "AudioEncoderConfig - sampleRate: 48000, bitRate: 80000");
        unityAudioSource.setUnityAudioListener(new UnityAudioSource.UnityAudioListener() { // from class: X.0wox
            @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
            public final void onAudioRead(int i, byte[] bytes, int i2, int i3) {
                Intrinsics.checkNotNullParameter(bytes, "bytes");
            }

            @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
            public final void onAudioRead(int i, float[] floats, int i2, int i3) {
                Intrinsics.checkNotNullParameter(floats, "floats");
            }

            @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
            public final void onAudioConfig(UnityAudioSource.UnityAudioConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                AudioConfig audioConfig2 = C1799570woy.LIZLLL;
                if (audioConfig2 != null) {
                    audioConfig2.sampleRate = config.sampleRate;
                } else {
                    C19802412Tb.LIZIZ("V1GameRecorder", "mAudioConfig is null!!!!");
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onAudioConfig - sampleRate: ");
                sb3.append(config.sampleRate);
                C19802412Tb.LIZLLL("V1GameRecorder", StringBuilderCache.release(sb3));
            }
        });
        UnityMediaCodecEncoder unityMediaCodecEncoder = new UnityMediaCodecEncoder(videoConfigCreateVideoConfig, LIZLLL);
        unityAudioSource.encoder(unityMediaCodecEncoder);
        UnityRecorderV2 recorder3 = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder3 != null) {
            recorder3.withAudio(unityAudioSource);
        }
        LIZJ = unityMediaCodecEncoder;
        unityMediaCodecEncoder.addConsumer(LIZIZ);
        UnityRecorderV2 recorder4 = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder4 != null) {
            recorder4.setEncoder(LIZJ);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setEncoder - mMuxer: ");
        sb3.append(LIZIZ);
        C19802412Tb.LIZLLL("V1GameRecorder", StringBuilderCache.release(sb3));
        synchronized (LJ) {
            if (!LJFF) {
                LJFF = true;
                LJI = false;
                UnityRecorderAdapter.getInstance().enableUnityVoice();
                UnityRecorderAdapter.getInstance().startRecord();
            }
        }
    }
}
