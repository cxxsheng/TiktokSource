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
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0aSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940220aSv implements InterfaceC918800ZuN, InterfaceC940280aT1<C918700ZuD> {
    public final TransmitHandler LIZIZ;
    public AsrEngine LIZJ;
    public final C940360aT9 LIZLLL;
    public final Deque<C918890ZuW> LIZ = new ArrayDeque();
    public final List<InterfaceC918960Zud> LJ = new ArrayList();
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    public final void LJFF() {
        if (!((ArrayDeque) this.LIZ).isEmpty() && !this.LJFF.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("schedule next request, all size =");
            sb.append(((ArrayDeque) this.LIZ).size());
            C918790ZuM.LIZ("LAI-ASR-RecognizeManager", StringBuilderCache.release(sb));
            final C918890ZuW c918890ZuW = (C918890ZuW) ((ArrayDeque) this.LIZ).poll();
            if (c918890ZuW == null) {
                return;
            }
            this.LJFF.set(true);
            final C940360aT9 c940360aT9 = this.LIZLLL;
            if (c940360aT9.LIZ == null) {
                LIZ(c918890ZuW, new RecognizeException(1, "engine is null"));
                return;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            c940360aT9.LIZ.LIZ.setListener(new C940290aT2(new InterfaceC940340aT7() { // from class: X.0aSw
                @Override // X.InterfaceC940340aT7
                public final void LIZ(int i, byte[] bArr) throws RecognizeException {
                    C940360aT9 c940360aT92 = c940360aT9;
                    C918890ZuW c918890ZuW2 = c918890ZuW;
                    InterfaceC940280aT1 interfaceC940280aT1 = this;
                    long j = jCurrentTimeMillis;
                    c940360aT92.getClass();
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
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.ta.pro16.def16", "pares", "java/lang/Exception", ProfileManager.VERSION);
                                    throw new RecognizeException(2, "parse result failed", e);
                                }
                            } catch (RecognizeException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.ai.im.rec4.asr.ta.pro16.def16", "lam56", "com/bytedance/android/live/ai/impl/recognition/asr/task/RecognizeException", ProfileManager.VERSION);
                                interfaceC940280aT1.LIZ(c918890ZuW2, e2);
                                return;
                            }
                        }
                        return;
                    }
                    interfaceC940280aT1.LIZ(c918890ZuW2, new RecognizeException(1, str));
                }
            }));
            AsrEngine asrEngine = c940360aT9.LIZ;
            asrEngine.LIZ.sendDirective(2001, "");
            int iSendDirective = asrEngine.LIZ.sendDirective(1000, "");
            if (iSendDirective != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("engine start failed, code = ");
                sb2.append(iSendDirective);
                LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb2)));
                return;
            }
            AsrEngine asrEngine2 = c940360aT9.LIZ;
            byte[] bArr = c918890ZuW.LIZLLL;
            AsrEngine.AsrMode asrMode = asrEngine2.LIZIZ;
            AsrEngine.AsrMode asrMode2 = AsrEngine.AsrMode.STREAM;
            if (asrMode == asrMode2) {
                int iFeedAudio = asrEngine2.LIZ.feedAudio(bArr, bArr.length);
                if (iFeedAudio != 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("engine feed audio failed, code = ");
                    sb3.append(iFeedAudio);
                    LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb3)));
                    return;
                }
                AsrEngine asrEngine3 = c940360aT9.LIZ;
                if (asrEngine3.LIZIZ == asrMode2) {
                    int iSendDirective2 = asrEngine3.LIZ.sendDirective(1100, "");
                    if (iSendDirective2 != 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("engine finish feed audio failed, code = ");
                        sb4.append(iSendDirective2);
                        LIZ(c918890ZuW, new RecognizeException(1, StringBuilderCache.release(sb4)));
                        return;
                    }
                    return;
                }
                throw new AssertionError("un-support operator in non-stream mode");
            }
            throw new AssertionError("can't do asr in non-stream mode");
        }
    }

    @Override // X.InterfaceC918800ZuN
    public final void LJ(InterfaceC918960Zud interfaceC918960Zud) {
        if (interfaceC918960Zud != null && !((ArrayList) this.LJ).contains(interfaceC918960Zud)) {
            ((ArrayList) this.LJ).add(interfaceC918960Zud);
        }
    }

    @Override // X.InterfaceC918800ZuN
    public final void LIZJ(C918890ZuW c918890ZuW) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submit request, id= ");
        sb.append(c918890ZuW.LIZ);
        C918790ZuM.LIZ("LAI-ASR-RecognizeManager", StringBuilderCache.release(sb));
        ((ArrayDeque) this.LIZ).add(c918890ZuW);
        LJFF();
    }

    public C940220aSv(C918710ZuE c918710ZuE) {
        new Runnable() { // from class: X.0aT6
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
        QmiHandler.setName2(transmitHandler, "RecognizeManager_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZLLL = new C940360aT9(this.LIZJ);
    }

    @Override // X.InterfaceC940280aT1
    public final void LIZ(final C918890ZuW c918890ZuW, final RecognizeException recognizeException) {
        this.LIZIZ.post(new Runnable() { // from class: X.0Zua
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((ArrayList) this.c.LJ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC918960Zud) it.next()).LIZ(c918890ZuW, recognizeException);
                }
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
                this.c.LJFF();
            }
        });
    }

    @Override // X.InterfaceC940280aT1
    public final void LIZIZ(final C918890ZuW c918890ZuW, final C918700ZuD c918700ZuD) {
        this.LIZIZ.post(new Runnable() { // from class: X.0ZuZ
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
                this.c.LJFF();
            }
        });
    }
}
