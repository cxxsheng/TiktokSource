package Y;

import O.O;
import X.C0AKR;
import X.C1261570ipE;
import X.C1261580ipF;
import X.C1267690iz6;
import X.C1282220jMX;
import X.C1423700n2j;
import X.C19853012fF;
import X.C1IIR;
import X.C1IIU;
import X.C1IIV;
import X.C2272541DqT;
import X.C2279341E3l;
import X.C2332081GAh;
import X.C2348811GqC;
import X.C2370611HkG;
import X.C2370691HkO;
import X.C2370711HkQ;
import X.C2370781HkX;
import X.C2370841Hkd;
import X.C2371121Hl5;
import X.C2372251Hmu;
import X.C2372361Hn5;
import X.C2376681Hu3;
import X.C2376751HuA;
import X.C2378191HwU;
import X.C2381611I4u;
import X.C2381631I4w;
import X.C2381641I4x;
import X.C2381651I4y;
import X.C2383741ICz;
import X.C2385091IIe;
import X.C559630LqQ;
import X.C997103oM;
import X.InterfaceC2272721Dql;
import X.InterfaceC2372351Hn4;
import X.RunnableC2371161Hl9;
import android.media.MediaRecorder;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.IThreadPriority;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.event.GestureGiftGuideEvent;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.mediarecorder.MediaRecorderEntry;
import com.bytedance.common.jato.view.ViewInfoManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.http.parser.StreamParser;
import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.safemode.SmartProtected.state.QuietState;
import com.bytedance.ies.ugc.nunki.impl.optimize.MainThreadDelayExecutorByVSyncExp;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.facebook.common.internal.ImmutableMap;
import com.relax.BackendWorker;
import com.relax.BackendWorkerJNI;
import com.relax.embedding.LLog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioKevaHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rig.RigServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class ARunnableS388S0100000_52 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$1(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        QuietState.LJIIIZ((QuietState) aRunnableS388S0100000_52.l0);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IllegalAccessException, IOException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$12(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        ((C2370611HkG) aRunnableS388S0100000_52.l0).LIZ();
    }

    public static final void run$3(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        ((C2385091IIe) aRunnableS388S0100000_52.l0).LJJI();
    }

    public static final void run$8(ARunnableS388S0100000_52 aRunnableS388S0100000_52) throws JSONException {
        ((C2381611I4u) aRunnableS388S0100000_52.l0).LJJIIJ();
    }

    public static final void run$9(ARunnableS388S0100000_52 aRunnableS388S0100000_52) throws JSONException {
        ((C2381611I4u) aRunnableS388S0100000_52.l0).LJJIII();
    }

    public static final void run$10(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        ((C2381641I4x) aRunnableS388S0100000_52.l0).LIZ.LJJIFFI();
    }

    public static final void run$13(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        C2370691HkO c2370691HkO = (C2370691HkO) aRunnableS388S0100000_52.l0;
        if (c2370691HkO != null) {
            c2370691HkO.LIZ(-2, -999, "Request cancelled before execution");
        }
    }

    public static final void run$15(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        ((C2383741ICz) aRunnableS388S0100000_52.l0).LJIL = -1L;
    }

    public static final void run$16(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        C2383741ICz c2383741ICz = (C2383741ICz) aRunnableS388S0100000_52.l0;
        if (c2383741ICz.LJ) {
            c2383741ICz.LJJI.LIZ("FWatchDog", "receive a ANR msg!");
            c2383741ICz.LIZ();
            c2383741ICz.LJIL = -1L;
            c2383741ICz.LJJ = false;
        }
    }

    public static final void run$4(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        C1IIR c1iir = (C1IIR) aRunnableS388S0100000_52.l0;
        try {
            MediaRecorder mediaRecorder = c1iir.LIZIZ;
            if (mediaRecorder != null) {
                mediaRecorder.reset();
            }
            c1iir.LIZIZ();
            c1iir.LJ = SystemClock.uptimeMillis();
            MediaRecorderEntry.start(c1iir.LIZIZ, TokenCert.with("bpea-creator_feedback_audio_button"));
            c1iir.LIZLLL.LIZ(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.cre4", "rea1st", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            IMLog.e("CreatorAudioRecordManager", O.C("start exception = ", StackTraceUtils.getStackTraceString(e)));
        }
        C1IIV c1iiv = c1iir.LIZLLL;
        if (c1iiv != null) {
            c1iiv.LIZIZ(AudioRecordStatus.RECORD_START, new C1IIU().LIZ);
        }
    }

    public static final void run$6(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        ArrayList<Runnable> arrayList;
        BackendWorker backendWorker = (BackendWorker) aRunnableS388S0100000_52.l0;
        backendWorker.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
        synchronized (backendWorker) {
            backendWorker.LIZIZ = Looper.myLooper();
            TransmitHandler transmitHandler = new TransmitHandler(backendWorker.LIZIZ);
            QmiHandler.setName2(transmitHandler, "BackendWorker_lambda$new$0_mHandler");
            backendWorker.LIZLLL = transmitHandler;
            arrayList = backendWorker.LJFF;
            backendWorker.LJFF = null;
        }
        backendWorker.LIZ = new BackendWorkerJNI();
        if (arrayList != null) {
            Iterator<Runnable> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        Looper.loop();
        LLog.i("BackendWorker quit loop");
    }

    public static final void run$0(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        C2370711HkQ c2370711HkQ = (C2370711HkQ) aRunnableS388S0100000_52.l0;
        c2370711HkQ.getClass();
        C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
        long j = c2370781HkX.LJIIIZ;
        C2370841Hkd.LIZIZ("CheckingState", String.format("start stage: %d timeStamp: %d diff: %d", Long.valueOf(c2370781HkX.LIZ()), Long.valueOf(j), Long.valueOf(System.currentTimeMillis() - j)));
        if (j != 0 && System.currentTimeMillis() - j > c2370781HkX.LIZ()) {
            C2370841Hkd.LJ("CheckingState", String.format("start stage: %d timeStamp: %d diff: %d", Long.valueOf(c2370781HkX.LIZ()), Long.valueOf(j), Long.valueOf(System.currentTimeMillis() - j)));
            ExceptionManager exceptionManagerLJ = c2370711HkQ.LJ();
            exceptionManagerLJ.LIZ.LIZ().clear();
            exceptionManagerLJ.LJIIIIZZ(exceptionManagerLJ.LJII, exceptionManagerLJ.LIZ.LIZ());
            c2370711HkQ.LJIIIIZZ(c2370711HkQ.LIZ.LIZ, null);
            c2370711HkQ.LIZ.LJIIL.shutdown();
        }
    }

    public static final void run$11(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        C2371121Hl5 c2371121Hl5 = (C2371121Hl5) aRunnableS388S0100000_52.l0;
        c2371121Hl5.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            for (RunnableC2371161Hl9 runnableC2371161Hl9Poll = c2371121Hl5.LIZIZ.poll(); runnableC2371161Hl9Poll != null; runnableC2371161Hl9Poll = c2371121Hl5.LIZIZ.poll()) {
                long j = runnableC2371161Hl9Poll.b;
                if (j <= jUptimeMillis) {
                    CopyOnWriteArrayList<Runnable> copyOnWriteArrayList = MainThreadDelayExecutorByVSyncExp.LIZ;
                    if (((Boolean) MainThreadDelayExecutorByVSyncExp.LIZIZ.getValue()).booleanValue()) {
                        MainThreadDelayExecutorByVSyncExp.LIZ.add(runnableC2371161Hl9Poll);
                        C19853012fF.LIZ(runnableC2371161Hl9Poll);
                    } else {
                        runnableC2371161Hl9Poll.run();
                    }
                } else {
                    c2371121Hl5.LIZ.postDelayed(runnableC2371161Hl9Poll.a, j - jUptimeMillis);
                }
                if (System.currentTimeMillis() - jUptimeMillis > c2371121Hl5.LJFF.LIZLLL()) {
                    break;
                }
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.nun.im.sch4.h.mai16", "lam21wor3", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.nun.im.sch4.h.mai16", "lam21wor3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        synchronized (c2371121Hl5.LJ) {
            if (c2371121Hl5.LIZIZ.size() > 0) {
                long jLJFF = c2371121Hl5.LJFF.LJFF();
                c2371121Hl5.LIZ.postDelayed(new ARunnableS388S0100000_52(c2371121Hl5, 11), jLJFF);
            } else {
                c2371121Hl5.LIZLLL = false;
            }
        }
    }

    public static final void run$17(ARunnableS388S0100000_52 aRunnableS388S0100000_52) throws IOException {
        C2376681Hu3 this$0 = (C2376681Hu3) aRunnableS388S0100000_52.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (this$0.LJIIIZ.LIZIZ == 0) {
                this$0.LJIIIZ.LIZIZ = System.currentTimeMillis();
            }
            IThreadPriority iThreadPriority = this$0.LJ;
            if (iThreadPriority != null) {
                iThreadPriority.boostThreadPriority();
            }
            synchronized (this$0.LJI) {
                while (this$0.LJFF == 0) {
                    while (this$0.LJII) {
                        this$0.LJIIL.i("ZeroCopyChunkReader", "producer release lock");
                        this$0.LJI.wait();
                    }
                    C2376751HuA c2376751HuALIZIZ = this$0.LIZIZ("producer");
                    this$0.LJIIL.i("ZeroCopyChunkReader", Intrinsics.stringPlus("producer offer a event, ", Integer.valueOf(c2376751HuALIZIZ.LIZ)));
                    this$0.LJIIIIZZ.offer(c2376751HuALIZIZ);
                }
            }
            StreamParser.safeClose(this$0.LJIIJ);
            IThreadPriority iThreadPriority2 = this$0.LJ;
            if (iThreadPriority2 != null) {
                iThreadPriority2.resetThreadPriority();
            }
        } catch (Throwable th) {
            try {
                StreamParser.safeClose(this$0.LJIIJ);
                IThreadPriority iThreadPriority3 = this$0.LJ;
                if (iThreadPriority3 != null) {
                    iThreadPriority3.resetThreadPriority();
                    throw th;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.chunkstreamprediction.n.zerocopy.ZeroCopyChunkReader", "asyncLoad$lambda-4", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            throw th;
        }
    }

    public static final void run$2(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        int iFeedAudio;
        C2385091IIe c2385091IIe = (C2385091IIe) aRunnableS388S0100000_52.l0;
        while (true) {
            if (!c2385091IIe.LJJIIJ) {
                break;
            }
            int i = c2385091IIe.LJJIII.get();
            int i2 = c2385091IIe.LJJIL.get();
            if (i >= 0 && i < i2) {
                try {
                    Keva keva = (Keva) AudioKevaHelper.LIZ.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audio_asr_buffer_data_key_");
                    sb.append(i);
                    byte[] bytesJustDisk = keva.getBytesJustDisk(StringBuilderCache.release(sb), null);
                    if (bytesJustDisk != null) {
                        AudioASRHelper audioASRHelper = c2385091IIe.LJIJJ;
                        int length = bytesJustDisk.length;
                        audioASRHelper.getClass();
                        SpeechEngine speechEngine = C2279341E3l.LIZ;
                        SpeechEngine speechEngine2 = C2279341E3l.LIZ;
                        if (speechEngine2 != null) {
                            iFeedAudio = speechEngine2.feedAudio(bytesJustDisk, length);
                            if (iFeedAudio != 0) {
                            }
                        } else {
                            iFeedAudio = -1;
                        }
                        IMLog.LIZJ("Feed audio failed." + iFeedAudio);
                    } else {
                        IMLog.LIZJ("currentBuffer is null");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "lambda$feedAudioBuffer$3", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LIZJ(e);
                    String stackTraceString = StackTraceUtils.getStackTraceString(e);
                    IMLog.LIZJ("feedAudioBuffer fail = " + stackTraceString);
                    C2348811GqC c2348811GqC = c2385091IIe.LJIJI;
                    c2348811GqC.getClass();
                    C2348811GqC.LJFF(c2348811GqC, 9, stackTraceString, 4);
                }
                c2385091IIe.LJJIII.incrementAndGet();
            } else if (c2385091IIe.LJJJ) {
                IMLog.i("stop record, feed all audio, stop feed buffer");
                break;
            }
        }
        IMLog.i("not ASRIng, finishTalking");
        try {
            c2385091IIe.LJIJJ.getClass();
            SpeechEngine speechEngine3 = C2279341E3l.LIZ;
            IMLog.i("finishTalking");
            SpeechEngine speechEngine4 = C2279341E3l.LIZ;
            if (speechEngine4 != null) {
                speechEngine4.sendDirective(1100, "");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "lambda$feedAudioBuffer$3", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("feedAudioBuffer fail = " + StackTraceUtils.getStackTraceString(e2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$14(Y.ARunnableS388S0100000_52 r13) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS388S0100000_52.run$14(Y.ARunnableS388S0100000_52):void");
    }

    public static final void run$5(ARunnableS388S0100000_52 aRunnableS388S0100000_52) throws JSONException {
        JSONObject jSONObject;
        C1261580ipF c1261580ipFLIZ;
        InterfaceC2372351Hn4 interfaceC2372351Hn4;
        C2372361Hn5 c2372361Hn5 = (C2372361Hn5) aRunnableS388S0100000_52.l0;
        boolean z = false;
        if (c2372361Hn5.LJIJI && (interfaceC2372351Hn4 = c2372361Hn5.LJIILLIIL) != null) {
            c2372361Hn5.LJIJI = false;
            ((C2332081GAh) interfaceC2372351Hn4).stop();
            z = true;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(Scene.SCENE_SERVICE, c2372361Hn5.LJIILJJIL);
            jSONObject2.put("leaked", ViewInfoManager.getInstance().getLeakedViewCount());
            jSONObject2.put("detached", ViewInfoManager.getInstance().getActiveDetachedViewCount());
            jSONObject2.put("not_attached", ViewInfoManager.getInstance().getActiveNotAttachedViewCount());
            jSONObject2.put("attached", ViewInfoManager.getInstance().getActiveAttachedViewCount());
            jSONObject2.put("active", ViewInfoManager.getInstance().getActiveViewCount());
            jSONObject2.put("created", ViewInfoManager.getInstance().getCreatedHistoryViewCount());
            jSONObject2.put("destroyed", ViewInfoManager.getInstance().getDestroyedHistoryViewCount());
            jSONObject2.put("rn_active", ViewInfoManager.getInstance().getActiveRenderNodeCount());
            jSONObject2.put("rn_created", ViewInfoManager.getInstance().getRenderNodeCreatedCount());
            jSONObject2.put("rn_destroyed", ViewInfoManager.getInstance().getRenderNodeDestroyedCount());
            jSONObject2.put("rn_created_main", ViewInfoManager.getInstance().getMainThreadCreatedRenderNodeCount());
            jSONObject2.put("leaked_diff", ViewInfoManager.getInstance().getLeakedViewCount() - c2372361Hn5.LIZ);
            jSONObject2.put("detached_diff", ViewInfoManager.getInstance().getActiveDetachedViewCount() - c2372361Hn5.LIZIZ);
            jSONObject2.put("not_attached_diff", ViewInfoManager.getInstance().getActiveNotAttachedViewCount() - c2372361Hn5.LIZJ);
            jSONObject2.put("attached_diff", ViewInfoManager.getInstance().getActiveAttachedViewCount() - c2372361Hn5.LIZLLL);
            jSONObject2.put("active_diff", ViewInfoManager.getInstance().getActiveViewCount() - c2372361Hn5.LJ);
            jSONObject2.put("created_diff", ViewInfoManager.getInstance().getCreatedHistoryViewCount() - c2372361Hn5.LJFF);
            jSONObject2.put("destroyed_diff", ViewInfoManager.getInstance().getDestroyedHistoryViewCount() - c2372361Hn5.LJI);
            jSONObject2.put("rn_active_diff", ViewInfoManager.getInstance().getActiveRenderNodeCount() - c2372361Hn5.LJII);
            jSONObject2.put("rn_created_diff", ViewInfoManager.getInstance().getRenderNodeCreatedCount() - c2372361Hn5.LJIIIIZZ);
            jSONObject2.put("rn_destroyed_diff", ViewInfoManager.getInstance().getRenderNodeDestroyedCount() - c2372361Hn5.LJIIIZ);
            jSONObject2.put("rn_created_main_diff", ViewInfoManager.getInstance().getMainThreadCreatedRenderNodeCount() - c2372361Hn5.LJIIJ);
            C2372251Hmu c2372251Hmu = c2372361Hn5.LJIILL;
            if (c2372251Hmu != null) {
                jSONObject2.put("sub_type", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c2372251Hmu.LIZIZ()));
            }
            if (C1261570ipE.LIZIZ() && (c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL)) != null) {
                Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
                if (objLIZIZ instanceof C1267690iz6) {
                    jSONObject2.put("last_fragment", ((C1267690iz6) objLIZIZ).LIZIZ);
                    jSONObject2.put("last_fragment_duration", System.currentTimeMillis() - c1261580ipFLIZ.LIZIZ);
                }
            }
            jSONObject2.put("duration", c2372361Hn5.LJIILIIL - c2372361Hn5.LJIIJJI);
            jSONObject2.put("app_time", c2372361Hn5.LJIILIIL - C997103oM.LIZ.LJIIIIZZ);
            jSONObject2.put("activity", c2372361Hn5.LJIIL);
            InterfaceC2372351Hn4 interfaceC2372351Hn42 = c2372361Hn5.LJIILLIIL;
            if (interfaceC2372351Hn42 != null && (jSONObject = ((C2332081GAh) interfaceC2372351Hn42).LIZLLL) != null && jSONObject.length() > 0 && z) {
                jSONObject2.put("draw_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            InterfaceC2272721Dql interfaceC2272721Dql = c2372361Hn5.LJIJJ;
            if (interfaceC2272721Dql != null) {
                ((C2272541DqT) interfaceC2272721Dql).LIZ(jSONObject2);
            }
            RigServiceImpl.LIZLLL().reportEvent("prf_view_number", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.ViewNumberReporter", "lambda$stop$1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$7(ARunnableS388S0100000_52 aRunnableS388S0100000_52) {
        boolean z;
        AssetsModel assetsModel;
        AssetsModel assetsModel2;
        boolean z2;
        C1423700n2j value;
        String str;
        AssetsModel assetsModel3;
        C2381611I4u c2381611I4u = ((C2381631I4w) aRunnableS388S0100000_52.l0).LIZ;
        if (c2381611I4u.r != null) {
            C2381611I4u.LJIILJJIL(c2381611I4u.f5017t);
            c2381611I4u.LJIILLIIL(c2381611I4u.r);
            HashMap map = new HashMap();
            map.put("gift_id", String.valueOf(c2381611I4u.r.l));
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).onModuleStart("gift_sticker", map);
            ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("show_sticker_gift");
            C2378191HwU c2378191HwU = c2381611I4u.N;
            String strValueOf = String.valueOf(c2381611I4u.r.l);
            c2378191HwU.getClass();
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c2378191HwU.a = strValueOf;
            IAssetsManager assetsManager = ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager();
            C2381651I4y c2381651I4y = c2381611I4u.r;
            long duration = c2381651I4y.R;
            if (assetsManager != null && (assetsModel3 = (AssetsModel) assetsManager.Wa(c2381651I4y.b)) != null) {
                if (assetsModel3.getLokiExtraModel() != null && assetsModel3.getLokiExtraModel().getDuration() != 0) {
                    duration = assetsModel3.getLokiExtraModel().getDuration();
                }
                if (assetsModel3.getMinPlayTime() != 0) {
                    c2381611I4u.M = Math.min(duration, assetsModel3.getMinPlayTime());
                }
                if (!TextUtils.isEmpty(assetsModel3.lynxSchema)) {
                    RxBus.LIZJ().LIZ(new GestureGiftGuideEvent(true, assetsModel3.lynxSchema, C2381611I4u.LJIIIIZZ(c2381611I4u.r)));
                }
            }
            c2381611I4u.LJIIJJI();
            boolean z3 = false;
            if (RoomContext.vo1() != null && (value = RoomContext.vo1().Zn1().getValue()) != null && (str = value.LIZ) != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                z = true;
            } else {
                z = false;
            }
            if (assetsManager != null && c2381611I4u.P != null && !c2381611I4u.f5014O && z && (assetsModel2 = (AssetsModel) assetsManager.Wa(c2381611I4u.r.b)) != null && assetsModel2.getLokiExtraModel() != null) {
                C0AKR lokiExtraModel = assetsModel2.getLokiExtraModel();
                if (lokiExtraModel.getAudioGraph() != null) {
                    List<String> sources = lokiExtraModel.getAudioGraph().getSources();
                    if (sources != null && sources.contains("mic")) {
                        z2 = true;
                    } else {
                        z2 = false;
                        if (sources != null) {
                        }
                        c2381611I4u.P.setupAudioGraphStickerContext(z2, z3, lokiExtraModel.getAudioGraph().getUseOutput());
                        c2381611I4u.f5014O = true;
                    }
                    if (sources.contains("music")) {
                        z3 = true;
                    }
                    c2381611I4u.P.setupAudioGraphStickerContext(z2, z3, lokiExtraModel.getAudioGraph().getUseOutput());
                    c2381611I4u.f5014O = true;
                }
            }
            c2381611I4u.K = System.currentTimeMillis();
            Sticker stickerLJJII = C2381611I4u.LJJII(c2381611I4u.r);
            c2381611I4u.b.monitorEffectPlayEvent(c2381611I4u.r, "effect_engine_start", 0, (String) null, C2381611I4u.LJIJ(ImmutableMap.of("duration", Long.valueOf(duration), "isHighCostAsset", Boolean.valueOf(stickerLJJII.isHighCost()))));
            if (assetsManager != null && (assetsModel = (AssetsModel) assetsManager.Wa(c2381611I4u.r.b)) != null) {
                C2381611I4u.LJIL(c2381611I4u.r, assetsModel);
            }
            c2381611I4u.r.U = TimeUtil.LIZJ();
            c2381611I4u.p.sendMessageDelayed(c2381611I4u.o.obtainMessage(140002), duration);
            c2381611I4u.a.P4(stickerLJJII, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            if (c2381611I4u.M > 0) {
                QmiHandler.removeMessages2(c2381611I4u.p, 140003);
                WeakHandler weakHandler = c2381611I4u.p;
                weakHandler.sendMessageDelayed(weakHandler.obtainMessage(140003), c2381611I4u.M);
            }
        }
    }

    public ARunnableS388S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
