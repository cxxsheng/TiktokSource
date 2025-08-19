package X;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioInValidSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioKitSafeReleaseOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMByteAudioDurationOpt;
import com.ss.android.ugc.aweme.im.audiorecord.api.IAudioRecordProxyService;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioKevaHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.ByteAudioKitManager$volumeDistribution$2;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitRebuildSetting;
import com.ss.android.ugc.aweme.im.service.experiment.ABAudioKitVolumeInValidSetting;
import com.ss.android.ugc.aweme.im.service.experiment.AudioRecordCommonSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.ALambdaS987S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1IId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385081IId implements InterfaceC1726660uvN {
    public static int LJJIJIL;
    public static int LJJIJL;
    public static boolean LJJIJLIJ;
    public static boolean LJJIL;
    public final C1IIV LIZ;
    public int LIZIZ;
    public final Lazy LIZJ;
    public InterfaceC2385051IIa LIZLLL;
    public PthreadHandlerThreadV2 LJ;
    public ImHandler LJFF;
    public PthreadHandlerThreadV2 LJI;
    public ImHandler LJII;
    public PthreadHandlerThreadV2 LJIIIIZZ;
    public ImHandler LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile boolean LJIIJJI;
    public final C2348811GqC LJIIL;
    public volatile long LJIILIIL;
    public volatile long LJIILJJIL;
    public File LJIILL;
    public final Lazy LJIILLIIL;
    public long LJIIZILJ;
    public final AtomicInteger LJIJ;
    public final AtomicInteger LJIJI;
    public volatile boolean LJIJJ;
    public volatile boolean LJIJJLI;
    public volatile boolean LJIL;
    public volatile boolean LJJ;
    public volatile boolean LJJI;
    public final long LJJIFFI;
    public int LJJII;
    public final Lazy LJJIII;
    public final Function1<byte[], Unit> LJJIIJ;
    public final Function2<Integer, String, Unit> LJJIIJZLJL;
    public final C2385141IIj LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public final Lazy LJJIJIIJIL;

    @Override // X.InterfaceC1726660uvN
    public final long LIZ() {
        if (this.LJIIJ) {
            return SystemClock.uptimeMillis() - this.LJIILIIL;
        }
        return 0L;
    }

    @Override // X.InterfaceC1726660uvN
    public final void LIZIZ() {
        ImHandler imHandler = this.LJFF;
        if (imHandler != null) {
            imHandler.post(new Runnable() { // from class: X.1IIY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File file = this.a.LJIILL;
                    if (file != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                    this.a.LJIIJ();
                }
            });
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void resume() {
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "resume, needUpdateConfig = true", null);
        this.LJJI = true;
    }

    @Override // X.InterfaceC1726660uvN
    public final boolean LIZJ() {
        C1866710yZG.onEventV3("asr_audio_send");
        ImHandler imHandler = this.LJFF;
        if (imHandler != null) {
            imHandler.post(new Runnable() { // from class: X.1IIX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1IIV c1iiv = this.a.LIZ;
                    AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_COMPLETE;
                    C1IIU c1iiu = new C1IIU();
                    c1iiu.LIZ.getClass();
                    C2385081IId c2385081IId = this.a;
                    c1iiu.LIZ.LIZ = c2385081IId.LJIILL;
                    Long lValueOf = Long.valueOf(c2385081IId.LJIIZILJ);
                    C1751630vZe c1751630vZe = c1iiu.LIZ;
                    c1751630vZe.LIZIZ = lValueOf;
                    c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
                    this.a.LJIIJ();
                }
            });
            return true;
        }
        return true;
    }

    public final void LJIIJ() {
        LIZLLL();
        ((Keva) AudioKevaHelper.LIZ.getValue()).clear();
        this.LJIJ.set(0);
        this.LJIJI.set(0);
    }

    public final void LJIILIIL() {
        if (((Boolean) this.LJJIIZI.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "enableEarlyRelease, return", null);
        } else {
            LJIILL();
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void pause() {
        if (((Boolean) this.LJJIIZI.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "enableEarlyRelease, pause, releaseAudioKit", null);
            LJIILL();
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void LIZLLL() {
        if (!this.LJIJJ) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "not started asr", null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "stopASR", null);
        this.LIZJ.getValue().getClass();
        SpeechEngine speechEngine = C2279341E3l.LIZ;
        IMLog.i("stopEngine");
        SpeechEngine speechEngine2 = C2279341E3l.LIZ;
        if (speechEngine2 != null) {
            speechEngine2.sendDirective(1001, "");
        }
        this.LJIIJJI = false;
        this.LJIJI.set(0);
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJ() {
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "startASR", null);
        this.LJIIJJI = true;
        this.LJIJJ = true;
        ((AudioASRHelper) this.LIZJ.getValue()).LIZJ();
        ImHandler imHandler = this.LJII;
        if (imHandler != null) {
            imHandler.post(new Runnable() { // from class: X.1IIh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iFeedAudio;
                    while (true) {
                        if (!this.a.LJIIJJI) {
                            break;
                        }
                        int i = this.a.LJIJI.get();
                        int i2 = this.a.LJIJ.get();
                        if (i >= 0 && i < i2) {
                            try {
                                Keva keva = (Keva) AudioKevaHelper.LIZ.getValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("audio_asr_buffer_data_key_");
                                sb.append(i);
                                byte[] bytesJustDisk = keva.getBytesJustDisk(StringBuilderCache.release(sb), null);
                                if (bytesJustDisk != null) {
                                    AudioASRHelper audioASRHelper = (AudioASRHelper) this.a.LIZJ.getValue();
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
                                    IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Feed audio failed.");
                                    sb2.append(iFeedAudio);
                                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                                } else {
                                    IMLog2.LIZJ(IMModuleTag.AUDIO_RECORD, "currentBuffer is null");
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.ByteAudioKitManager$feedAudioBuffer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 12);
                                String stackTraceString = StackTraceUtils.getStackTraceString(e);
                                IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("feedAudioBuffer fail = ");
                                sb3.append(stackTraceString);
                                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb3));
                                C2348811GqC.LJFF(this.a.LJIIL, 9, stackTraceString, 4);
                            }
                            this.a.LJIJI.incrementAndGet();
                        } else if (this.a.LJIJJLI) {
                            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "stop record, feed all audio, stop feed buffer", null);
                            break;
                        }
                    }
                    IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "not ASRIng, finishTalking", null);
                    try {
                        ((AudioASRHelper) this.a.LIZJ.getValue()).getClass();
                        SpeechEngine speechEngine3 = C2279341E3l.LIZ;
                        IMLog.i("finishTalking");
                        SpeechEngine speechEngine4 = C2279341E3l.LIZ;
                        if (speechEngine4 != null) {
                            speechEngine4.sendDirective(1100, "");
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.au.h.ByteAudioKitManager$feedAudioBuffer$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        IMModuleTag iMModuleTag3 = IMModuleTag.AUDIO_RECORD;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("feedAudioBuffer fail = ");
                        sb4.append(StackTraceUtils.getStackTraceString(e2));
                        IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb4));
                    }
                }
            });
        }
    }

    public final File LJIIJJI() {
        Context contextLIZJ = C1740710vI2.LIZJ();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = FileHelper.LJIIL(contextLIZJ)) == null) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = FileHelper.getCacheDir(contextLIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/im/audio");
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(C0FQE.LIZ());
        sb.append(".m4a");
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
    }

    public final InterfaceC2385051IIa LJIIL() {
        InterfaceC2385051IIa interfaceC2385051IIa = this.LIZLLL;
        if (interfaceC2385051IIa != null && !interfaceC2385051IIa.isDestroyed()) {
            return this.LIZLLL;
        }
        if (((Boolean) this.LJJIJ.getValue()).booleanValue()) {
            InterfaceC2385051IIa interfaceC2385051IIa2 = C524390Kag.LIZ;
            this.LIZLLL = interfaceC2385051IIa2;
            return interfaceC2385051IIa2;
        }
        IAudioRecordProxyService.LIZ.getClass();
        InterfaceC2385051IIa interfaceC2385051IIaLIZ = C524380Kaf.LIZ().LIZ();
        this.LIZLLL = interfaceC2385051IIaLIZ;
        return interfaceC2385051IIaLIZ;
    }

    @Override // X.InterfaceC1726660uvN
    public final float LJIIIZ() {
        int iLJFF;
        InterfaceC2385051IIa interfaceC2385051IIaLJIIL = LJIIL();
        int size = 0;
        if (interfaceC2385051IIaLJIIL != null) {
            iLJFF = interfaceC2385051IIaLJIIL.LJFF();
        } else {
            iLJFF = 0;
        }
        int i = (int) ((iLJFF / 255.0f) * 32767);
        int i2 = i / 1000;
        if (i2 >= 0) {
            if (i2 >= ((List) this.LJJIII.getValue()).size()) {
                size = ((List) this.LJJIII.getValue()).size() - 1;
            } else {
                size = i2;
            }
        }
        int iIntValue = ((Number) ((List) this.LJJIII.getValue()).get(size)).intValue() + 1;
        ((List) this.LJJIII.getValue()).set(size, Integer.valueOf(iIntValue));
        if (iIntValue > this.LJJII) {
            this.LJJII = iIntValue;
        }
        int i3 = (size + 1) * 1000;
        if (i > i3) {
            i = i3;
        }
        return (i / r1) / 1000.0f;
    }

    public final void LJIILJJIL() {
        if (!((Boolean) this.LJJIJ.getValue()).booleanValue()) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "audiokit not singleInstance, return", null);
            return;
        }
        if (LJJIJLIJ) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(LJJIJIL, "count");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getXrtcAwemeService().LIZ() && !platformAbility.getXrtcAwemeService().LJIIJJI()) {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "rebuildAudioKit", null);
                InterfaceC2385051IIa interfaceC2385051IIa = C524390Kag.LIZ;
                if (interfaceC2385051IIa != null) {
                    interfaceC2385051IIa.release(true);
                }
                IAudioRecordProxyService.LIZ.getClass();
                InterfaceC2385051IIa interfaceC2385051IIaLIZ = C524380Kaf.LIZ().LIZ();
                C524390Kag.LIZ = interfaceC2385051IIaLIZ;
                this.LIZLLL = interfaceC2385051IIaLIZ;
                LJJIJLIJ = false;
                c1849320y7D.LJIL(1, "success");
            } else {
                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "PlatformAbility.xrtcAwemeService.isInCallFloatWindow()||PlatformAbility.xrtcAwemeService.isChatCalling(), do not rebuildAudioKit", null);
                c1849320y7D.LJIL(0, "success");
            }
            C1866710yZG.LJFF("im_byte_audio_kit_rebuild", c1849320y7D.builder());
        }
    }

    public final void LJIILL() {
        IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
        IMLog2.LJIIJ(iMModuleTag, "ByteAudioKitManager release", null);
        if (((Boolean) ABIMAudioKitSafeReleaseOptSetting.LIZ.getValue()).booleanValue()) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJ;
            if (pthreadHandlerThreadV2 != null) {
                pthreadHandlerThreadV2.quitSafely();
                this.LJ = null;
                this.LJFF = null;
                IMLog2.LJIIJ(iMModuleTag, "finish quite recordHandlerThread", null);
                try {
                    if (!this.LJIL) {
                        InterfaceC2385051IIa interfaceC2385051IIaLJIIL = LJIIL();
                        if (interfaceC2385051IIaLJIIL != null) {
                            interfaceC2385051IIaLJIIL.LIZIZ(true);
                        }
                        IMLog2.LJIIJ(iMModuleTag, "onDestroy finishFileWriter", null);
                    } else {
                        IMLog2.LJIIJ(iMModuleTag, "already finishFileWriter", null);
                    }
                    IMLog2.LJIIJ(iMModuleTag, "onDestroy release audioKit", null);
                    InterfaceC2385051IIa interfaceC2385051IIaLJIIL2 = LJIIL();
                    if (interfaceC2385051IIaLJIIL2 != null) {
                        interfaceC2385051IIaLJIIL2.release(false);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.ByteAudioKitManager", "releaseAudioKit", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release audioKit fail = ");
                    sb.append(StackTraceUtils.getStackTraceString(th));
                    String strRelease = StringBuilderCache.release(sb);
                    IMLog2.LIZJ(IMModuleTag.AUDIO_RECORD, strRelease);
                    C2348811GqC.LJFF(this.LJIIL, 14, strRelease, 4);
                }
            } else {
                IMLog2.LJIIJ(iMModuleTag, "not record, no need release", null);
            }
        } else {
            ImHandler imHandler = this.LJFF;
            if (imHandler != null) {
                imHandler.post(new Runnable() { // from class: X.1IIk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "onDestroy release audioKit", null);
                        InterfaceC2385051IIa interfaceC2385051IIaLJIIL3 = this.a.LJIIL();
                        if (interfaceC2385051IIaLJIIL3 != null) {
                            interfaceC2385051IIaLJIIL3.release(false);
                        }
                        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.a.LJ;
                        if (pthreadHandlerThreadV22 != null) {
                            pthreadHandlerThreadV22.quitSafely();
                        }
                        C2385081IId c2385081IId = this.a;
                        c2385081IId.LJ = null;
                        c2385081IId.LJFF = null;
                    }
                });
            }
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJI;
        if (pthreadHandlerThreadV22 != null) {
            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
            pthreadHandlerThreadV22.quitSafely();
            this.LJI = null;
            this.LJII = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.LJIIIIZZ;
        if (pthreadHandlerThreadV23 != null) {
            Intrinsics.checkNotNull(pthreadHandlerThreadV23);
            pthreadHandlerThreadV23.quitSafely();
            this.LJIIIIZZ = null;
            this.LJIIIZ = null;
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJFF(String language) {
        Intrinsics.checkNotNullParameter(language, "language");
        if (!this.LJIJJ) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "not started asr", null);
            return;
        }
        this.LJIJI.set(0);
        this.LIZJ.getValue().getClass();
        C2279341E3l.LIZ(language);
        LJ();
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJII(List<Float> list) {
        boolean z;
        if (LJJIJIL < ((Number) ABAudioKitRebuildSetting.LIZIZ.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        if ((LJJIJL >= ((Number) ABAudioKitVolumeInValidSetting.LIZIZ.getValue()).intValue() && !z) || list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Float f = (Float) it.next();
            if (f != null && !Intrinsics.areEqual(f, 0.0f)) {
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "no voice , needUpdateConfig = true", null);
        LJJIL = true;
        if (z) {
            LJJIJIL++;
            LJJIJLIJ = true;
        } else {
            LJJIJL++;
            this.LJJI = true;
        }
    }

    public C2385081IId(C1751590vZa listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = 1000;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS883S0100000_52(this, 146));
        this.LJIIL = new C2348811GqC();
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(161));
        this.LJIJ = new AtomicInteger(0);
        this.LJIJI = new AtomicInteger(0);
        this.LJJI = true;
        this.LJJIFFI = AudioRecordCommonSetting.LIZ().getReportLogDelay();
        this.LJJIII = LazyKt__LazyJVMKt.lazy((ByteAudioKitManager$volumeDistribution$2) new Function0<List<Integer>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.ByteAudioKitManager$volumeDistribution$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Integer> invoke() {
                ArrayList arrayList = new ArrayList();
                int i = 0;
                do {
                    arrayList.add(0);
                    i++;
                } while (i < 41);
                return arrayList;
            }
        });
        this.LJJIIJ = new ALambdaS936S0100000_52(this, 141);
        this.LJJIIJZLJL = new ALambdaS987S0100000_51(this, 40);
        this.LJJIIZ = new C2385141IIj(0);
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(308));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(224));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(666));
        this.LJJIJIIJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(557));
    }

    @Override // X.InterfaceC1726660uvN
    public final void start(final String bpeaCert) {
        Intrinsics.checkNotNullParameter(bpeaCert, "bpeaCert");
        final Ref.LongRef longRef = new Ref.LongRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        longRef.element = jCurrentTimeMillis;
        this.LJJIIZ.LIZ = Long.valueOf(jCurrentTimeMillis);
        if (this.LJ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("recordHandlerThread");
            this.LJ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.LJFF == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJ;
            Intrinsics.checkNotNull(pthreadHandlerThreadV22);
            Looper looper = pthreadHandlerThreadV22.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            this.LJFF = new ImHandler(looper);
        }
        if (this.LJI == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = new PthreadHandlerThreadV2("asrHandlerThread");
            this.LJI = pthreadHandlerThreadV23;
            ThreadMethodProxy.start(pthreadHandlerThreadV23);
        }
        if (this.LJII == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV24 = this.LJI;
            Intrinsics.checkNotNull(pthreadHandlerThreadV24);
            Looper looper2 = pthreadHandlerThreadV24.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper2, "getLooper(...)");
            this.LJII = new ImHandler(looper2);
        }
        if (AudioRecordCommonSetting.LIZ().LIZ()) {
            if (this.LJIIIIZZ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV25 = new PthreadHandlerThreadV2("logHandlerThread");
                this.LJIIIIZZ = pthreadHandlerThreadV25;
                ThreadMethodProxy.start(pthreadHandlerThreadV25);
            }
            if (this.LJIIIZ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV26 = this.LJIIIIZZ;
                Intrinsics.checkNotNull(pthreadHandlerThreadV26);
                Looper looper3 = pthreadHandlerThreadV26.getLooper();
                Intrinsics.checkNotNullExpressionValue(looper3, "getLooper(...)");
                this.LJIIIZ = new ImHandler(looper3);
            }
        }
        this.LJJIIZ.LIZJ = Long.valueOf(System.currentTimeMillis() - longRef.element);
        if (this.LJIIJ) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "start already started", null);
            return;
        }
        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "try start record", null);
        this.LJIIJ = true;
        if (!((Boolean) this.LJJIJIIJI.getValue()).booleanValue()) {
            this.LJIILIIL = SystemClock.uptimeMillis();
            this.LJIILJJIL = System.currentTimeMillis();
        }
        longRef.element = System.currentTimeMillis();
        this.LJIL = false;
        ImHandler imHandler = this.LJFF;
        if (imHandler != null) {
            imHandler.post(new Runnable() { // from class: X.1IIc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    File file;
                    File parentFile;
                    long jLongValue;
                    String absolutePath;
                    String absolutePath2;
                    File parentFile2;
                    this.a.LJJIIZ.LIZLLL = Long.valueOf(System.currentTimeMillis() - longRef.element);
                    try {
                        longRef.element = System.currentTimeMillis();
                        if (((Boolean) this.a.LJJIJIIJI.getValue()).booleanValue()) {
                            this.a.LJIILIIL = SystemClock.uptimeMillis();
                            this.a.LJIILJJIL = System.currentTimeMillis();
                        }
                        C2385081IId c2385081IId = this.a;
                        c2385081IId.LJIILL = c2385081IId.LJIIJJI();
                        File file2 = this.a.LJIILL;
                        if ((file2 == null || (parentFile2 = file2.getParentFile()) == null || !parentFile2.exists()) && (file = this.a.LJIILL) != null && (parentFile = file.getParentFile()) != null) {
                            parentFile.mkdirs();
                        }
                        File file3 = this.a.LJIILL;
                        if (file3 != null) {
                            file3.createNewFile();
                        }
                        this.a.LJJIIZ.LJ = Long.valueOf(System.currentTimeMillis() - longRef.element);
                        longRef.element = System.currentTimeMillis();
                        C2385081IId c2385081IId2 = this.a;
                        c2385081IId2.getClass();
                        ((Keva) AudioKevaHelper.LIZ.getValue()).clear();
                        c2385081IId2.LJIJ.set(0);
                        c2385081IId2.LJIJI.set(0);
                        c2385081IId2.LJIIJJI = false;
                        c2385081IId2.LJIJJLI = false;
                        this.a.LJJIIZ.LJFF = Long.valueOf(System.currentTimeMillis() - longRef.element);
                        longRef.element = System.currentTimeMillis();
                        this.a.LJIILJJIL();
                        InterfaceC2385051IIa interfaceC2385051IIaLJIIL = this.a.LJIIL();
                        final String str = "";
                        if (interfaceC2385051IIaLJIIL != null) {
                            C2385081IId c2385081IId3 = this.a;
                            Function1<byte[], Unit> function1 = c2385081IId3.LJJIIJ;
                            File file4 = c2385081IId3.LJIILL;
                            if (file4 == null || (absolutePath2 = file4.getAbsolutePath()) == null) {
                                absolutePath2 = "";
                            }
                            C2385081IId c2385081IId4 = this.a;
                            interfaceC2385051IIaLJIIL.LJ(function1, absolutePath2, c2385081IId4.LJJIIJZLJL, c2385081IId4.LJJI, C2385081IId.LJJIL);
                        }
                        this.a.LJJI = false;
                        this.a.LJJIIZ.LJI = Long.valueOf(System.currentTimeMillis() - longRef.element);
                        this.a.LIZ.LIZ(true);
                        C2385141IIj c2385141IIj = this.a.LJJIIZ;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        Long l = this.a.LJJIIZ.LIZ;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        c2385141IIj.LJII = Long.valueOf(jCurrentTimeMillis2 - jLongValue);
                        C1IIV c1iiv = this.a.LIZ;
                        AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_START;
                        C1IIU c1iiu = new C1IIU();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("start bpeaCert = ");
                        sb.append(bpeaCert);
                        StringBuilderCache.release(sb);
                        c1iiu.LIZ.getClass();
                        c1iiu.LIZ(this.a.LJIILIIL);
                        c1iiv.LIZIZ(audioRecordStatus, c1iiu.LIZ);
                        final C2385081IId c2385081IId5 = this.a;
                        File file5 = c2385081IId5.LJIILL;
                        if (file5 != null && (absolutePath = file5.getAbsolutePath()) != null) {
                            str = absolutePath;
                        }
                        c2385081IId5.LJJ = true;
                        ImHandler imHandler2 = c2385081IId5.LJIIIZ;
                        if (imHandler2 != null) {
                            imHandler2.postDelayed(new Runnable() { // from class: X.1IIb
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (!c2385081IId5.LJJ) {
                                        return;
                                    }
                                    InterfaceC2385051IIa interfaceC2385051IIaLJIIL2 = c2385081IId5.LJIIL();
                                    if (interfaceC2385051IIaLJIIL2 != null) {
                                        interfaceC2385051IIaLJIIL2.LIZ(str);
                                    }
                                    C2385081IId c2385081IId6 = c2385081IId5;
                                    ImHandler imHandler3 = c2385081IId6.LJIIIZ;
                                    if (imHandler3 != null) {
                                        imHandler3.postDelayed(this, c2385081IId6.LJJIFFI);
                                    }
                                }
                            }, c2385081IId5.LJJIFFI);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.ByteAudioKitManager$start$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1IIV c1iiv2 = this.a.LIZ;
                        AudioRecordStatus audioRecordStatus2 = AudioRecordStatus.RECORD_INIT_ERROR;
                        C1IIU c1iiu2 = new C1IIU();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start bpeaCert = ");
                        sb2.append(bpeaCert);
                        StringBuilderCache.release(sb2);
                        c1iiu2.LIZ.getClass();
                        c1iiu2.LIZ(this.a.LJIILIIL);
                        c1iiv2.LIZIZ(audioRecordStatus2, c1iiu2.LIZ);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("start exception = ");
                        sb3.append(StackTraceUtils.getStackTraceString(th));
                        String strRelease = StringBuilderCache.release(sb3);
                        IMLog2.LIZJ(IMModuleTag.AUDIO_RECORD, strRelease);
                        C2348811GqC.LJFF(this.a.LJIIL, 12, strRelease, 4);
                    }
                }
            });
        }
        C2348811GqC.LJFF(this.LJIIL, 5, null, 4);
    }

    public static void LJIILLIIL(C2385161IIl c2385161IIl, long j) {
        if (c2385161IIl != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(c2385161IIl.LIZ, "status");
            c1849320y7D.LJIJJLI(c2385161IIl.LIZIZ - j, "start_time");
            c1849320y7D.LJIJJLI(c2385161IIl.LIZJ - j, "first_frame_time");
            c1849320y7D.LJIJJLI(c2385161IIl.LIZLLL - j, "first_nonMute_frame_time");
            c1849320y7D.LJIJJLI(c2385161IIl.LJ - j, "stop_times");
            c1849320y7D.LJIJJLI(c2385161IIl.LJFF, "file_duration");
            c1849320y7D.LJIL((int) c2385161IIl.LJI, "audio_level_average");
            c1849320y7D.LJI(Boolean.valueOf(c2385161IIl.LJII), "is_mute");
            C1866710yZG.LJFF("im_audio_record_info", c1849320y7D.builder());
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJIIIIZZ(final boolean z, final boolean z2) {
        this.LJIIJJI = z2;
        if (!this.LJIIJ) {
            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "stop already stopped", null);
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.AUDIO_RECORD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop, isCancel: ");
        sb.append(z);
        sb.append(", isASRIng: ");
        sb.append(z2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        this.LJIIJ = false;
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.LJJIIZ.LIZIZ = Long.valueOf(longRef.element);
        ImHandler imHandler = this.LJFF;
        if (imHandler != null) {
            imHandler.post(new Runnable() { // from class: X.1IIZ
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    T tLIZIZ;
                    long jLongValue;
                    InterfaceC2385051IIa interfaceC2385051IIaLJIIL;
                    T tLIZIZ2;
                    this.a.LJJIIZ.LJIIIZ = Long.valueOf(System.currentTimeMillis() - longRef.element);
                    try {
                        this.a.LIZ.LIZ(false);
                        longRef.element = System.currentTimeMillis();
                        if (((Boolean) this.a.LJJIJIIJIL.getValue()).booleanValue()) {
                            Lazy lazy = ABIMByteAudioDurationOpt.LIZ;
                            if (((Number) lazy.getValue()).intValue() == 1) {
                                this.a.LJIIZILJ = SystemClock.uptimeMillis() - this.a.LJIILIIL;
                            }
                            Ref.ObjectRef<C2385161IIl> objectRef2 = objectRef;
                            InterfaceC2385051IIa interfaceC2385051IIaLJIIL2 = this.a.LJIIL();
                            if (interfaceC2385051IIaLJIIL2 != null) {
                                tLIZIZ2 = interfaceC2385051IIaLJIIL2.LIZIZ(false);
                            } else {
                                tLIZIZ2 = 0;
                            }
                            objectRef2.element = tLIZIZ2;
                            if (((Number) lazy.getValue()).intValue() == 2) {
                                this.a.LJIIZILJ = SystemClock.uptimeMillis() - this.a.LJIILIIL;
                            }
                            InterfaceC2385051IIa interfaceC2385051IIaLJIIL3 = this.a.LJIIL();
                            if (interfaceC2385051IIaLJIIL3 != null) {
                                interfaceC2385051IIaLJIIL3.LIZJ(true);
                            }
                        } else {
                            Ref.ObjectRef<C2385161IIl> objectRef3 = objectRef;
                            InterfaceC2385051IIa interfaceC2385051IIaLJIIL4 = this.a.LJIIL();
                            if (interfaceC2385051IIaLJIIL4 != null) {
                                tLIZIZ = interfaceC2385051IIaLJIIL4.LIZIZ(true);
                            } else {
                                tLIZIZ = 0;
                            }
                            objectRef3.element = tLIZIZ;
                        }
                        C2385081IId.LJIILLIIL(objectRef.element, this.a.LJIILJJIL);
                        this.a.LJIL = true;
                        this.a.LJJIIZ.LJIIIIZZ = Long.valueOf(System.currentTimeMillis() - longRef.element);
                        this.a.LJIJJLI = true;
                        if (!((Boolean) this.a.LJJIJIIJIL.getValue()).booleanValue()) {
                            this.a.LJIIZILJ = SystemClock.uptimeMillis() - this.a.LJIILIIL;
                        }
                        if (((Boolean) ABIMAudioInValidSetting.LIZ.getValue()).booleanValue() && (interfaceC2385051IIaLJIIL = this.a.LJIIL()) != null && !interfaceC2385051IIaLJIIL.LIZLLL()) {
                            IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "inValid record", null);
                            this.a.LJIIJ();
                            File file = this.a.LJIILL;
                            if (file != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                            }
                            C1IIV c1iiv = this.a.LIZ;
                            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
                            C1IIU c1iiu = new C1IIU();
                            c1iiu.LIZ.LIZLLL = -1;
                            Long lValueOf = Long.valueOf(this.a.LJIIZILJ);
                            C1751630vZe c1751630vZe = c1iiu.LIZ;
                            c1751630vZe.LIZIZ = lValueOf;
                            c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
                        } else {
                            if (this.a.LJIIZILJ < r0.LIZIZ) {
                                IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "< mMinDuration", null);
                                this.a.LJIIJ();
                                File file2 = this.a.LJIILL;
                                if (file2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                }
                                C1IIV c1iiv2 = this.a.LIZ;
                                AudioRecordStatus audioRecordStatus2 = AudioRecordStatus.RRCORD_ERROR;
                                C1IIU c1iiu2 = new C1IIU();
                                c1iiu2.LIZ.LIZLLL = -1;
                                Long lValueOf2 = Long.valueOf(this.a.LJIIZILJ);
                                C1751630vZe c1751630vZe2 = c1iiu2.LIZ;
                                c1751630vZe2.LIZIZ = lValueOf2;
                                c1iiv2.LIZIZ(audioRecordStatus2, c1751630vZe2);
                            } else {
                                IMModuleTag iMModuleTag2 = IMModuleTag.AUDIO_RECORD;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("isCancel: ");
                                sb2.append(z);
                                sb2.append("， isASRIng：");
                                sb2.append(z2);
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                if (z) {
                                    this.a.LJIIJ();
                                    File file3 = this.a.LJIILL;
                                    if (file3 != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                    }
                                    C1IIV c1iiv3 = this.a.LIZ;
                                    AudioRecordStatus audioRecordStatus3 = AudioRecordStatus.RECORD_CANCEL;
                                    C1IIU c1iiu3 = new C1IIU();
                                    c1iiu3.LIZ.getClass();
                                    Long lValueOf3 = Long.valueOf(this.a.LJIIZILJ);
                                    C1751630vZe c1751630vZe3 = c1iiu3.LIZ;
                                    c1751630vZe3.LIZIZ = lValueOf3;
                                    c1iiv3.LIZIZ(audioRecordStatus3, c1751630vZe3);
                                } else if (!z2) {
                                    longRef.element = System.currentTimeMillis();
                                    this.a.LJIIJ();
                                    this.a.LJJIIZ.LJIIJ = Long.valueOf(System.currentTimeMillis() - longRef.element);
                                    C2385141IIj c2385141IIj = this.a.LJJIIZ;
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Long l = this.a.LJJIIZ.LIZIZ;
                                    if (l != null) {
                                        jLongValue = l.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    c2385141IIj.LJIIJJI = Long.valueOf(jCurrentTimeMillis - jLongValue);
                                    C1IIV c1iiv4 = this.a.LIZ;
                                    AudioRecordStatus audioRecordStatus4 = AudioRecordStatus.RECORD_COMPLETE;
                                    C1IIU c1iiu4 = new C1IIU();
                                    c1iiu4.LIZ.getClass();
                                    C2385081IId c2385081IId = this.a;
                                    c1iiu4.LIZ.LIZ = c2385081IId.LJIILL;
                                    Long lValueOf4 = Long.valueOf(c2385081IId.LJIIZILJ);
                                    C1751630vZe c1751630vZe4 = c1iiu4.LIZ;
                                    c1751630vZe4.LIZIZ = lValueOf4;
                                    c1iiv4.LIZIZ(audioRecordStatus4, c1751630vZe4);
                                    if (AudioRecordCommonSetting.LIZ().LIZIZ()) {
                                        C2385131IIi.LIZ(this.a.LJJIIZ);
                                    }
                                } else {
                                    C1IIV c1iiv5 = this.a.LIZ;
                                    AudioRecordStatus audioRecordStatus5 = AudioRecordStatus.RECORD_ASR;
                                    C1IIU c1iiu5 = new C1IIU();
                                    c1iiu5.LIZ.getClass();
                                    C2385081IId c2385081IId2 = this.a;
                                    c1iiu5.LIZ.LIZ = c2385081IId2.LJIILL;
                                    Long lValueOf5 = Long.valueOf(c2385081IId2.LJIIZILJ);
                                    C1751630vZe c1751630vZe5 = c1iiu5.LIZ;
                                    c1751630vZe5.LIZIZ = lValueOf5;
                                    c1iiv5.LIZIZ(audioRecordStatus5, c1751630vZe5);
                                }
                            }
                        }
                        C2348811GqC.LJFF(this.a.LJIIL, 2, null, 6);
                        IMLog2.LJIIJ(IMModuleTag.AUDIO_RECORD, "audioKit stopRecord", null);
                        InterfaceC2385051IIa interfaceC2385051IIaLJIIL5 = this.a.LJIIL();
                        if (interfaceC2385051IIaLJIIL5 != null) {
                            interfaceC2385051IIaLJIIL5.LIZJ(false);
                        }
                        C2385081IId c2385081IId3 = this.a;
                        c2385081IId3.LJJ = false;
                        ImHandler imHandler2 = c2385081IId3.LJIIIZ;
                        if (imHandler2 != null) {
                            imHandler2.removeCallbacksAndMessages(null);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.fea.au.h.ByteAudioKitManager$stop$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("stop audioKit fail = ");
                        sb3.append(StackTraceUtils.getStackTraceString(th));
                        String strRelease = StringBuilderCache.release(sb3);
                        IMLog2.LIZJ(IMModuleTag.AUDIO_RECORD, strRelease);
                        C2348811GqC.LJFF(this.a.LJIIL, 18, strRelease, 4);
                    }
                }
            });
        }
        C2348811GqC.LJFF(this.LJIIL, 6, null, 6);
    }
}
