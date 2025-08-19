package com.bytedance.android.format.live.rips.interaction.cleanscreen.audio;

import X.C0P9F;
import X.C1708080uRP;
import X.C1E1P;
import X.C1E2L;
import X.C1E2M;
import X.C2179691ACe;
import X.C2279301E3h;
import X.InterfaceC2278411Dzw;
import X.InterfaceC644260P8r;
import X.RunnableC1353440lDP;
import android.os.CountDownTimer;
import android.text.SpannableString;
import com.bytedance.android.format.asr.FormatASRHelper$asrListener$1;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputApi;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveMessageServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.ALambdaS191S0101000_49;
import kotlin.jvm.internal.ALambdaS2S1111000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes46.dex */
public final class FormatLiveAudioLogic extends BasicRipsLogic<C1708080uRP> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1E1P Companion;
    public final Queue<C2179691ACe> audioDataQueue;
    public final C1E2L formatASRHelper;
    public final ReadOnlyProperty formatLiveAudioUIApi$delegate;
    public final ReadOnlyProperty formatLiveInputApi$delegate;
    public final ReadOnlyProperty formatLiveServiceLogic$delegate;
    public final ReadOnlyProperty formatRtcServiceLogic$delegate;
    public final ReadOnlyProperty liveMessageServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public InterfaceC2278411Dzw rtcService;
    public CountDownTimer timer;

    public static CountDownTimer android_os_CountDownTimer_fork_by_transmit_start(CountDownTimer countDownTimer) {
        if (countDownTimer != null) {
            CallbackContextCarrier.captureAndSet(countDownTimer);
        }
        return countDownTimer.start();
    }

    private final void feedAudioBuffer() {
        startGetVolumeInterval();
    }

    private final void resetRecord() {
        this.audioDataQueue.clear();
    }

    private final void startGetVolumeInterval() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            android_os_CountDownTimer_fork_by_transmit_start(countDownTimer);
        }
    }

    public final Long getRecordingTime() {
        return 0L;
    }

    private final InterfaceC2278411Dzw getFormatRtcService() {
        FormatLiveRtcServiceLogic formatRtcServiceLogic = getFormatRtcServiceLogic();
        if (formatRtcServiceLogic != null) {
            return formatRtcServiceLogic.d;
        }
        return null;
    }

    private final FormatLiveRtcServiceLogic getFormatRtcServiceLogic() {
        return (FormatLiveRtcServiceLogic) this.formatRtcServiceLogic$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final FormatLiveMessageServiceLogic getLiveMessageServiceLogic() {
        return (FormatLiveMessageServiceLogic) this.liveMessageServiceLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final IFormatLiveAudioUiApi getFormatLiveAudioUIApi() {
        return (IFormatLiveAudioUiApi) this.formatLiveAudioUIApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final IFormatLiveInputApi getFormatLiveInputApi() {
        return (IFormatLiveInputApi) this.formatLiveInputApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.formatLiveServiceLogic$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        init(getFormatRtcService());
        this.timer = new CountDownTimer() { // from class: X.1E1I
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    IFormatLiveAudioUiApi formatLiveAudioUIApi = this.LIZ.getFormatLiveAudioUIApi();
                    if (formatLiveAudioUIApi != null) {
                        formatLiveAudioUIApi.notifyAlready60s();
                    }
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            {
                super(60000L, 10L);
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                IFormatLiveAudioUiApi formatLiveAudioUIApi;
                if (j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && (formatLiveAudioUIApi = this.LIZ.getFormatLiveAudioUIApi()) != null) {
                    formatLiveAudioUIApi.setCountDownFrom10s(j);
                }
                C2179691ACe c2179691ACePoll = this.LIZ.audioDataQueue.poll();
                if (c2179691ACePoll == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getVolumeInterval ");
                sb.append(c2179691ACePoll);
                sb.append('}');
                ALogger.i("FormatLiveAudioLogic", StringBuilderCache.release(sb));
                ByteBuffer byteBuffer = c2179691ACePoll.LIZJ;
                int iRemaining = byteBuffer.remaining();
                byte[] bArr = new byte[iRemaining];
                byteBuffer.get(bArr, 0, iRemaining);
                if (iRemaining != byteBuffer.capacity()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" convert failed, buffer= ");
                    sb2.append(byteBuffer);
                    sb2.append(", bytes leg= ");
                    sb2.append(iRemaining);
                    ALogger.w("FormatLiveAudioLogic", StringBuilderCache.release(sb2));
                }
                this.LIZ.formatASRHelper.getClass();
                ALogger.i("FormatASRHelper", String.valueOf(iRemaining));
                SpeechEngine speechEngine = C2279301E3h.LIZ;
                SpeechEngine speechEngine2 = C2279301E3h.LIZ;
                if (speechEngine2 != null) {
                    speechEngine2.feedAudio(bArr, iRemaining);
                }
                IFormatLiveAudioUiApi formatLiveAudioUIApi2 = this.LIZ.getFormatLiveAudioUIApi();
                if (formatLiveAudioUIApi2 != null) {
                    formatLiveAudioUIApi2.setVolumeLevel(c2179691ACePoll.LJFF);
                }
            }
        };
    }

    public final void startRecord() {
        ALogger.i("FormatLiveAudioLogic", "startRecord");
        resetRecord();
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.rtcService;
        if (interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.startRecord();
        }
        startASR();
    }

    public final void stopASR() {
        this.formatASRHelper.getClass();
        SpeechEngine speechEngine = C2279301E3h.LIZ;
        ALogger.i("FormatSpeechSDKManager", "stopEngine");
        SpeechEngine speechEngine2 = C2279301E3h.LIZ;
        if (speechEngine2 != null) {
            speechEngine2.sendDirective(1001, "");
        }
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    public final void stopRecord() {
        ALogger.i("FormatLiveAudioLogic", "stopRecord");
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.rtcService;
        if (interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.stopRecord();
        }
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.formatASRHelper.getClass();
        SpeechEngine speechEngine = C2279301E3h.LIZ;
        ALogger.i("FormatSpeechSDKManager", "finishTalking");
        SpeechEngine speechEngine2 = C2279301E3h.LIZ;
        if (speechEngine2 != null) {
            speechEngine2.sendDirective(1100, "");
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.1E1P] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveAudioLogic.class, "formatLiveAudioUIApi", "getFormatLiveAudioUIApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveAudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveAudioLogic.class, "formatLiveInputApi", "getFormatLiveInputApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveInputApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveAudioLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveAudioLogic.class, "liveMessageServiceLogic", "getLiveMessageServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveMessageServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(FormatLiveAudioLogic.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(FormatLiveAudioLogic.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        Companion = new Object() { // from class: X.1E1P
        };
    }

    public final void startASR() {
        Integer numValueOf;
        C1E2L c1e2l = this.formatASRHelper;
        c1e2l.getClass();
        SpeechEngine speechEngine = C2279301E3h.LIZ;
        FormatASRHelper$asrListener$1 formatASRHelper$asrListener$1 = c1e2l.LIZJ;
        if (!C2279301E3h.LIZIZ) {
            C2279301E3h.LIZ();
        }
        SpeechEngine speechEngine2 = C2279301E3h.LIZ;
        if (speechEngine2 != null) {
            speechEngine2.setListener(formatASRHelper$asrListener$1);
        }
        ALogger.i("FormatSpeechSDKManager", "startEngine");
        SpeechEngine speechEngine3 = C2279301E3h.LIZ;
        if (speechEngine3 != null) {
            speechEngine3.sendDirective(2001, "");
        }
        SpeechEngine speechEngine4 = C2279301E3h.LIZ;
        if (speechEngine4 != null) {
            numValueOf = Integer.valueOf(speechEngine4.sendDirective(1000, ""));
            if (numValueOf != null) {
                if (numValueOf.intValue() == -700) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ERR_REC_CHECK_ENVIRONMENT_FAILED, ");
                    sb.append(numValueOf);
                    ALogger.e("FormatSpeechSDKManager", StringBuilderCache.release(sb));
                } else if (numValueOf.intValue() != 0) {
                }
            }
            feedAudioBuffer();
        }
        numValueOf = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ERR_NO_ERROR, ");
        sb2.append(numValueOf);
        ALogger.e("FormatSpeechSDKManager", StringBuilderCache.release(sb2));
        feedAudioBuffer();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1E1H] */
    private final void init(InterfaceC2278411Dzw interfaceC2278411Dzw) {
        this.rtcService = interfaceC2278411Dzw;
        ?? r0 = new InterfaceC644260P8r() { // from class: X.1E1H
            @Override // X.InterfaceC644260P8r
            public final void LIZ(C2179691ACe audioData) {
                Intrinsics.checkNotNullParameter(audioData, "audioData");
                ALogger.i("FormatLiveAudioLogic", "receive AudioFrame");
                this.LIZ.audioDataQueue.offer(audioData);
            }
        };
        if (interfaceC2278411Dzw != 0) {
            interfaceC2278411Dzw.LJI(r0);
        }
    }

    public final boolean sendASRResult(final String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        FormatLiveMessageServiceLogic liveMessageServiceLogic = getLiveMessageServiceLogic();
        if (liveMessageServiceLogic != null) {
            liveMessageServiceLogic.LJIL(content, "voice", new C0P9F() { // from class: X.1E1B
                @Override // X.C0P9F
                public final void onSuccess(long j) {
                    String nickName;
                    long jLongValue;
                    C2277931DzA c2277931DzA;
                    InterfaceC1702306eo<User> interfaceC1702306eoMl1;
                    User value;
                    String userId;
                    Long longOrNull;
                    C2277931DzA c2277931DzA2;
                    InterfaceC1702306eo<User> interfaceC1702306eoMl12;
                    User value2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message send ");
                    sb.append(j);
                    sb.append(": ");
                    sb.append(content);
                    ALogger.i("FormatLiveAudioLogic", StringBuilderCache.release(sb));
                    IFormatLiveInputApi formatLiveInputApi = this.getFormatLiveInputApi();
                    if (formatLiveInputApi != null) {
                        C1E1A c1e1a = new C1E1A();
                        String str = content;
                        FormatLiveAudioLogic formatLiveAudioLogic = this;
                        c1e1a.LIZ = new SpannableString(str);
                        FormatLiveServiceLogic formatLiveServiceLogic = formatLiveAudioLogic.getFormatLiveServiceLogic();
                        if (formatLiveServiceLogic == null || (c2277931DzA2 = formatLiveServiceLogic.c) == null || (interfaceC1702306eoMl12 = c2277931DzA2.Ml1()) == null || (value2 = interfaceC1702306eoMl12.getValue()) == null || (nickName = value2.getNickName()) == null) {
                            nickName = "";
                        }
                        c1e1a.LIZJ = nickName;
                        FormatLiveServiceLogic formatLiveServiceLogic2 = formatLiveAudioLogic.getFormatLiveServiceLogic();
                        if (formatLiveServiceLogic2 != null && (c2277931DzA = formatLiveServiceLogic2.c) != null && (interfaceC1702306eoMl1 = c2277931DzA.Ml1()) != null && (value = interfaceC1702306eoMl1.getValue()) != null && (userId = value.getUserId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId)) != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c1e1a.LJFF = jLongValue;
                        c1e1a.LJ = true;
                        c1e1a.LJI = true;
                        formatLiveInputApi.onMessageSendSuccess(c1e1a);
                    }
                    FormatLiveLogServiceLogic logServiceLogic = this.getLogServiceLogic();
                    if (logServiceLogic != null) {
                        KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                        logServiceLogic.LJIJ("format_live_tech_send_message_success", null);
                    }
                }

                @Override // X.C0P9F
                public final void LIZ(int i, long j, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message send ");
                    sb.append(j);
                    sb.append(" failed: ");
                    sb.append(i);
                    sb.append(' ');
                    sb.append(str);
                    ALogger.i("FormatLiveAudioLogic", StringBuilderCache.release(sb));
                    TransmitHandler transmitHandler = FormatUtil.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("chat消息发送失败: ");
                    sb2.append(i);
                    FormatUtil.LJIIZILJ(StringBuilderCache.release(sb2));
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119773), 0);
                    FormatLiveLogServiceLogic logServiceLogic = this.getLogServiceLogic();
                    if (logServiceLogic != null) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("error_code", String.valueOf(i));
                        linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
                        logServiceLogic.LJIJ("format_live_tech_send_message_fail", linkedHashMap);
                    }
                }
            });
            return true;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic$formatASRHelper$1] */
    public FormatLiveAudioLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatLiveAudioUIApi$delegate = getInjectionAware().LJI(this, IFormatLiveAudioUiApi.class, null);
        this.formatLiveInputApi$delegate = getInjectionAware().LJI(this, IFormatLiveInputApi.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.liveMessageServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveMessageServiceLogic.class, null);
        this.audioDataQueue = new LinkedList();
        this.formatRtcServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveRtcServiceLogic.class, null);
        this.formatLiveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.formatASRHelper = new C1E2L(new C1E2M() { // from class: com.bytedance.android.format.live.rips.interaction.cleanscreen.audio.FormatLiveAudioLogic$formatASRHelper$1
            @Override // X.C1E2M
            public final void onSpeechEngineStop(int i) {
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                FormatUtil.LIZ.post(new RunnableC1353440lDP(new ALambdaS191S0101000_49(this.LIZ, i, 0)));
            }

            @Override // X.C1E2M
            public final void onSpeechRecognize(String info, boolean z, int i) {
                Intrinsics.checkNotNullParameter(info, "info");
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                FormatUtil.LIZ.post(new RunnableC1353440lDP(new ALambdaS2S1111000_49(this.LIZ, info, z, i, 0)));
            }
        });
    }
}
