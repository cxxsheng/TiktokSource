package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.speechsdk.SAMICore;
import com.mammon.speechsdk.SAMICoreCallBackListener;
import com.mammon.speechsdk.enums.SAMICoreCallBackEventType;
import com.mammon.speechsdk.enums.SAMICoreDataType;
import com.mammon.speechsdk.enums.SAMICoreIdentify;
import com.mammon.speechsdk.enums.SAMICorePropertyId;
import com.mammon.speechsdk.enums.SAMICoreTokenType;
import com.mammon.speechsdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.speechsdk.structures.SAMICoreAudioBin;
import com.mammon.speechsdk.structures.SAMICoreBlock;
import com.mammon.speechsdk.structures.SAMICoreServerEvent;
import com.mammon.speechsdk.structures.SAMICoreWebSocketConnectionEvent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1206830hOw {
    public final InterfaceC1206850hOy LIZ;
    public final InterfaceC1206860hOz LIZIZ;
    public final SAMICore LIZJ;
    public final C1206840hOx LIZLLL;
    public final SAMICoreAudioBin LJ;
    public final SAMICoreBlock LJFF;

    public final void LIZIZ(boolean z) {
        if (this.LIZJ.getHandle() != 0) {
            if (z) {
                this.LIZJ.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_ASR_Online_Force_Finish, null);
            }
            this.LIZJ.SAMICoreDestroyHandle();
        }
    }

    public final void LIZJ(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.LJ.audioData = buffer;
        if (this.LIZJ.getHandle() != 0) {
            this.LIZJ.SAMICoreProcess(this.LJFF, null);
            this.LIZ.onProcess(buffer);
        }
    }

    public final int LIZ(boolean z) {
        LIZIZ(true);
        this.LIZJ.setListener(this.LIZLLL);
        SAMICore sAMICore = this.LIZJ;
        SAMICoreIdentify sAMICoreIdentify = SAMICoreIdentify.SAMICoreIdentify_Streaming_ASR_Online;
        SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
        sAMICoreAsrContextCreateParameter.url = "wss://sami.bytedance.com/internal/api/v2/ws";
        sAMICoreAsrContextCreateParameter.format = "pcm";
        sAMICoreAsrContextCreateParameter.sampleRate = 16000;
        sAMICoreAsrContextCreateParameter.channel = 1;
        sAMICoreAsrContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_B;
        sAMICoreAsrContextCreateParameter.enable_audio_cache = z ? 1 : 0;
        sAMICoreAsrContextCreateParameter.enable_punctuation = this.LIZIZ.LIZ() ? 1 : 0;
        sAMICoreAsrContextCreateParameter.audio_cache_size = 320000;
        sAMICoreAsrContextCreateParameter.connect_timeout = ReportExperiment.REPORT_RANDOM_MAX;
        sAMICoreAsrContextCreateParameter.token = this.LIZIZ.getToken();
        sAMICoreAsrContextCreateParameter.appKey = this.LIZIZ.getAppkey();
        sAMICoreAsrContextCreateParameter.extra = this.LIZIZ.getExtra();
        return sAMICore.SAMICoreCreateHandleByIdentify(sAMICoreIdentify, sAMICoreAsrContextCreateParameter);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0hOx] */
    public C1206830hOw(InterfaceC1206850hOy consumer, InterfaceC1206860hOz provider) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = consumer;
        this.LIZIZ = provider;
        this.LIZJ = new SAMICore();
        this.LIZLLL = new SAMICoreCallBackListener() { // from class: X.0hOx
            @Override // com.mammon.speechsdk.SAMICoreCallBackListener
            public final void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
                SAMICoreWebSocketConnectionEvent sAMICoreWebSocketConnectionEvent;
                Object[] objArr;
                SAMICoreServerEvent sAMICoreServerEvent;
                Object[] objArr2;
                if (sAMICoreCallBackEventType != null) {
                    try {
                        int i = C1206870hP0.LIZ[sAMICoreCallBackEventType.ordinal()];
                        Object objFirstOrNull = null;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        this.LIZ.LIZ.onFailed();
                                        return;
                                    }
                                    return;
                                }
                                this.LIZ.LIZ.onFinished();
                                return;
                            }
                            if (sAMICoreBlock != null && (objArr2 = sAMICoreBlock.audioData) != null) {
                                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr2);
                            }
                            if ((objFirstOrNull instanceof SAMICoreServerEvent) && (sAMICoreServerEvent = (SAMICoreServerEvent) objFirstOrNull) != null) {
                                this.LIZ.LIZ.LIZ(sAMICoreServerEvent.textMsg, sAMICoreServerEvent.taskId);
                                return;
                            }
                            return;
                        }
                        if (sAMICoreBlock != null && (objArr = sAMICoreBlock.audioData) != null) {
                            objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr);
                        }
                        if ((objFirstOrNull instanceof SAMICoreWebSocketConnectionEvent) && (sAMICoreWebSocketConnectionEvent = (SAMICoreWebSocketConnectionEvent) objFirstOrNull) != null) {
                            this.LIZ.LIZ.onSocketStateChange(sAMICoreWebSocketConnectionEvent.state);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.asr.abi.AsrCore$coreListener$1", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "AsrCore", e.getMessage());
                    }
                }
            }
        };
        SAMICoreAudioBin sAMICoreAudioBin = new SAMICoreAudioBin();
        this.LJ = sAMICoreAudioBin;
        SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
        sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBin;
        sAMICoreBlock.audioData = new SAMICoreAudioBin[]{sAMICoreAudioBin};
        sAMICoreBlock.numberAudioData = 1;
        this.LJFF = sAMICoreBlock;
    }
}
