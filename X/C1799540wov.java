package X;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpHostInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter;
import com.bytedance.grecorder.audio.unity.UnityAudioSource;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.grecorder.codec.UnityMediaCodecEncoder;
import com.bytedance.grecorder.muxer.AndroidMP4Muxer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.UNBridge;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.monitor.UcMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799540wov {
    public static final C1799540wov LJIL = new C1799540wov();
    public Activity LIZ;
    public AndroidMP4Muxer LIZIZ;
    public UnityRecorderV2 LIZJ;
    public UnityRecorderAdapter LIZLLL;
    public UnityMediaCodecEncoder LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public TransmitHandler LJIILL;
    public AudioConfig LJIIZILJ;
    public BdpAppContext LJIJ;
    public boolean LJIIJ = true;
    public final Object LJIILLIIL = new Object();
    public final C1799470woo LJIJI = new C1799470woo(this);
    public final C1799510wos LJIJJ = new C1799510wos(this);
    public final C1799520wot LJIJJLI = new UnityRecorderAdapter.StopListener() { // from class: X.0wot
        @Override // com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.StopListener
        public final void onSuccess(String str) {
            this.LIZ.LIZLLL.disableUnityVoice();
            File file = new File(str);
            if (!file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" not exists.");
                BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb));
                UcMonitor.LIZIZ(this.LIZ.LJIJ.getAppInfo(), "VideoFileNotExists", null, null, null);
                C1799540wov c1799540wov = this.LIZ;
                C1799500wor c1799500wor = C1799500wor.LJFF;
                c1799540wov.getClass();
                C1799540wov.LIZ(c1799500wor);
                return;
            }
            String absolutePath = file.getAbsolutePath();
            String strLIZJ = this.LIZ.LIZJ();
            String strLIZLLL = this.LIZ.LIZLLL();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("stop record success - file path: ");
            sb2.append(absolutePath);
            sb2.append(", new path: ");
            sb2.append(strLIZJ);
            sb2.append(", audio duration: ");
            sb2.append(this.LIZ.LIZIZ.getAudioPresentationTimeMs());
            sb2.append(", video duration: ");
            sb2.append(this.LIZ.LIZIZ.getVideoPresentationTimeMs());
            BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb2));
            if (!C1267430iyg.LIZIZ(new File(absolutePath), new File(strLIZLLL), "shareVideo.mp4")) {
                UcMonitor.LIZIZ(this.LIZ.LJIJ.getAppInfo(), "VideoRenameFailed", null, null, null);
                BdpLogger.e("JavaGameRecorder", String.format("onSuccess - failed to move file %s to %s", absolutePath, strLIZJ));
                C1799540wov c1799540wov2 = this.LIZ;
                C1799500wor c1799500wor2 = C1799500wor.LJIIJ;
                c1799540wov2.getClass();
                C1799540wov.LIZ(c1799500wor2);
                return;
            }
            HashMap map = new HashMap();
            map.put("state", "complete");
            map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, strLIZJ);
            UNBridge.call("onGameRecorderStateChanged", map);
        }

        @Override // com.bytedance.grecorder.adapter.unity.UnityRecorderAdapter.StopListener
        public final void onError(int i, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop record failed - code: ");
            sb.append(i);
            sb.append(", msg: ");
            sb.append(str);
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb));
            this.LIZ.LIZLLL.disableUnityVoice();
            UcMonitor.LIZIZ(this.LIZ.LJIJ.getAppInfo(), "GameRecorderStopFailed", null, null, null);
            C1799540wov c1799540wov = this.LIZ;
            C1799500wor c1799500wor = C1799500wor.LJIIJJI;
            c1799540wov.getClass();
            C1799540wov.LIZ(c1799500wor);
        }
    };

    public static boolean LJI() {
        return ((Boolean) C472370IXo.LIZ("gameRecorderEnabled", Boolean.TRUE)).booleanValue();
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append(File.separator);
        sb.append("shareVideo.mp4");
        return StringBuilderCache.release(sb);
    }

    public final void LJIIJ() {
        if (this.LJII) {
            BdpLogger.d("JavaGameRecorder", "stopRecord");
            this.LJII = false;
            this.LIZLLL.disableUnityVoice();
            this.LIZLLL.stopRecord();
        }
    }

    public final String LIZLLL() {
        File file;
        SchemaInfo.VersionType versionType;
        String appId;
        if (!TextUtils.isEmpty(this.LJIILJJIL)) {
            return this.LJIILJJIL;
        }
        try {
            Map<String, AbstractC481060Imz> map = C481050Imy.LIZ;
            GameEngineVersion gameEngineVersion = C472290IXg.LIZIZ.LIZJ;
            String version = "null";
            if (this.LJIIJJI == null) {
                BdpAppContext bdpAppContext = this.LJIJ;
                if (bdpAppContext == null) {
                    appId = "null";
                } else {
                    appId = bdpAppContext.getAppInfo().getAppId();
                }
                this.LJIIJJI = appId;
            }
            String str = this.LJIIJJI;
            if (this.LJIILIIL == null) {
                BdpAppContext bdpAppContext2 = this.LJIJ;
                if (bdpAppContext2 != null) {
                    version = bdpAppContext2.getAppInfo().getVersion();
                }
                this.LJIILIIL = version;
            }
            String str2 = this.LJIILIIL;
            if (this.LJIIL == null) {
                BdpAppContext bdpAppContext3 = this.LJIJ;
                if (bdpAppContext3 != null) {
                    versionType = bdpAppContext3.getAppInfo().getVersionType();
                } else {
                    versionType = SchemaInfo.VersionType.current;
                }
                this.LJIIL = versionType.name();
            }
            file = new File(C481050Imy.LJFF(gameEngineVersion, str, str2, this.LJIIL), "videos");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.gam15", "gvioutdir", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.w("JavaGameRecorder", "using private cache dir as output dir");
            this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ).getAbsolutePath();
        }
        if (!file.exists() && !file.mkdirs()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mkdir failed, path: ");
            sb.append(file.getAbsolutePath());
            sb.append(", using private cache dir as output dir");
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb));
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ).getAbsolutePath();
        }
        this.LJIILJJIL = file.getAbsolutePath();
        return this.LJIILJJIL;
    }

    public final void LJIIIZ() {
        VideoConfig videoConfigCreateVideoConfig;
        UnityMediaCodecEncoder unityMediaCodecEncoder;
        UnityMediaCodecEncoder unityMediaCodecEncoder2 = this.LJ;
        if (unityMediaCodecEncoder2 != null) {
            this.LIZJ.removeEncoder(unityMediaCodecEncoder2);
        }
        if (this.LJFF != 0 && this.LJI != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setWidthAndHeight - mVideoWidth: ");
            sb.append(this.LJFF);
            sb.append(", mVideoHeight: ");
            sb.append(this.LJI);
            BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb));
            videoConfigCreateVideoConfig = VideoConfig.createVideoConfig(2, this.LJFF, this.LJI);
        } else {
            BdpLogger.i("JavaGameRecorder", "setResolutionType - RESOLUTION_720P");
            videoConfigCreateVideoConfig = VideoConfig.createVideoConfig(this.LIZ, 2);
        }
        videoConfigCreateVideoConfig.setIFrameInterval(1);
        this.LJIIZILJ = null;
        if (this.LJIIJ) {
            UnityAudioSource unityAudioSource = UnityAudioSource.getInstance();
            AudioConfig audioConfig = new AudioConfig();
            this.LJIIZILJ = audioConfig;
            audioConfig.channelCount = 2;
            audioConfig.sampleRate = 48000;
            audioConfig.bitRate = 80000;
            BdpLogger.i("JavaGameRecorder", "AudioEncoderConfig - sampleRate: 48000, bitRate: 80000");
            unityAudioSource.setUnityAudioListener(new UnityAudioSource.UnityAudioListener() { // from class: X.0wow
                @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
                public final void onAudioRead(int i, byte[] bArr, int i2, int i3) {
                }

                @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
                public final void onAudioRead(int i, float[] fArr, int i2, int i3) {
                }

                @Override // com.bytedance.grecorder.audio.unity.UnityAudioSource.UnityAudioListener
                public final void onAudioConfig(UnityAudioSource.UnityAudioConfig unityAudioConfig) {
                    if (unityAudioConfig == null) {
                        return;
                    }
                    AudioConfig audioConfig2 = this.LIZ.LJIIZILJ;
                    if (audioConfig2 != null) {
                        audioConfig2.sampleRate = unityAudioConfig.sampleRate;
                    } else {
                        BdpLogger.e("JavaGameRecorder", "mAudioConfig is null!!!!");
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onAudioConfig - sampleRate: ");
                    sb2.append(unityAudioConfig.sampleRate);
                    BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb2));
                }
            });
            unityMediaCodecEncoder = new UnityMediaCodecEncoder(videoConfigCreateVideoConfig, this.LJIIZILJ);
            unityAudioSource.encoder(unityMediaCodecEncoder);
            this.LIZJ.withAudio(unityAudioSource);
        } else {
            unityMediaCodecEncoder = new UnityMediaCodecEncoder(videoConfigCreateVideoConfig, null);
            this.LIZJ.withAudio(null);
            UnityAudioSource.getInstance().setUnityAudioListener(null);
        }
        this.LJ = unityMediaCodecEncoder;
        unityMediaCodecEncoder.addConsumer(this.LIZIZ);
        this.LIZJ.setEncoder(this.LJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setEncoder - mMuxer: ");
        sb2.append(this.LIZIZ);
        BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb2));
    }

    public final void LIZIZ() {
        String strLIZLLL = LIZLLL();
        final String str = "(.*).mp4";
        ArrayList arrayList = new ArrayList();
        if (strLIZLLL != null && !strLIZLLL.equals("")) {
            try {
                File file = new File(strLIZLLL);
                if (!file.isDirectory()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZLLL);
                    sb.append(" is not a directory");
                    BdpLogger.e("FileUtils", StringBuilderCache.release(sb));
                } else {
                    File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0wpB
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file2, String str2) {
                            return Pattern.matches(str, str2);
                        }
                    });
                    if (fileArrListFiles != null) {
                        arrayList.addAll(Arrays.asList(fileArrListFiles));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "listFiles", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("FileUtils", e.getMessage());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("outputDir: ");
        sb2.append(strLIZLLL);
        sb2.append(", total cached videos: ");
        sb2.append(arrayList.size());
        BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb2));
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                File file2 = (File) it.next();
                if (file2 == null) {
                    BdpLogger.e("FileUtils", "file is null");
                } else if (!file2.exists()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("file not exists, path: ");
                    sb3.append(file2.getAbsolutePath());
                    BdpLogger.e("FileUtils", StringBuilderCache.release(sb3));
                } else {
                    try {
                        if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2)) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("delete file failed, path: ");
                            sb4.append(file2.getAbsolutePath());
                            BdpLogger.e("FileUtils", StringBuilderCache.release(sb4));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.ut.FileUtils", "delfi", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("FileUtils", e2.getMessage());
                    }
                }
            }
        }
    }

    public final boolean LJFF() throws JSONException {
        boolean zIsSuggestRecord;
        String channel;
        String appId;
        String appId2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initGLRecorder - sdk version: ");
        sb.append(Build.VERSION.SDK_INT);
        BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb));
        if (!GRecorderSDK.isSupportRecord()) {
            BdpLogger.e("JavaGameRecorder", "GameRecorder is not supported");
            return false;
        }
        Activity activity = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        try {
            BdpHostInfo hostInfo = HostAppInfoUtil.getHostInfo();
            if (this.LJIIJJI == null) {
                BdpAppContext bdpAppContext = this.LJIJ;
                if (bdpAppContext != null) {
                    appId2 = bdpAppContext.getAppInfo().getAppId();
                } else {
                    appId2 = "null";
                }
                this.LJIIJJI = appId2;
            }
            String deviceId = hostInfo.getDeviceId(this.LJIIJJI);
            String appName = "";
            if (HostAppInfoUtil.getHostInfo() == null) {
                channel = "";
                appId = "";
            } else {
                channel = HostAppInfoUtil.getHostInfo().getChannel();
                appId = HostAppInfoUtil.getHostInfo().getAppId();
            }
            jSONObject.put("did", deviceId);
            jSONObject.put("channel", channel);
            jSONObject.put("host_aid", appId);
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, "16.0.2.1");
            jSONObject.put("update_version_code", 16000201);
            BdpAppContext bdpAppContext2 = this.LJIJ;
            if (bdpAppContext2 != null) {
                appName = bdpAppContext2.getAppInfo().getAppName();
            }
            jSONObject.put("game_name", appName);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initJson: ");
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            BdpLogger.d("JavaGameRecorder", StringBuilderCache.release(sb2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.gam15", "gjp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getJsonParams exception: ");
            sb3.append(e);
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb3));
        }
        GRecorderSDK.init(activity, jSONObject);
        String strLIZLLL = LIZLLL();
        Object[] objArr = new Object[1];
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("initGLRecorder - audioEnabled: ");
        sb4.append(this.LJIIJ);
        sb4.append(", videoOutputDir: ");
        sb4.append(strLIZLLL);
        sb4.append(", isSuggestRecord: ");
        try {
            zIsSuggestRecord = GRecorderSDK.isSuggestRecord();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.gam15", "issug1rec", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("isSuggestRecord exception: ");
            sb5.append(e2.getMessage());
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb5));
            zIsSuggestRecord = true;
        }
        sb4.append(zIsSuggestRecord);
        objArr[0] = StringBuilderCache.release(sb4);
        BdpLogger.i("JavaGameRecorder", objArr);
        this.LIZLLL = UnityRecorderAdapter.getInstance();
        this.LIZJ = UnityRecorderAdapter.getInstance().getRecorder();
        AndroidMP4Muxer androidMP4Muxer = new AndroidMP4Muxer();
        this.LIZIZ = androidMP4Muxer;
        androidMP4Muxer.setSaveDir(strLIZLLL);
        this.LIZLLL = UnityRecorderAdapter.getInstance();
        UnityRecorderV2 recorder = UnityRecorderAdapter.getInstance().getRecorder();
        this.LIZJ = recorder;
        recorder.setRecorderListener(this.LJIJJ);
        this.LIZLLL.setStopListener(this.LJIJJLI);
        LJIIIZ();
        BdpLogger.d("JavaGameRecorder", "GLRecorder initialized");
        return true;
    }

    public static void LJII(C1799500wor c1799500wor) {
        HashMap map = new HashMap();
        map.put("state", "clip_video");
        map.put("errCode", Integer.valueOf(c1799500wor.LIZ));
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, String.valueOf(c1799500wor.LIZIZ));
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    public static void LJIIIIZZ(C1799500wor c1799500wor) {
        HashMap map = new HashMap();
        map.put("state", "share_video");
        map.put("errCode", Integer.valueOf(c1799500wor.LIZ));
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, c1799500wor.LIZIZ);
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    public static void LIZ(C1799500wor c1799500wor) {
        int i = c1799500wor.LIZ;
        String str = c1799500wor.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error - code: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("state", "error");
        map.put("errCode", Integer.valueOf(i));
        map.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        UNBridge.call("onGameRecorderStateChanged", map);
    }

    public final boolean LJ(Activity activity, BdpAppContext bdpAppContext) {
        this.LIZ = activity;
        this.LJIJ = bdpAppContext;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init - activity: ");
        sb.append(this.LIZ);
        BdpLogger.i("JavaGameRecorder", StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameRecorder_init_mHandler");
        this.LJIILL = transmitHandler;
        LIZIZ();
        RecorderLog.setLogger(new RecorderLog.ILogger() { // from class: X.0wQb
            @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
            public final int d(String str, String str2, Throwable th) {
                BdpLogger.d(str, str2);
                return 0;
            }

            @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
            public final int e(String str, String str2, Throwable th) {
                BdpLogger.e(str, str2);
                return 0;
            }

            @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
            public final int i(String str, String str2, Throwable th) {
                BdpLogger.i(str, str2);
                return 0;
            }

            @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
            public final int v(String str, String str2, Throwable th) {
                BdpLogger.d(str, str2);
                return 0;
            }

            @Override // com.bytedance.grecorder.base.log.RecorderLog.ILogger
            public final int w(String str, String str2, Throwable th) {
                BdpLogger.w(str, str2);
                return 0;
            }
        });
        if (!LJI()) {
            BdpLogger.e("JavaGameRecorder", "GameRecorder is disable");
            return false;
        }
        if (this.LJIIIZ) {
            BdpLogger.w("JavaGameRecorder", "GameRecorder has initialized");
            return true;
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.rec1.gam15", "inrec9", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init failed, error: ");
            sb2.append(e.getMessage());
            BdpLogger.e("JavaGameRecorder", StringBuilderCache.release(sb2));
            this.LJIIIZ = false;
            UcMonitor.LIZIZ(this.LJIJ.getAppInfo(), "GameRecorderInitFailed", null, null, null);
        }
        if (!LJI()) {
            BdpLogger.e("JavaGameRecorder", "GameRecorder is disabled");
            return false;
        }
        if (!LJFF()) {
            return false;
        }
        this.LJIIIZ = true;
        BdpLogger.i("JavaGameRecorder", "GameRecorder initialized");
        return this.LJIIIZ;
    }
}
