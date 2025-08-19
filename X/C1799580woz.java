package X;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.hamlet.UnityRecorderV2;
import com.bytedance.grecorder.hamlet.adapter.unity.UnityRecorderAdapter;
import com.bytedance.grecorder.hamlet.audio.unity.UnityAudioSource;
import com.bytedance.grecorder.hamlet.base.GRecorderSDK;
import com.bytedance.grecorder.hamlet.base.api.IAudioSource;
import com.bytedance.grecorder.hamlet.base.api.IEncoder;
import com.bytedance.grecorder.hamlet.base.api.IRecorderListener;
import com.bytedance.grecorder.hamlet.base.codec.AudioConfig;
import com.bytedance.grecorder.hamlet.base.codec.VideoConfig;
import com.bytedance.grecorder.hamlet.base.log.RecorderLog;
import com.bytedance.grecorder.hamlet.codec.UnityMediaCodecEncoder;
import com.bytedance.grecorder.hamlet.muxer.AndroidMP4Muxer;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scx.recorder.RecorderType;
import com.bytedance.scx.utils.SCXMonitor;
import com.ss.android.ugc.aweme.ability.IAppContextAbility;
import com.ss.android.ugc.aweme.common.ability.AppContextAbility;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799580woz implements InterfaceC1800180wpx {
    public static AndroidMP4Muxer LIZIZ;
    public static UnityMediaCodecEncoder LIZJ;
    public static AudioConfig LIZLLL;
    public static boolean LJFF;
    public static boolean LJI;
    public static final IAppContextAbility LJII;
    public static final C1799580woz LIZ = new C1799580woz();
    public static final Object LJ = new Object();

    public final void LJ() {
        C19802412Tb.LIZ("V1GameRecorderHamlet", "pauseRecording");
    }

    public final void LJI() {
        C19802412Tb.LIZ("V1GameRecorderHamlet", "resumeRecording");
    }

    public final void LIZJ() {
        RecorderLog.setIsOpenAllDebugLog(true);
        RecorderLog.setLogger(new RecorderLog.ILogger() { // from class: X.0wpZ
        });
    }

    public final void LIZLLL() {
        C19802412Tb.LIZ("V1GameRecorderHamlet", "onOrientationChanged");
        UnityRecorderAdapter.reset();
    }

    static {
        IAppContextAbility iAppContextAbilityLIZ = AppContextAbility.LIZ();
        Intrinsics.checkNotNull(iAppContextAbilityLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.IAppContextAbility");
        LJII = iAppContextAbilityLIZ;
    }

    public final void LJIIIZ() {
        C19802412Tb.LIZ("V1GameRecorderHamlet", "stopRecord");
        if (LJFF) {
            LJFF = false;
            UnityRecorderAdapter.getInstance().disableUnityVoice();
            UnityRecorderAdapter.getInstance().stopRecord();
        }
    }

    public final void LJFF() {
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
        UnityMediaCodecEncoder unityMediaCodecEncoder = LIZJ;
        if (unityMediaCodecEncoder != null) {
            unityMediaCodecEncoder.release();
        }
        LIZJ = null;
        LIZIZ = null;
        C19802412Tb.LIZ("V1GameRecorderHamlet", BuildConfig.BUILD_TYPE);
    }

    public static UnityMediaCodecEncoder LIZ() {
        VideoConfig videoConfigCreateVideoConfig = VideoConfig.createVideoConfig(LJII.getApplicationContext(), 2);
        C19802412Tb.LIZLLL("V1GameRecorderHamlet", "setResolutionType - RESOLUTION_720P");
        if (videoConfigCreateVideoConfig != null) {
            videoConfigCreateVideoConfig.setIFrameInterval(1);
        }
        LIZLLL = null;
        IAudioSource unityAudioSource = UnityAudioSource.getInstance();
        AudioConfig audioConfig = new AudioConfig();
        LIZLLL = audioConfig;
        audioConfig.channelCount = 2;
        AudioConfig audioConfig2 = LIZLLL;
        if (audioConfig2 != null) {
            audioConfig2.sampleRate = 48000;
        }
        AudioConfig audioConfig3 = LIZLLL;
        if (audioConfig3 != null) {
            audioConfig3.bitRate = 80000;
        }
        C19802412Tb.LIZLLL("V1GameRecorderHamlet", "AudioEncoderConfig - sampleRate: 48000, bitRate: 80000");
        unityAudioSource.setUnityAudioListener(new UnityAudioSource.UnityAudioListener() { // from class: X.0wpY
        });
        IEncoder unityMediaCodecEncoder = new UnityMediaCodecEncoder(videoConfigCreateVideoConfig, LIZLLL);
        unityAudioSource.encoder(unityMediaCodecEncoder);
        UnityRecorderV2 recorder = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder != null) {
            recorder.withAudio(unityAudioSource);
        }
        return unityMediaCodecEncoder;
    }

    public final void LIZIZ() {
        if (LJI) {
            return;
        }
        try {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "V1GameRecorderHamlet_init_mHandler");
            LIZJ();
            C19802412Tb.LIZ("V1GameRecorderHamlet", "initGLRecorder - sdk version: " + Build.VERSION.SDK_INT);
            LJI = true;
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.rec1.V1GameRecorderHamlet", "in", "java/lang/Error", ProfileManager.VERSION);
            LJI = false;
            C19802412Tb.LIZJ("V1GameRecorderHamlet", "initGLRecorder", e);
            SCXMonitor.LIZIZ("initGLRecorder", e);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.scx.rec1.V1GameRecorderHamlet", "in", "java/lang/Exception", ProfileManager.VERSION);
            LJI = false;
            C19802412Tb.LIZJ("V1GameRecorderHamlet", "initGLRecorder", e2);
            SCXMonitor.LIZIZ("initGLRecorder", e2);
        }
    }

    public final void LJII() {
        UnityRecorderV2 recorder;
        if (LIZJ != null && (recorder = UnityRecorderAdapter.getInstance().getRecorder()) != null) {
            recorder.removeEncoder(LIZJ);
        }
        UnityMediaCodecEncoder unityMediaCodecEncoderLIZ = LIZ();
        LIZJ = unityMediaCodecEncoderLIZ;
        unityMediaCodecEncoderLIZ.addConsumer(LIZIZ);
        UnityRecorderV2 recorder2 = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder2 != null) {
            recorder2.setEncoder(LIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEncoder - mMuxer: ");
        sb.append(LIZIZ);
        C19802412Tb.LIZLLL("V1GameRecorderHamlet", StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(boolean z, String filePath, final C1775550wCE c1775550wCE) throws JSONException {
        String parent;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!LJI) {
            c1775550wCE.onRecordError(-1000, "not initialized");
            return;
        }
        c1775550wCE.onRecordStart(RecorderType.V1.getValue(), null);
        if (TextUtils.isEmpty(filePath)) {
            parent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(LJII.getApplicationContext()).getAbsolutePath();
        } else {
            parent = new File(filePath).getParent();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initGLRecorder - audioEnabled: true, videoOutputDir: ");
        sb.append(parent);
        C19802412Tb.LIZLLL("V1GameRecorderHamlet", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("startRecord - tid: ");
        Looper looperMyLooper = Looper.myLooper();
        Objects.requireNonNull(looperMyLooper);
        sb2.append(ThreadMethodProxy.getLooperThread(looperMyLooper).getId());
        sb2.append(", mIsStart: ");
        sb2.append(LJFF);
        C19802412Tb.LIZ("V1GameRecorderHamlet", StringBuilderCache.release(sb2));
        if (!GRecorderSDK.isSupportRecord()) {
            C19802412Tb.LIZIZ("V1GameRecorderHamlet", "GameRecorder is not supported");
            return;
        }
        IAppContextAbility iAppContextAbility = LJII;
        Context applicationContext = iAppContextAbility.getApplicationContext();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("did", DeviceidManager.INSTANCE.tryGetDeviceId());
            jSONObject.put("channel", iAppContextAbility.getChannel());
            jSONObject.put("host_aid", String.valueOf(iAppContextAbility.getAppId()));
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "16.0.2.1");
            jSONObject.put("update_version_code", 16000201);
            jSONObject.put("game_name", iAppContextAbility.getAppName());
            C19802412Tb.LIZ("V1GameRecorderHamlet", "initJson: " + jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.scx.rec1.V1GameRecorderHamlet", "gjp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C19802412Tb.LIZIZ("V1GameRecorderHamlet", "getJsonParams exception: " + e);
        }
        GRecorderSDK.init(applicationContext, jSONObject);
        AndroidMP4Muxer androidMP4Muxer = new AndroidMP4Muxer();
        LIZIZ = androidMP4Muxer;
        androidMP4Muxer.setSaveDir(parent);
        UnityRecorderV2 recorder = UnityRecorderAdapter.getInstance().getRecorder();
        if (recorder != null) {
            recorder.setRecorderListener(new IRecorderListener() { // from class: X.0wpI
            });
        }
        UnityRecorderAdapter.getInstance().setStopListener(new UnityRecorderAdapter.StopListener() { // from class: X.0wpJ
        });
        LJII();
        synchronized (LJ) {
            if (!LJFF) {
                LJFF = true;
                UnityRecorderAdapter.getInstance().enableUnityVoice();
                UnityRecorderAdapter.getInstance().startRecord();
            }
        }
    }
}
