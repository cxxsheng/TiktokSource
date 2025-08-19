package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.impl.recognition.asr.engine.AsrEngine;
import com.bytedance.android.live.ai.impl.recognition.asr.task.RecognizeException;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940210aSu implements InterfaceC918800ZuN, InterfaceC940300aT3<C918700ZuD> {
    public final TransmitHandler LIZIZ;
    public AsrEngine LIZJ;
    public final C940370aTA LIZLLL;
    public final Deque<C918890ZuW> LIZ = new ArrayDeque();
    public final List<InterfaceC918960Zud> LJ = new ArrayList();
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    @Override // X.InterfaceC940300aT3
    public final void LIZLLL() {
        this.LIZIZ.post(new Runnable() { // from class: X.0aT4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
            }
        });
    }

    public final void LJI() {
        if (!((ArrayDeque) this.LIZ).isEmpty() && !this.LJFF.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule next request, all size =");
            sb.append(((ArrayDeque) this.LIZ).size());
            C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb));
            final C918890ZuW c918890ZuW = (C918890ZuW) ((ArrayDeque) this.LIZ).poll();
            if (c918890ZuW == null) {
                return;
            }
            Map<String, String> map = c918890ZuW.LJ;
            if (map != null) {
                HashMap map2 = (HashMap) map;
                if (map2.containsKey("micro_audio_slice_type") && ((String) map2.get("micro_audio_slice_type")).equals("tail")) {
                    this.LJFF.set(true);
                }
            }
            final C940370aTA c940370aTA = this.LIZLLL;
            c940370aTA.getClass();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c940370aTA.LIZ.LIZ.setListener(new C940290aT2(new InterfaceC940340aT7() { // from class: X.0aSx
                @Override // X.InterfaceC940340aT7
                public final void LIZ(int i, byte[] bArr) throws RecognizeException {
                    C940370aTA c940370aTA2 = c940370aTA;
                    C918890ZuW c918890ZuW2 = c918890ZuW;
                    InterfaceC940280aT1 interfaceC940280aT1 = this;
                    long j = jCurrentTimeMillis;
                    c940370aTA2.getClass();
                    String str = new String(bArr);
                    if (i != 1003) {
                        if (i == 1204) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                            try {
                                try {
                                    C918700ZuD c918700ZuD = (C918700ZuD) GsonHelper.get().fromJson(str, C918700ZuD.class);
                                    C918810ZuO c918810ZuOLIZ = c918700ZuD.LIZ();
                                    if (c918810ZuOLIZ != null) {
                                        c918810ZuOLIZ.LIZIZ = jCurrentTimeMillis2;
                                    }
                                    interfaceC940280aT1.LIZIZ(c918890ZuW2, c918700ZuD);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.ta.pro16.mic10", "pares", "java/lang/Exception", ProfileManager.VERSION);
                                    throw new RecognizeException(2, "parse result failed", e);
                                }
                            } catch (RecognizeException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.asr.ta.pro16.mic10", "lam56", "com/bytedance/android/live/ai/impl/recognition/asr/task/RecognizeException", ProfileManager.VERSION);
                                interfaceC940280aT1.LIZ(c918890ZuW2, e2);
                                return;
                            }
                        }
                        return;
                    }
                    interfaceC940280aT1.LIZ(c918890ZuW2, new RecognizeException(1, str));
                }
            }));
            HashMap map3 = (HashMap) c918890ZuW.LJ;
            if (map3.containsKey("micro_audio_slice_index") && map3.containsKey("micro_audio_slice_type")) {
                String str = (String) map3.get("micro_audio_slice_index");
                if (str.equals("0")) {
                    AsrEngine asrEngine = c940370aTA.LIZ;
                    asrEngine.LIZ.sendDirective(2001, "");
                    int iSendDirective = asrEngine.LIZ.sendDirective(1000, "");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start asr engine, code= ");
                    sb2.append(iSendDirective);
                    sb2.append(", audio slice index= ");
                    sb2.append(c918890ZuW.LIZ);
                    sb2.append(", micro slice index= ");
                    sb2.append(str);
                    String msg = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (iSendDirective != 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("engine start failed, code = ");
                        sb3.append(iSendDirective);
                        LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb3)));
                        c940370aTA.LIZ.LIZ();
                        return;
                    }
                }
                AsrEngine asrEngine2 = c940370aTA.LIZ;
                byte[] bArr = c918890ZuW.LIZLLL;
                AsrEngine.AsrMode asrMode = asrEngine2.LIZIZ;
                AsrEngine.AsrMode asrMode2 = AsrEngine.AsrMode.STREAM;
                if (asrMode == asrMode2) {
                    int iFeedAudio = asrEngine2.LIZ.feedAudio(bArr, bArr.length);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("feed audio data, code= ");
                    sb4.append(iFeedAudio);
                    sb4.append(", audio slice index= ");
                    sb4.append(c918890ZuW.LIZ);
                    sb4.append(", micro slice index= ");
                    sb4.append(str);
                    C918790ZuM.LIZ("Asr-AudioSliceProducer", StringBuilderCache.release(sb4));
                    if (iFeedAudio != 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("engine feed audio failed, code = ");
                        sb5.append(iFeedAudio);
                        LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb5)));
                        c940370aTA.LIZ.LIZ();
                        return;
                    }
                    if (!((String) map3.get("micro_audio_slice_type")).equals("tail")) {
                        C918790ZuM.LIZ("Asr-AudioSliceProducer", "non-tail micro audio slice, try feed next feed audio data");
                        LIZLLL();
                        return;
                    }
                    AsrEngine asrEngine3 = c940370aTA.LIZ;
                    if (asrEngine3.LIZIZ == asrMode2) {
                        int iSendDirective2 = asrEngine3.LIZ.sendDirective(1100, "");
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("tail micro audio slice, finish data, audio slice index= ");
                        sb6.append(c918890ZuW.LIZ);
                        sb6.append(", micro slice index= ");
                        sb6.append(str);
                        C918790ZuM.LIZIZ("Asr-AudioSliceProducer", StringBuilderCache.release(sb6));
                        if (iSendDirective2 != 0) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("engine finish feed audio failed, code = ");
                            sb7.append(iSendDirective2);
                            LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb7)));
                            c940370aTA.LIZ.LIZ();
                            return;
                        }
                        return;
                    }
                    throw new AssertionError("un-support operator in non-stream mode");
                }
                throw new AssertionError("can't do asr in non-stream mode");
            }
            LIZ(c918890ZuW, new RecognizeException(0, "micro_audio_slice_index or micro_audio_slice_type is not found in extra"));
        }
    }

    @Override // X.InterfaceC918800ZuN
    public final void LJ(InterfaceC918960Zud interfaceC918960Zud) {
        if (interfaceC918960Zud != null && !((ArrayList) this.LJ).contains(interfaceC918960Zud)) {
            ((ArrayList) this.LJ).add(interfaceC918960Zud);
        }
    }

    @Override // X.InterfaceC918800ZuN
    public final synchronized void LIZJ(C918890ZuW c918890ZuW) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submit request, id= ");
        sb.append(c918890ZuW.LIZ);
        C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb));
        ((ArrayDeque) this.LIZ).add(c918890ZuW);
        LJI();
    }

    public C940210aSu(C918710ZuE c918710ZuE) {
        new Runnable() { // from class: X.0aT5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
            }
        };
        InterfaceC940350aT8 interfaceC940350aT8 = c918710ZuE.LIZ;
        if (interfaceC940350aT8 == null) {
            return;
        }
        this.LIZJ = interfaceC940350aT8.LIZ(c918710ZuE);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MicroRecognizeManager_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZLLL = new C940370aTA(this.LIZJ);
    }

    public final synchronized void LJFF(C918890ZuW c918890ZuW) {
        long j;
        if (!((ArrayDeque) this.LIZ).isEmpty() && !this.LJFF.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule all request, all size =");
            sb.append(((ArrayDeque) this.LIZ).size());
            C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb));
            Iterator it = ((ArrayDeque) this.LIZ).iterator();
            long jMax = -2147483648L;
            while (it.hasNext()) {
                jMax = Math.max(jMax, ((C918890ZuW) it.next()).LIZ);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("last id = ");
            sb2.append(c918890ZuW.LIZ);
            sb2.append(", max id = ");
            sb2.append(jMax);
            C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb2));
            Iterator it2 = ((ArrayDeque) this.LIZ).iterator();
            while (it2.hasNext()) {
                C918890ZuW c918890ZuW2 = (C918890ZuW) it2.next();
                long j2 = c918890ZuW2.LIZ;
                if (j2 != jMax) {
                    HashMap map = (HashMap) c918890ZuW2.LJ;
                    if (map.containsKey("micro_audio_slice_index")) {
                        j = Long.parseLong((String) map.get("micro_audio_slice_index"));
                    } else {
                        j = 0;
                    }
                    it2.remove();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("remove request id = ");
                    sb3.append(c918890ZuW2.LIZ);
                    sb3.append(", micro audio slice index = ");
                    sb3.append(j);
                    C918790ZuM.LIZIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("last id = ");
                sb4.append(c918890ZuW.LIZ);
                sb4.append(", next id = ");
                sb4.append(j2);
                C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb4));
            }
            int size = ((ArrayDeque) this.LIZ).size();
            for (int i = 0; i < size; i++) {
                LJI();
            }
        }
    }

    @Override // X.InterfaceC940280aT1
    public final void LIZ(final C918890ZuW c918890ZuW, final RecognizeException recognizeException) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Zub
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                Iterator it = ((ArrayList) this.c.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC918960Zud) it.next()).LIZ(c918890ZuW, recognizeException);
                }
                Iterator it2 = ((ArrayDeque) this.c.LIZ).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((C918890ZuW) it2.next()).LIZ == c918890ZuW.LIZ) {
                            it2.remove();
                            i = 1;
                            break;
                        }
                    } else {
                        i = 0;
                        break;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request id: ");
                sb.append(c918890ZuW.LIZ);
                sb.append(" failed, remove same request count = ");
                sb.append(i);
                C918790ZuM.LIZ("ASR-MicroRecognizeManager", StringBuilderCache.release(sb));
                HashMap map = new HashMap();
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    map.put("asr_model_version", String.valueOf(iFeatureService.getFeatureManager().getFeature("asr_model_version", 0)));
                    map.put("asr_plugin_version", String.valueOf(iFeatureService.getFeatureManager().getFeature("asr_plugin_version", 0)));
                }
                map.put("id", String.valueOf(c918890ZuW.LIZ));
                map.put("result", "failed");
                map.put("audio_data_len", String.valueOf(c918890ZuW.LIZLLL.length));
                C918890ZuW c918890ZuW2 = c918890ZuW;
                map.put("audio_data_duration", String.valueOf(c918890ZuW2.LIZJ - c918890ZuW2.LIZIZ));
                map.put("error_code", String.valueOf(recognizeException.getCode()));
                map.put("error_msg", recognizeException.getMessage());
                C2359291HGy.LIZLLL().sendLog("livesdk_asr_recognize_result", map, new Object[0]);
                this.c.LJFF.set(false);
                this.c.LJFF(c918890ZuW);
            }
        });
    }

    @Override // X.InterfaceC940280aT1
    public final void LIZIZ(final C918890ZuW c918890ZuW, final C918700ZuD c918700ZuD) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Zuc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((ArrayList) this.c.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC918960Zud) it.next()).LIZIZ(c918890ZuW, c918700ZuD);
                }
                HashMap map = new HashMap();
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    map.put("asr_model_version", String.valueOf(iFeatureService.getFeatureManager().getFeature("asr_model_version", 0)));
                    map.put("asr_plugin_version", String.valueOf(iFeatureService.getFeatureManager().getFeature("asr_plugin_version", 0)));
                }
                map.put("id", String.valueOf(c918890ZuW.LIZ));
                map.put("result", "success");
                C918810ZuO c918810ZuOLIZ = c918700ZuD.LIZ();
                if (c918810ZuOLIZ != null) {
                    map.put("duration", String.valueOf(c918810ZuOLIZ.LIZIZ));
                }
                map.put("audio_data_len", String.valueOf(c918890ZuW.LIZLLL.length));
                C918890ZuW c918890ZuW2 = c918890ZuW;
                map.put("audio_data_duration", String.valueOf(c918890ZuW2.LIZJ - c918890ZuW2.LIZIZ));
                C2359291HGy.LIZLLL().sendLog("livesdk_asr_recognize_result", map, new Object[0]);
                this.c.LJFF.set(false);
                this.c.LJFF(c918890ZuW);
            }
        });
    }
}
