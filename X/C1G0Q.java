package X;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreExecutorContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.audio_metrics_api.AudioMetricsData;
import com.ss.android.ugc.aweme.audio_metrics_api.FeedAudioMetricsABSwitch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.audio.IAudioModelService;
import com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1G0Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0Q implements IToolsFeedAudioMetricsDouyinHelper {
    public static final /* synthetic */ int LJIIL = 0;
    public final Function9<Aweme, String, Integer, Integer, Long, Integer, Integer, Float, String, Unit> LIZ;
    public SAMICore LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public float LJ;
    public String LJFF;
    public volatile byte[] LJI;
    public final C1G0R LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public volatile Aweme LJIIJ;
    public volatile boolean LJIIJJI;

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final void checkAudioClose() {
        C1G0S.LIZ("checkAudioClose start >>> ");
        if (this.LJIIJ == null) {
            C1G0S.LIZ("checkAudioClose currentAweme null");
            return;
        }
        AudioMetricsData audioMetricsData = new AudioMetricsData();
        audioMetricsData.setType(AudioMetricsData.Companion.getTYPE_CLOSE());
        putData(audioMetricsData);
        C1G0S.LIZ("checkAudioClose  end");
    }

    public final synchronized void LIZIZ() {
        boolean z;
        SAMICore sAMICore;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audioRelease: samiCore?.handle:");
        SAMICore sAMICore2 = this.LIZIZ;
        if (sAMICore2 != null && sAMICore2.getHandle() == 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread().getId());
        C1G0S.LIZ(StringBuilderCache.release(sb));
        SAMICore sAMICore3 = this.LIZIZ;
        if (sAMICore3 != null && sAMICore3.getHandle() != 0 && (sAMICore = this.LIZIZ) != null) {
            sAMICore.SAMICoreDestroyHandle();
        }
        this.LIZIZ = null;
        if (FeedAudioMetricsABSwitch.INSTANCE.getSamplingRate() >= 30 && !this.LJIIJJI && PlayerSettingCenter.isReleaseAudioMetricsBufferWhenRelease().booleanValue()) {
            this.LJI = null;
        }
        this.LJIIIIZZ = 0;
        this.LJIIJ = null;
        this.LJIIIZ = 0L;
        this.LJ = -1.0f;
        this.LJFF = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() {
        Object[] objArr;
        if (this.LJIIJ == null) {
            LIZIZ();
            return;
        }
        if (this.LJIIIZ < FeedAudioMetricsABSwitch.INSTANCE.getMinDuration()) {
            Keva.getRepo("feed_audio_metrics").storeInt("feed_audio_metrics_time", Keva.getRepo("feed_audio_metrics").getInt("feed_audio_metrics_time", 0) + 1);
            LIZIZ();
            return;
        }
        SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyID_AudioMetrics_InputEnd;
        sAMICoreProperty.id = sAMICorePropertyId;
        sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_Null;
        sAMICoreProperty.dataObjectArray = null;
        sAMICoreProperty.dataArrayLen = 0;
        SAMICore sAMICore = this.LIZIZ;
        if (sAMICore != null && sAMICore.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty) == 0) {
            SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
            SAMICore sAMICore2 = this.LIZIZ;
            if (sAMICore2 != null && sAMICore2.SAMICoreGetPropertyById(SAMICorePropertyId.SAMICorePropertyID_AudioMetricsJson, sAMICoreProperty2) == 0 && (objArr = sAMICoreProperty2.dataObjectArray) != null) {
                Object obj = objArr[0];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                this.LIZ.invoke(this.LJIIJ, obj, 5, Integer.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), this.LJFF);
            }
            Keva.getRepo("feed_audio_metrics").storeInt("feed_audio_metrics_time", Keva.getRepo("feed_audio_metrics").getInt("feed_audio_metrics_time", 0) + 1);
            LIZIZ();
            return;
        }
        LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final void putData(AudioMetricsData source) {
        Intrinsics.checkNotNullParameter(source, "source");
        Message messageObtain = Message.obtain();
        messageObtain.what = source.getType();
        messageObtain.obj = source;
        C1G0R c1g0r = this.LJII;
        if (c1g0r != null) {
            c1g0r.sendMessage(messageObtain);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1G0Q(Function9<? super Aweme, ? super String, ? super Integer, ? super Integer, ? super Long, ? super Integer, ? super Integer, ? super Float, ? super String, Unit> reporter) {
        Intrinsics.checkNotNullParameter(reporter, "reporter");
        this.LIZ = reporter;
        this.LIZJ = 2;
        this.LJ = -1.0f;
        ThreadMethodProxy.start(new PthreadHandlerThreadV2("audio_metrics"));
        final Looper looper = ThreadUtil.getHandlerThread("audio_metrics").getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1G0R
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int iSAMICoreCreateHandleByIdentify;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Object obj = msg.obj;
                if (obj instanceof AudioMetricsData) {
                    C1G0Q c1g0q = this.r;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.audio_metrics_api.AudioMetricsData");
                    AudioMetricsData audioMetricsData = (AudioMetricsData) obj;
                    c1g0q.getClass();
                    int type = audioMetricsData.getType();
                    AudioMetricsData.Companion companion = AudioMetricsData.Companion;
                    if (type == companion.getTYPE_OPEN()) {
                        synchronized (c1g0q) {
                            if (c1g0q.LJI != null) {
                                JSONObject paramsJSONObject = FeedAudioMetricsABSwitch.INSTANCE.getParamsJSONObject();
                                if (paramsJSONObject != null) {
                                    c1g0q.LIZIZ = new SAMICore();
                                    SAMICoreExecutorContextCreateParameter sAMICoreExecutorContextCreateParameter = new SAMICoreExecutorContextCreateParameter();
                                    c1g0q.LIZLLL = audioMetricsData.getSamplerate();
                                    sAMICoreExecutorContextCreateParameter.sampleRate = audioMetricsData.getSamplerate();
                                    int channels = audioMetricsData.getChannels();
                                    c1g0q.LIZJ = channels;
                                    sAMICoreExecutorContextCreateParameter.numChannel = channels;
                                    sAMICoreExecutorContextCreateParameter.maxBlockSize = 4096;
                                    byte[] bArr = c1g0q.LJI;
                                    sAMICoreExecutorContextCreateParameter.modelBuffer = bArr;
                                    sAMICoreExecutorContextCreateParameter.modelLen = bArr.length;
                                    SAMICore sAMICore = c1g0q.LIZIZ;
                                    if (sAMICore != null) {
                                        iSAMICoreCreateHandleByIdentify = sAMICore.SAMICoreCreateHandleByIdentify(SAMICoreIdentify.SAMICoreIdentify_EngineExecutor_AudioMetrics, sAMICoreExecutorContextCreateParameter);
                                    } else {
                                        iSAMICoreCreateHandleByIdentify = -1;
                                    }
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("audioOpen ret:");
                                    sb.append(iSAMICoreCreateHandleByIdentify);
                                    sb.append(" handle:");
                                    SAMICore sAMICore2 = c1g0q.LIZIZ;
                                    if (sAMICore2 != null) {
                                        lValueOf = Long.valueOf(sAMICore2.getHandle());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb.append(lValueOf);
                                    sb.append(' ');
                                    sb.append(ThreadMethodProxy.currentThread().getId());
                                    C1G0S.LIZ(StringBuilderCache.release(sb));
                                    if (iSAMICoreCreateHandleByIdentify == 0) {
                                        SAMICore sAMICore3 = c1g0q.LIZIZ;
                                        if (sAMICore3 == null || sAMICore3.getHandle() != 0) {
                                            SAMICoreProperty sAMICoreProperty = new SAMICoreProperty();
                                            SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyID_AudioMetricsJson;
                                            sAMICoreProperty.id = sAMICorePropertyId;
                                            sAMICoreProperty.type = SAMICoreDataType.SAMICoreDataType_String;
                                            sAMICoreProperty.dataObjectArray = new Object[1];
                                            paramsJSONObject.put("num_channel", audioMetricsData.getChannels());
                                            paramsJSONObject.put("sample_rate", audioMetricsData.getSamplerate());
                                            sAMICoreProperty.dataObjectArray[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(paramsJSONObject);
                                            sAMICoreProperty.dataArrayLen = 1;
                                            SAMICore sAMICore4 = c1g0q.LIZIZ;
                                            if (sAMICore4 != null && sAMICore4.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty) == 0) {
                                                c1g0q.LJIIIIZZ = audioMetricsData.getDuration();
                                                c1g0q.LJ = audioMetricsData.getPlayVolumeOnStart();
                                                c1g0q.LJFF = audioMetricsData.getFeedEnterMethod();
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                            c1g0q.LIZIZ();
                            return;
                        }
                    }
                    if (type == companion.getTYPE_PROCESS()) {
                        c1g0q.LIZ(audioMetricsData);
                    } else if (type == companion.getTYPE_PROCESS_END_AND_REPORT()) {
                        c1g0q.LIZJ();
                    } else if (type == companion.getTYPE_CLOSE()) {
                        c1g0q.LIZIZ();
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ToolsFeedAudioMetricsDouyinHelper_<init>");
        this.LJII = (C1G0R) transmitHandler;
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final void checkAudioCloseAndReport(String str) {
        C1G0S.LIZ("checkAudioCloseAndReport");
        if (this.LJIIJ != null) {
            Aweme aweme = this.LJIIJ;
            Intrinsics.checkNotNull(aweme);
            if (TextUtils.equals(aweme.getAid(), str)) {
                AudioMetricsData audioMetricsData = new AudioMetricsData();
                audioMetricsData.setType(AudioMetricsData.Companion.getTYPE_PROCESS_END_AND_REPORT());
                putData(audioMetricsData);
                C1G0S.LIZ("getSamiCoreCheckResultAndReport  end");
                return;
            }
        }
        C1G0S.LIZ("getSamiCoreCheckResultAndReport current Aweme null or not same aweme id");
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final boolean checkSwitchOpenOnce(Aweme aweme) {
        int iIntValue;
        if (aweme == null) {
            return false;
        }
        FeedAudioMetricsABSwitch feedAudioMetricsABSwitch = FeedAudioMetricsABSwitch.INSTANCE;
        if (!feedAudioMetricsABSwitch.open() || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        Integer num = aweme.duration;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue < feedAudioMetricsABSwitch.getMinDuration()) {
            return false;
        }
        if (feedAudioMetricsABSwitch.getSamplingRate() > 0) {
            int i = Keva.getRepo("feed_audio_metrics").getInt("feed_audio_metrics_time", 0);
            if (i % feedAudioMetricsABSwitch.getSamplingRate() != 0) {
                Keva.getRepo("feed_audio_metrics").storeInt("feed_audio_metrics_time", i + 1);
                return false;
            }
        }
        if (this.LJIIJ != null) {
            Aweme aweme2 = this.LJIIJ;
            Intrinsics.checkNotNull(aweme2);
            if (!TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
                return false;
            }
        }
        this.LJIIJ = aweme;
        return true;
    }

    public final synchronized void LIZ(AudioMetricsData audioMetricsData) {
        SAMICore sAMICore = this.LIZIZ;
        if (sAMICore != null && sAMICore.getHandle() != 0 && this.LJIIIIZZ != 0) {
            if (this.LJIIIZ > audioMetricsData.getProcessTimestamp() && audioMetricsData.getProcessTimestamp() >= 0 && audioMetricsData.getProcessTimestamp() < 100) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play end, audio close ");
                sb.append(ThreadMethodProxy.currentThread().getId());
                C1G0S.LIZ(StringBuilderCache.release(sb));
                LIZJ();
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audioProcess timestamp ");
            sb2.append(this.LJIIIZ);
            sb2.append(" data.processTimestamp ");
            sb2.append(audioMetricsData.getProcessTimestamp());
            sb2.append(" videoDuration ");
            sb2.append(this.LJIIIIZZ);
            sb2.append(" thread id ");
            sb2.append(ThreadMethodProxy.currentThread().getId());
            C1G0S.LIZ(StringBuilderCache.release(sb2));
            this.LJIIIZ = audioMetricsData.getProcessTimestamp();
            SAMICoreAudioBuffer sAMICoreAudioBuffer = new SAMICoreAudioBuffer();
            sAMICoreAudioBuffer.numberChannels = this.LIZJ;
            sAMICoreAudioBuffer.isInterleave = 1;
            sAMICoreAudioBuffer.numberSamples = audioMetricsData.getProcessSamples();
            sAMICoreAudioBuffer.data = new float[][]{new float[audioMetricsData.getProcessSamples() * this.LIZJ]};
            SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
            sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBuffer;
            sAMICoreBlock.audioData = new SAMICoreAudioBuffer[]{sAMICoreAudioBuffer};
            int processSamples = audioMetricsData.getProcessSamples();
            int i = 0;
            for (int i2 = 0; i2 < processSamples; i2++) {
                ArrayList<float[]> processFloatArrayData = audioMetricsData.getProcessFloatArrayData();
                if (processFloatArrayData != null) {
                    Iterator<float[]> it = processFloatArrayData.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        float[] next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        sAMICoreAudioBuffer.data[0][i] = next[i2];
                        i++;
                    }
                }
            }
            SAMICore sAMICore2 = this.LIZIZ;
            if (sAMICore2 != null && sAMICore2.SAMICoreProcess(sAMICoreBlock, null) == 0) {
                return;
            }
            LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final void checkAudioProcess(String str, ByteBuffer[] inout, int i, long j) {
        Intrinsics.checkNotNullParameter(inout, "inout");
        if (this.LJIIJ != null) {
            Aweme aweme = this.LJIIJ;
            Intrinsics.checkNotNull(aweme);
            if (TextUtils.equals(aweme.getAid(), str)) {
                AudioMetricsData audioMetricsData = new AudioMetricsData();
                audioMetricsData.setType(AudioMetricsData.Companion.getTYPE_PROCESS());
                ArrayList<float[]> arrayList = new ArrayList<>();
                for (ByteBuffer byteBuffer : inout) {
                    if (byteBuffer != null) {
                        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.order(ByteOrder.nativeOrder()).asFloatBuffer();
                        float[] fArr = new float[floatBufferAsFloatBuffer.capacity()];
                        floatBufferAsFloatBuffer.get(fArr);
                        arrayList.add(fArr);
                    }
                }
                audioMetricsData.setProcessFloatArrayData(arrayList);
                audioMetricsData.setProcessSamples(i);
                audioMetricsData.setProcessTimestamp(j);
                putData(audioMetricsData);
                return;
            }
        }
        C1G0S.LIZ("checkAudioProcess current Aweme null or not same aweme id");
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsFeedAudioMetricsDouyinHelper
    public final void checkAudioOpen(int i, int i2, int i3, int i4, Aweme aweme, String str) {
        byte[] bArrLIZ;
        C1G0S.LIZ("checkAudioOpen  start >>> ");
        if (!checkSwitchOpenOnce(aweme)) {
            C1G0S.LIZ("checkSwitchOpenOnce = false");
            return;
        }
        C1G0S.LIZ("checkAudioOpen");
        if (this.LJI == null) {
            if (PlayerSettingCenter.isReadAudioMetricsFromAsset().booleanValue()) {
                try {
                    bArrLIZ = C442410HGi.LIZ(C442650HHg.LIZ().getAssets().open("audio_metrics_v1.3.model"));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.ToolsFeedAudioMetricsDouyinHelper$Companion", "readModelFromAsset", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (bArrLIZ == null) {
                    bArrLIZ = null;
                }
                this.LJI = bArrLIZ;
            }
            if (this.LJI == null && this.LJI == null && !this.LJIIJJI) {
                this.LJIIJJI = true;
                IAudioModelService iAudioModelServiceAudioModelService = AVExternalServiceImpl.LIZ().audioModelService();
                if (iAudioModelServiceAudioModelService != null) {
                    iAudioModelServiceAudioModelService.fetchResourcesByRequirementsAndModelNames("", "audio_metrics", new IDownloadModelCallback() { // from class: X.0HMo
                        @Override // com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback
                        public final void onFailure() {
                            this.LIZ.LJIIJJI = false;
                            this.LIZ.LIZIZ();
                        }

                        @Override // com.ss.android.ugc.aweme.services.audio.IDownloadModelCallback
                        public final void onSuccess(String path) throws IOException {
                            byte[] bArrLIZ2;
                            Intrinsics.checkNotNullParameter(path, "path");
                            File file = new File(path);
                            if (file.exists()) {
                                C1G0Q c1g0q = this.LIZ;
                                if (file.exists()) {
                                    try {
                                        bArrLIZ2 = C442410HGi.LIZ(new FileInputStream(file));
                                    } catch (FileNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.too4", "reafitbytar", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    }
                                    c1g0q.LJI = bArrLIZ2;
                                } else {
                                    bArrLIZ2 = null;
                                    c1g0q.LJI = bArrLIZ2;
                                }
                            }
                            this.LIZ.LJIIJJI = false;
                        }
                    });
                }
            }
        }
        AudioMetricsData audioMetricsData = new AudioMetricsData();
        audioMetricsData.setType(AudioMetricsData.Companion.getTYPE_OPEN());
        audioMetricsData.setSamplerate(i);
        audioMetricsData.setChannels(i2);
        audioMetricsData.setDuration(i3);
        audioMetricsData.setFormat(i4);
        audioMetricsData.setAweme(aweme);
        audioMetricsData.setPlayVolumeOnStart((float) AudioUtils.getVolume());
        audioMetricsData.setFeedEnterMethod(str);
        putData(audioMetricsData);
    }
}
