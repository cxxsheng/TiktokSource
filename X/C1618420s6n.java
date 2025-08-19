package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.SAMICoreCallBackListener;
import com.mammon.audiosdk.enums.SAMICoreCallBackEventType;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICoreIdentify;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.enums.SAMICoreTokenType;
import com.mammon.audiosdk.structures.SAMICoreAsrContextCreateParameter;
import com.mammon.audiosdk.structures.SAMICoreAudioBin;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreServerEvent;
import com.mammon.audiosdk.structures.SAMICoreWebSocketConnectionEvent;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618420s6n implements IToolsSearchAsrCoreImpl {
    public final Function1<Integer, Unit> LIZ;
    public final Function2<String, String, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<byte[], Unit> LJ;
    public final Function0<String> LJFF;
    public final Function0<String> LJI;
    public final Function0<String> LJII;
    public final Function0<IToolsSearchAsrCoreImpl.SearchAsrCoreParams> LJIIIIZZ;
    public final SAMICore LJIIIZ;
    public final C1618430s6o LJIIJ;
    public final SAMICoreAudioBin LJIIJJI;
    public final SAMICoreBlock LJIIL;

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl
    public final void destroyHandle(boolean z) {
        if (this.LJIIIZ.getHandle() != 0) {
            if (z) {
                this.LJIIIZ.SAMICoreSetProperty(SAMICorePropertyId.SAMICorePropertyId_ASR_Online_Force_Finish, null);
            }
            this.LJIIIZ.SAMICoreDestroyHandle();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl
    public final void safeProcess(byte[] buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.LJIIJJI.audioData = buffer;
        if (this.LJIIIZ.getHandle() != 0) {
            this.LJIIIZ.SAMICoreProcess(this.LJIIL, null);
            this.LJ.invoke(buffer);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsSearchAsrCoreImpl
    public final int createHandle(boolean z) {
        destroyHandle(true);
        this.LJIIIZ.setListener(this.LJIIJ);
        SAMICore sAMICore = this.LJIIIZ;
        SAMICoreIdentify sAMICoreIdentify = SAMICoreIdentify.SAMICoreIdentify_Streaming_ASR_Online;
        IToolsSearchAsrCoreImpl.SearchAsrCoreParams searchAsrCoreParamsInvoke = this.LJIIIIZZ.invoke();
        SAMICoreAsrContextCreateParameter sAMICoreAsrContextCreateParameter = new SAMICoreAsrContextCreateParameter();
        sAMICoreAsrContextCreateParameter.url = searchAsrCoreParamsInvoke.getUrl();
        sAMICoreAsrContextCreateParameter.format = searchAsrCoreParamsInvoke.getFormat();
        sAMICoreAsrContextCreateParameter.sampleRate = searchAsrCoreParamsInvoke.getSampleRate();
        sAMICoreAsrContextCreateParameter.channel = searchAsrCoreParamsInvoke.getChannel();
        sAMICoreAsrContextCreateParameter.tokenType = SAMICoreTokenType.TOKEN_TO_B;
        sAMICoreAsrContextCreateParameter.enable_audio_cache = z ? 1 : 0;
        sAMICoreAsrContextCreateParameter.audio_cache_size = searchAsrCoreParamsInvoke.getAudioCacheSize();
        sAMICoreAsrContextCreateParameter.connect_timeout = searchAsrCoreParamsInvoke.getConnectTimeout();
        sAMICoreAsrContextCreateParameter.token = this.LJFF.invoke();
        sAMICoreAsrContextCreateParameter.appKey = this.LJI.invoke();
        sAMICoreAsrContextCreateParameter.extra = this.LJII.invoke();
        return sAMICore.SAMICoreCreateHandleByIdentify(sAMICoreIdentify, sAMICoreAsrContextCreateParameter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0s6o] */
    public C1618420s6n(Function1<? super Integer, Unit> consumerOnSocketStateChange, Function2<? super String, ? super String, Unit> consumerOnRecognizing, Function0<Unit> consumerOnFinished, Function0<Unit> consumerOnFail, Function1<? super byte[], Unit> consumerOnProcess, Function0<String> providerGetToken, Function0<String> providerGetAppkey, Function0<String> providerGetExtra, Function0<IToolsSearchAsrCoreImpl.SearchAsrCoreParams> paramsProvider) {
        Intrinsics.checkNotNullParameter(consumerOnSocketStateChange, "consumerOnSocketStateChange");
        Intrinsics.checkNotNullParameter(consumerOnRecognizing, "consumerOnRecognizing");
        Intrinsics.checkNotNullParameter(consumerOnFinished, "consumerOnFinished");
        Intrinsics.checkNotNullParameter(consumerOnFail, "consumerOnFail");
        Intrinsics.checkNotNullParameter(consumerOnProcess, "consumerOnProcess");
        Intrinsics.checkNotNullParameter(providerGetToken, "providerGetToken");
        Intrinsics.checkNotNullParameter(providerGetAppkey, "providerGetAppkey");
        Intrinsics.checkNotNullParameter(providerGetExtra, "providerGetExtra");
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        this.LIZ = consumerOnSocketStateChange;
        this.LIZIZ = consumerOnRecognizing;
        this.LIZJ = consumerOnFinished;
        this.LIZLLL = consumerOnFail;
        this.LJ = consumerOnProcess;
        this.LJFF = providerGetToken;
        this.LJI = providerGetAppkey;
        this.LJII = providerGetExtra;
        this.LJIIIIZZ = paramsProvider;
        this.LJIIIZ = new SAMICore();
        this.LJIIJ = new SAMICoreCallBackListener() { // from class: X.0s6o
            @Override // com.mammon.audiosdk.SAMICoreCallBackListener
            public final void onMessageReceived(SAMICoreCallBackEventType sAMICoreCallBackEventType, SAMICoreBlock sAMICoreBlock) {
                SAMICoreWebSocketConnectionEvent sAMICoreWebSocketConnectionEvent;
                Object[] objArr;
                SAMICoreServerEvent sAMICoreServerEvent;
                Object[] objArr2;
                if (sAMICoreCallBackEventType != null) {
                    try {
                        int i = C1618450s6q.LIZ[sAMICoreCallBackEventType.ordinal()];
                        Object objFirstOrNull = null;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4) {
                                        this.LIZ.LIZLLL.invoke();
                                        return;
                                    }
                                    return;
                                }
                                this.LIZ.LIZJ.invoke();
                                return;
                            }
                            if (sAMICoreBlock != null && (objArr2 = sAMICoreBlock.audioData) != null) {
                                objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr2);
                            }
                            if ((objFirstOrNull instanceof SAMICoreServerEvent) && (sAMICoreServerEvent = (SAMICoreServerEvent) objFirstOrNull) != null) {
                                this.LIZ.LIZIZ.invoke(sAMICoreServerEvent.textMsg, sAMICoreServerEvent.taskId);
                                return;
                            }
                            return;
                        }
                        if (sAMICoreBlock != null && (objArr = sAMICoreBlock.audioData) != null) {
                            objFirstOrNull = ArraysKt___ArraysKt.firstOrNull(objArr);
                        }
                        if ((objFirstOrNull instanceof SAMICoreWebSocketConnectionEvent) && (sAMICoreWebSocketConnectionEvent = (SAMICoreWebSocketConnectionEvent) objFirstOrNull) != null) {
                            this.LIZ.LIZ.invoke(Integer.valueOf(sAMICoreWebSocketConnectionEvent.state));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.ToolsSearchAsrCoreImpl$coreListener$1", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
                        String message = e.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        C1181130gjU.LIZIZ("voice_search", message, e);
                    }
                }
            }
        };
        SAMICoreAudioBin sAMICoreAudioBin = new SAMICoreAudioBin();
        this.LJIIJJI = sAMICoreAudioBin;
        SAMICoreBlock sAMICoreBlock = new SAMICoreBlock();
        sAMICoreBlock.dataType = SAMICoreDataType.SAMICoreDataType_AudioBin;
        sAMICoreBlock.audioData = new SAMICoreAudioBin[]{sAMICoreAudioBin};
        sAMICoreBlock.numberAudioData = 1;
        this.LJIIL = sAMICoreBlock;
    }
}
