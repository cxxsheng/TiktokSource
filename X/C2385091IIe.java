package X;

import O.O;
import Y.ARunnableS387S0100000_51;
import Y.ARunnableS388S0100000_52;
import android.content.Context;
import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.AppUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.audiorecord.AudioRecordEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.speech.speechengine.SpeechEngine;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMASRStartTimeOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMASRThreadOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMAudioOptSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMReleaseAudioRecordOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioASRHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.helper.AudioKevaHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.input.audio.AudioRecordStatus;
import com.ss.android.ugc.aweme.im.service.experiment.AudioRecordCommonSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2385091IIe implements InterfaceC1726660uvN {
    public File LIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public volatile boolean LJFF;
    public long LJI;
    public final C1IIV LJII;
    public int LJIIIZ;
    public long LJIIJ;
    public File LJIIJJI;
    public long LJIIL;
    public PthreadHandlerThreadV2 LJIILIIL;
    public ImHandler LJIILJJIL;
    public PthreadHandlerThreadV2 LJIILL;
    public ImHandler LJIILLIIL;
    public PthreadHandlerThreadV2 LJIIZILJ;
    public ImHandler LJIJ;
    public AudioASRHelper LJIJJ;
    public boolean LJIJJLI;
    public AudioRecord LJIL;
    public MediaCodec LJJ;
    public MediaMuxer LJJI;
    public int LJJIFFI;
    public MediaCodec.BufferInfo LJJIIZ;
    public long LJJIJ;
    public long LJJIJIIJI;
    public byte[] LJJIZ;
    public volatile boolean LJJJ;
    public int LIZIZ = 1000;
    public final C2348811GqC LJIJI = new C2348811GqC();
    public int LJJII = 0;
    public final AtomicInteger LJJIII = new AtomicInteger(0);
    public volatile boolean LJJIIJ = false;
    public volatile boolean LJJIIJZLJL = false;
    public int LJJIIZI = 0;
    public volatile boolean LJJIJIIJIL = false;
    public final AtomicInteger LJJIJIL = new AtomicInteger(0);
    public final boolean LJJIJL = ((Boolean) ABIMASRThreadOptSetting.LIZ.getValue()).booleanValue();
    public final boolean LJJIJLIJ = ((Boolean) ABIMReleaseAudioRecordOptSetting.LIZ.getValue()).booleanValue();
    public final AtomicInteger LJJIL = new AtomicInteger(0);
    public final boolean LJJJI = ((Boolean) ABIMASRStartTimeOptSetting.LIZ.getValue()).booleanValue();
    public final C2385141IIj LJJJIL = new C2385141IIj();
    public final ArrayList<Integer> LJIIIIZZ = new ArrayList<>();

    @Override // X.InterfaceC1726660uvN
    public final void LJII(List<Float> list) {
    }

    @Override // X.InterfaceC1726660uvN
    public final void pause() {
    }

    @Override // X.InterfaceC1726660uvN
    public final void resume() {
    }

    @Override // X.InterfaceC1726660uvN
    public final long LIZ() {
        if (this.LIZJ) {
            return SystemClock.uptimeMillis() - this.LJIIJ;
        }
        return 0L;
    }

    @Override // X.InterfaceC1726660uvN
    public final void LIZIZ() {
        File file = this.LJIIJJI;
        if (file != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
        LJIIJ();
    }

    public final void LJIIJ() {
        LIZLLL();
        ((Keva) AudioKevaHelper.LIZ.getValue()).clear();
        this.LJJIL.set(0);
        this.LJJIII.set(0);
    }

    @Override // X.InterfaceC1726660uvN
    public final void LIZLLL() {
        if (!this.LJJIJIIJIL) {
            IMLog.i("not started asr");
            return;
        }
        IMLog.i("stopASR");
        if (this.LJIJJ != null) {
            SpeechEngine speechEngine = C2279341E3l.LIZ;
            IMLog.i("stopEngine");
            SpeechEngine speechEngine2 = C2279341E3l.LIZ;
            if (speechEngine2 != null) {
                speechEngine2.sendDirective(1001, "");
            }
        }
        this.LJJIIJ = false;
        this.LJJIII.set(0);
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJ() {
        IMLog.i("startASR");
        if (!this.LJIJJLI) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "startASR but isASRHelperInitial is false ");
            return;
        }
        this.LJJIIJ = true;
        this.LJJIJIIJIL = true;
        this.LJIJJ.LIZJ();
        this.LJIJ.post(new ARunnableS388S0100000_52(this, 2));
    }

    public final File LJIILJJIL() {
        if (this.LIZ == null) {
            Context contextLIZJ = C1740710vI2.LIZJ();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZJ);
            this.LIZ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir == null) {
                this.LIZ = FileHelper.LJIIL(contextLIZJ);
            }
            if (this.LIZ == null) {
                this.LIZ = FileHelper.getCacheDir(contextLIZJ);
            }
        }
        return this.LIZ;
    }

    public final void LJIILLIIL() {
        this.LJJ = MediaCodec.createEncoderByType("audio/mp4a-latm");
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", "audio/mp4a-latm");
        mediaFormat.setInteger("bitrate", 96000);
        mediaFormat.setInteger("channel-count", 1);
        mediaFormat.setInteger("sample-rate", 44100);
        mediaFormat.setInteger("aac-profile", 2);
        mediaFormat.setInteger("max-input-size", this.LJJII);
        this.LJJ.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
    }

    public final void LJIJI() {
        IMLog.i("AudioRecordManager", BuildConfig.BUILD_TYPE);
        LJJ(true);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.LJIILIIL;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.LJIILIIL = null;
            this.LJIILJJIL = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LJIILL;
        if (pthreadHandlerThreadV22 != null) {
            pthreadHandlerThreadV22.quitSafely();
            this.LJIILL = null;
            this.LJIILLIIL = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.LJIIZILJ;
        if (pthreadHandlerThreadV23 != null) {
            pthreadHandlerThreadV23.quitSafely();
            this.LJIIZILJ = null;
            this.LJIJ = null;
        }
    }

    public final void LJIL() {
        if (!this.LJJIJIIJIL) {
            IMLog.i("not started asr");
            return;
        }
        AudioASRHelper audioASRHelper = this.LJIJJ;
        if (audioASRHelper != null) {
            audioASRHelper.getClass();
            SpeechEngine speechEngine = C2279341E3l.LIZ;
            IMLog.i("destroyEngine");
            SpeechEngine speechEngine2 = C2279341E3l.LIZ;
            if (speechEngine2 != null) {
                speechEngine2.destroyEngine();
            }
            C2279341E3l.LIZ = null;
            C2279341E3l.LIZIZ = false;
            SpeechEngine speechEngine3 = C2279341E3l.LIZ;
            if (speechEngine3 != null) {
                speechEngine3.setListener(null);
            }
        }
        this.LJJIIJ = false;
        this.LJJIJIIJIL = false;
        LJIIJ();
    }

    public final void LJJIFFI() {
        this.LJJII = 0;
        ((Keva) AudioKevaHelper.LIZ.getValue()).clear();
        if (!this.LJJIJL) {
            this.LJJIFFI = -1;
            this.LJJIZ = null;
        }
        this.LJJIL.set(0);
        this.LJJIII.set(0);
        this.LJJIIJ = false;
        this.LJJIIJZLJL = false;
        this.LJJIIZ = new MediaCodec.BufferInfo();
        this.LJJIIZI = 0;
        this.LJJIJ = 0L;
        this.LJJIJIIJI = 0L;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = 0L;
        this.LJJJ = false;
    }

    @Override // X.InterfaceC1726660uvN
    public final boolean LIZJ() {
        C1866710yZG.onEventV3("asr_audio_send");
        if (!this.LJ) {
            IMLog.i("!mIsAudioReleased, can't sendVoice");
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(0L, "delay_time");
            c1849320y7D.LJI(Boolean.FALSE, "is_end");
            C1866710yZG.LJFF("audio_delay_send", c1849320y7D.builder());
            this.LJFF = true;
            this.LJI = System.currentTimeMillis();
            return false;
        }
        C1IIV c1iiv = this.LJII;
        if (c1iiv != null) {
            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_COMPLETE;
            C1IIU c1iiu = new C1IIU();
            c1iiu.LIZ.getClass();
            c1iiu.LIZ.LIZ = this.LJIIJJI;
            Long lValueOf = Long.valueOf(this.LJIIL);
            C1751630vZe c1751630vZe = c1iiu.LIZ;
            c1751630vZe.LIZIZ = lValueOf;
            c1iiv.LIZIZ(audioRecordStatus, c1751630vZe);
        }
        LJIIJ();
        return true;
    }

    @Override // X.InterfaceC1726660uvN
    public final float LJIIIZ() {
        int iShortValue;
        int size = 0;
        try {
            iShortValue = this.LJJIJIL.shortValue();
            this.LJJIJIL.set(0);
            if (iShortValue == 0) {
                iShortValue = this.LJJIIZI;
            } else {
                this.LJJIIZI = iShortValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "gvolevne", "java/lang/Exception", ProfileManager.VERSION);
            if (AppUtils.isDebug(C1740710vI2.LIZJ())) {
                C559630LqQ.LJ(e);
            }
            IMLog.e(e);
            iShortValue = 0;
        }
        int i = iShortValue / 1000;
        if (i >= 0) {
            if (i >= this.LJIIIIZZ.size()) {
                size = this.LJIIIIZZ.size() - 1;
            } else {
                size = i;
            }
        }
        int iIntValue = this.LJIIIIZZ.get(size).intValue() + 1;
        this.LJIIIIZZ.set(size, Integer.valueOf(iIntValue));
        if (iIntValue > this.LJIIIZ) {
            this.LJIIIZ = iIntValue;
        }
        int i2 = (size + 1) * 1000;
        if (iShortValue > i2) {
            iShortValue = i2;
        }
        return (iShortValue / r1) / 1000.0f;
    }

    public final void LJIIL() {
        try {
            this.LJJ.queueInputBuffer(this.LJJ.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT), 0, 0, this.LJJIJ, 4);
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIJJI();
            if (System.currentTimeMillis() - jCurrentTimeMillis >= 100) {
                IMLog.i("endStream drainAudioEncoder too slow");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "endstr1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LIZJ(e);
            String stackTraceString = StackTraceUtils.getStackTraceString(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("endStream fail = ");
            sb.append(stackTraceString);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            C2348811GqC c2348811GqC = this.LJIJI;
            c2348811GqC.getClass();
            C2348811GqC.LJFF(c2348811GqC, 15, stackTraceString, 4);
        }
    }

    public final File LJIILIIL() {
        Lazy lazy = ABIMAudioOptSetting.LIZ;
        if (((Boolean) ABIMAudioOptSetting.LIZ.getValue()).booleanValue()) {
            File fileLJIILJJIL = LJIILJJIL();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/im/audio");
            sb.append(System.currentTimeMillis());
            sb.append("_");
            sb.append(C0FQE.LIZ());
            sb.append(".m4a");
            return new File(fileLJIILJJIL, StringBuilderCache.release(sb));
        }
        File fileLJIILJJIL2 = LJIILJJIL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/im/audio");
        sb2.append(System.currentTimeMillis());
        sb2.append(".m4a");
        return new File(fileLJIILJJIL2, StringBuilderCache.release(sb2));
    }

    public final void LJIILL() {
        int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
        this.LJJII = minBufferSize;
        if (minBufferSize == -2) {
            IMLog.LIZJ("Invalid parameter !");
            return;
        }
        if (minBufferSize <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minBufferSize <= 0");
            sb.append(this.LJJII);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            this.LJJII = OpenOptimizeTakePhotoMaxH.OPTION_H;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMinBufferSize = ");
        sb2.append(this.LJJII);
        sb2.append(" bytes !");
        IMLog.i(StringBuilderCache.release(sb2));
        AudioRecord audioRecord = new AudioRecord(1, 44100, 16, 2, this.LJJII);
        this.LJIL = audioRecord;
        if (audioRecord.getState() == 0) {
            IMLog.LIZJ("AudioRecord initialize fail !");
        }
    }

    public final void LJJI() {
        try {
            this.LJII.LIZ(false);
            this.LJJIIZI = 0;
            AudioRecord audioRecord = this.LJIL;
            if (audioRecord != null) {
                AudioRecordEntry.stop(audioRecord, TokenCert.with("bpea-im_audio_record_stop"));
                AudioRecordEntry.release(this.LJIL, TokenCert.with("bpea-im_audio_record_release"));
                this.LJIL = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "relaurec", "java/lang/Exception", ProfileManager.VERSION);
            String strC = O.C("releaseAudioRecord exception = ", StackTraceUtils.getStackTraceString(e));
            IMLog.LIZJ(strC);
            this.LJIJI.LJ(14, strC);
        }
    }

    public final void LJIIJJI() {
        while (true) {
            int iDequeueOutputBuffer = this.LJJ.dequeueOutputBuffer(this.LJJIIZ, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            if (iDequeueOutputBuffer != -1) {
                if (iDequeueOutputBuffer == -2) {
                    this.LJJIFFI = this.LJJI.addTrack(this.LJJ.getOutputFormat());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetAudioOutputFormat, audioTrackIndex: ");
                    sb.append(this.LJJIFFI);
                    sb.append(", isMuxerStarted: ");
                    sb.append(this.LJJIIJZLJL);
                    IMLog.i(StringBuilderCache.release(sb));
                    if (this.LJJIFFI != -1 && !this.LJJIIJZLJL) {
                        this.LJJI.start();
                        this.LJJIIJZLJL = true;
                    }
                } else if (iDequeueOutputBuffer < 0) {
                    IMLog.i("unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
                } else {
                    try {
                        LJJIII(this.LJJ.getOutputBuffer(iDequeueOutputBuffer), iDequeueOutputBuffer);
                        if ((this.LJJIIZ.flags & 4) != 0) {
                            IMLog.i("BUFFER_FLAG_END_OF_STREAM");
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "dra4auenc2", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LIZJ(e);
                        String stackTraceString = StackTraceUtils.getStackTraceString(e);
                        IMLog.e("AudioRecordManager", "write audio frame fail" + stackTraceString);
                        C2348811GqC c2348811GqC = this.LJIJI;
                        c2348811GqC.getClass();
                        C2348811GqC.LJFF(c2348811GqC, 13, stackTraceString, 4);
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void LJIJJ() throws MediaCodec.CryptoException {
        while (true) {
            if (!this.LIZJ) {
                break;
            }
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "reaaubufthopt", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LIZJ(e);
                String stackTraceString = StackTraceUtils.getStackTraceString(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("readAudioBuffer fail = ");
                sb.append(stackTraceString);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                C2348811GqC c2348811GqC = this.LJIJI;
                c2348811GqC.getClass();
                C2348811GqC.LJFF(c2348811GqC, 8, stackTraceString, 4);
            }
            if (this.LJIL == null) {
                IMLog.LIZJ("audioRecord is null");
                C2348811GqC c2348811GqC2 = this.LJIJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("audioRecord is null, isRecording = ");
                sb2.append(this.LIZJ);
                String strRelease = StringBuilderCache.release(sb2);
                c2348811GqC2.getClass();
                C2348811GqC.LJFF(c2348811GqC2, 15, strRelease, 4);
                break;
            }
            int iDequeueInputBuffer = this.LJJ.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.LJJ.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.LJJIJLIJ && this.LJIL == null) {
                    IMLog.LIZJ("audioRecord is null");
                    C2348811GqC c2348811GqC3 = this.LJIJI;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("audioRecord is null & inputBufferIndex >= 0, isRecording = ");
                    sb3.append(this.LIZJ);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    c2348811GqC3.getClass();
                    C2348811GqC.LJFF(c2348811GqC3, 15, strRelease2, 4);
                    break;
                }
                int i = this.LJIL.read(inputBuffer, inputBuffer.capacity());
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (jCurrentTimeMillis2 >= 100) {
                    IMLog.i("audioRecord read too slow");
                    this.LJIJI.LJI(jCurrentTimeMillis2, "audioRecord read too slow");
                }
                inputBuffer.get(this.LJJIZ);
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                AudioKevaHelper.LIZ(this.LJJIL.get(), this.LJJIZ);
                this.LJJIL.incrementAndGet();
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                if (jCurrentTimeMillis4 >= 100) {
                    IMLog.i("saveAudioBuffer too slow");
                    this.LJIJI.LJI(jCurrentTimeMillis4, "saveAudioBuffer too slow");
                }
                short sLJIIZILJ = LJIIZILJ(i);
                if (sLJIIZILJ > this.LJJIJIL.get()) {
                    this.LJJIJIL.set(sLJIIZILJ);
                }
                if (i == -3) {
                    IMLog.LIZJ("Error ERROR_INVALID_OPERATION");
                } else if (i == -2) {
                    IMLog.LIZJ("Error ERROR_BAD_VALUE");
                } else if (i > 0) {
                    this.LJJ.queueInputBuffer(iDequeueInputBuffer, 0, i, this.LJJIJ, 0);
                    long j = this.LJJIJIIJI + i;
                    this.LJJIJIIJI = j;
                    this.LJJIJ = (j * 1000000) / 88200;
                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                    LJIIJJI();
                    long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                    if (jCurrentTimeMillis6 >= 100) {
                        IMLog.i("drainAudioEncoder too slow");
                        this.LJIJI.LJI(jCurrentTimeMillis6, "drainAudioEncoder too slow");
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("readSize: ");
                    sb4.append(i);
                    sb4.append(", < 0");
                    IMLog.LIZJ(StringBuilderCache.release(sb4));
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("inputBufferIndex < 0, ");
                sb5.append(iDequeueInputBuffer);
                IMLog.LIZJ(StringBuilderCache.release(sb5));
            }
        }
        this.LJJJ = true;
        C2348811GqC c2348811GqC4 = this.LJIJI;
        c2348811GqC4.getClass();
        C2348811GqC.LJFF(c2348811GqC4, 7, null, 6);
        LJIIL();
        LJJ(false);
        IMLog.i("finish readAudioBuffer, releaseAudio");
        try {
            LJIJJLI();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "reaaubufthopt", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString2 = StackTraceUtils.getStackTraceString(e2);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("realStopWithASR fail = ");
            sb6.append(stackTraceString2);
            IMLog.LIZJ(StringBuilderCache.release(sb6));
            C2348811GqC c2348811GqC5 = this.LJIJI;
            c2348811GqC5.getClass();
            C2348811GqC.LJFF(c2348811GqC5, 14, stackTraceString2, 4);
        }
        this.LJ = true;
        C2348811GqC c2348811GqC6 = this.LJIJI;
        c2348811GqC6.getClass();
        C2348811GqC.LJFF(c2348811GqC6, 2, null, 6);
        C470940ISb.LIZIZ(new ARunnableS387S0100000_51(this, 11));
    }

    public final void LJIJJLI() {
        this.LJII.LIZ(false);
        long jUptimeMillis = SystemClock.uptimeMillis() - this.LJIIJ;
        this.LJIIL = jUptimeMillis;
        if (jUptimeMillis < this.LIZIZ) {
            IMLog.i("< mMinDuration");
            LJIIJ();
            File file = this.LJIIJJI;
            if (file != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            C1IIV c1iiv = this.LJII;
            if (c1iiv != null) {
                AudioRecordStatus audioRecordStatus = AudioRecordStatus.RRCORD_ERROR;
                C1IIU c1iiu = new C1IIU();
                c1iiu.LIZ.LIZLLL = -1;
                Long lValueOf = Long.valueOf(this.LJIIL);
                C1751630vZe c1751630vZe = c1iiu.LIZ;
                c1751630vZe.LIZIZ = lValueOf;
                c1751630vZe.getClass();
                c1iiv.LIZIZ(audioRecordStatus, c1iiu.LIZ);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isCancel: ");
        sb.append(this.LIZLLL);
        sb.append("， isASRIng：");
        sb.append(this.LJJIIJ);
        IMLog.i(StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            LJIIJ();
            File file2 = this.LJIIJJI;
            if (file2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
            C1IIV c1iiv2 = this.LJII;
            if (c1iiv2 == null) {
                return;
            }
            AudioRecordStatus audioRecordStatus2 = AudioRecordStatus.RECORD_CANCEL;
            C1IIU c1iiu2 = new C1IIU();
            c1iiu2.LIZ.getClass();
            Long lValueOf2 = Long.valueOf(this.LJIIL);
            C1751630vZe c1751630vZe2 = c1iiu2.LIZ;
            c1751630vZe2.LIZIZ = lValueOf2;
            c1iiv2.LIZIZ(audioRecordStatus2, c1751630vZe2);
            return;
        }
        if (!this.LJJIIJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJIIJ();
            this.LJJJIL.LJIIJ = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            Long l = this.LJJJIL.LIZIZ;
            if (l == null) {
                l = 0L;
            }
            this.LJJJIL.LJIIJJI = Long.valueOf(System.currentTimeMillis() - l.longValue());
            C1IIV c1iiv3 = this.LJII;
            if (c1iiv3 != null) {
                AudioRecordStatus audioRecordStatus3 = AudioRecordStatus.RECORD_COMPLETE;
                C1IIU c1iiu3 = new C1IIU();
                c1iiu3.LIZ.getClass();
                c1iiu3.LIZ.LIZ = this.LJIIJJI;
                Long lValueOf3 = Long.valueOf(this.LJIIL);
                C1751630vZe c1751630vZe3 = c1iiu3.LIZ;
                c1751630vZe3.LIZIZ = lValueOf3;
                c1iiv3.LIZIZ(audioRecordStatus3, c1751630vZe3);
            }
            if (!AudioRecordCommonSetting.LIZ().LIZIZ()) {
                return;
            }
            C2385131IIi.LIZ(this.LJJJIL);
            return;
        }
        C1IIV c1iiv4 = this.LJII;
        if (c1iiv4 == null) {
            return;
        }
        AudioRecordStatus audioRecordStatus4 = AudioRecordStatus.RECORD_ASR;
        C1IIU c1iiu4 = new C1IIU();
        c1iiu4.LIZ.getClass();
        c1iiu4.LIZ.LIZ = this.LJIIJJI;
        Long lValueOf4 = Long.valueOf(this.LJIIL);
        C1751630vZe c1751630vZe4 = c1iiu4.LIZ;
        c1751630vZe4.LIZIZ = lValueOf4;
        c1iiv4.LIZIZ(audioRecordStatus4, c1751630vZe4);
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJFF(String language) {
        if (!this.LJJIJIIJIL) {
            IMLog.i("not started asr");
            return;
        }
        this.LJJIII.set(0);
        if (this.LJIJJ != null) {
            Intrinsics.checkNotNullParameter(language, "language");
            C2279341E3l.LIZ(language);
            LJ();
        }
    }

    public final short LJIIZILJ(int i) {
        int iMin = Math.min(this.LJJIZ.length, i);
        short sMax = 0;
        for (int i2 = 0; i2 < iMin / 2; i2++) {
            byte[] bArr = this.LJJIZ;
            int i3 = i2 * 2;
            short s = (short) (((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255));
            if (s == Short.MIN_VALUE) {
                s = Short.MAX_VALUE;
            } else if (s < 0) {
                s = (short) (-s);
            }
            sMax = (short) Math.max((int) sMax, (int) s);
        }
        return sMax;
    }

    public final void LJIJ(String str) {
        C1IIV c1iiv = this.LJII;
        if (c1iiv != null) {
            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_START;
            C1IIU c1iiu = new C1IIU();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start bpeaCert = ");
            sb.append(str);
            StringBuilderCache.release(sb);
            c1iiu.LIZ.getClass();
            c1iiu.LIZ(this.LJIIJ);
            c1iiv.LIZIZ(audioRecordStatus, c1iiu.LIZ);
        }
    }

    public final void LJJII(String str) {
        try {
            AudioRecordEntry.startRecording(this.LJIL, TokenCert.with(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "strec17", "java/lang/Exception", ProfileManager.VERSION);
            String strC = O.C("start exception = ", StackTraceUtils.getStackTraceString(e));
            IMLog.LIZJ(strC);
            if (this.LJIL == null) {
                strC = "audioRecord is null";
            }
            this.LJIJI.LJ(12, strC);
        }
    }

    public C2385091IIe(C1IIV c1iiv) {
        this.LJIJJLI = false;
        this.LJII = c1iiv;
        int i = 0;
        do {
            this.LJIIIIZZ.add(0);
            i++;
        } while (i < 40);
        this.LJIIIZ = 0;
        this.LJIJJLI = false;
    }

    public final void LJJ(boolean z) {
        IMLog.i("releaseAudio, releaseASR: " + z);
        try {
            LJJI();
            if (z) {
                LJIL();
            }
            MediaCodec mediaCodec = this.LJJ;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.LJJ.release();
                this.LJJ = null;
            }
            if (this.LJJI != null && this.LJJIIJZLJL) {
                this.LJJI.stop();
                this.LJJI.release();
                this.LJJI = null;
                this.LJJIIJZLJL = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "relau", "java/lang/Exception", ProfileManager.VERSION);
            String str = "releaseAudio exception = " + StackTraceUtils.getStackTraceString(e);
            IMLog.LIZJ(str);
            this.LJIJI.LJ(14, str);
        }
    }

    @Override // X.InterfaceC1726660uvN
    public final void start(final String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJJJIL.LIZ = Long.valueOf(jCurrentTimeMillis);
        if (this.LJIILIIL == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AudioRecordControl");
            this.LJIILIIL = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        if (this.LJIILJJIL == null) {
            this.LJIILJJIL = new ImHandler(this.LJIILIIL.getLooper());
        }
        if (this.LJIILL == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("AudioRecordThread");
            this.LJIILL = pthreadHandlerThreadV22;
            ThreadMethodProxy.start(pthreadHandlerThreadV22);
        }
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new ImHandler(this.LJIILL.getLooper());
        }
        if (this.LJIIZILJ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = new PthreadHandlerThreadV2("ASRThread");
            this.LJIIZILJ = pthreadHandlerThreadV23;
            ThreadMethodProxy.start(pthreadHandlerThreadV23);
        }
        if (this.LJIJ == null) {
            this.LJIJ = new ImHandler(this.LJIIZILJ.getLooper());
        }
        this.LJJJIL.LIZJ = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        if (this.LIZJ) {
            IMLog.i("AudioRecordManager", "start already started");
            return;
        }
        IMLog.i("AudioRecordManager", "start");
        this.LIZJ = true;
        if (!this.LJJIJL) {
            LJJIFFI();
        }
        if (this.LJIILJJIL != null) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.LJIILJJIL.post(new Runnable() { // from class: X.1IIf
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    final C2385091IIe c2385091IIe = this.a;
                    long j = jCurrentTimeMillis2;
                    String str2 = str;
                    c2385091IIe.LJJJIL.LIZLLL = Long.valueOf(System.currentTimeMillis() - j);
                    try {
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        if (c2385091IIe.LJJJI) {
                            c2385091IIe.LJIIJ = SystemClock.uptimeMillis();
                        }
                        File fileLJIILIIL = c2385091IIe.LJIILIIL();
                        c2385091IIe.LJIIJJI = fileLJIILIIL;
                        if (!fileLJIILIIL.getParentFile().exists()) {
                            c2385091IIe.LJIIJJI.getParentFile().mkdirs();
                        }
                        c2385091IIe.LJIIJJI.createNewFile();
                        c2385091IIe.LJJJIL.LJ = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3);
                        c2385091IIe.LJIILL();
                        c2385091IIe.LJJI = new MediaMuxer(c2385091IIe.LJIIJJI.getAbsolutePath(), 0);
                        c2385091IIe.LJIILLIIL();
                        if (!c2385091IIe.LJJJI) {
                            c2385091IIe.LJIIJ = SystemClock.uptimeMillis();
                        }
                        if (c2385091IIe.LJJIJLIJ) {
                            c2385091IIe.LJJII(str2);
                        } else {
                            AudioRecordEntry.startRecording(c2385091IIe.LJIL, TokenCert.with(str2));
                        }
                        c2385091IIe.LJJ.start();
                        c2385091IIe.LJJIZ = new byte[c2385091IIe.LJJII];
                        c2385091IIe.LJJIFFI = -1;
                        if (c2385091IIe.LJJIJL) {
                            c2385091IIe.LJII.LIZ(true);
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            c2385091IIe.LJJIFFI();
                            c2385091IIe.LJJJIL.LJFF = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis4);
                            Long l = c2385091IIe.LJJJIL.LIZ;
                            if (l == null) {
                                l = 0L;
                            }
                            c2385091IIe.LJJJIL.LJII = Long.valueOf(System.currentTimeMillis() - l.longValue());
                            c2385091IIe.LJIJ(str2);
                            c2385091IIe.LJIJJ();
                            return;
                        }
                        c2385091IIe.LJIILLIIL.post(new Runnable() { // from class: X.1IIg
                            @Override // java.lang.Runnable
                            public final void run() throws MediaCodec.CryptoException {
                                C2385091IIe c2385091IIe2 = c2385091IIe;
                                while (c2385091IIe2.LIZJ) {
                                    try {
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "lambda$readAudioBuffer$2", "java/lang/Exception", ProfileManager.VERSION);
                                        C559630LqQ.LIZJ(e);
                                        String stackTraceString = StackTraceUtils.getStackTraceString(e);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("readAudioBuffer fail = ");
                                        sb.append(stackTraceString);
                                        IMLog.LIZJ(StringBuilderCache.release(sb));
                                        C2348811GqC c2348811GqC = c2385091IIe2.LJIJI;
                                        c2348811GqC.getClass();
                                        C2348811GqC.LJFF(c2348811GqC, 8, stackTraceString, 4);
                                    }
                                    if (c2385091IIe2.LJIL == null) {
                                        IMLog.LIZJ("audioRecord is null");
                                        break;
                                    }
                                    int iDequeueInputBuffer = c2385091IIe2.LJJ.dequeueInputBuffer(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                    if (iDequeueInputBuffer >= 0) {
                                        ByteBuffer inputBuffer = c2385091IIe2.LJJ.getInputBuffer(iDequeueInputBuffer);
                                        inputBuffer.clear();
                                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                                        int i = c2385091IIe2.LJIL.read(inputBuffer, inputBuffer.capacity());
                                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                        if (jCurrentTimeMillis6 >= 100) {
                                            IMLog.i("audioRecord read too slow");
                                            c2385091IIe2.LJIJI.LJI(jCurrentTimeMillis6, "audioRecord read too slow");
                                        }
                                        inputBuffer.get(c2385091IIe2.LJJIZ);
                                        long jCurrentTimeMillis7 = System.currentTimeMillis();
                                        AudioKevaHelper.LIZ(c2385091IIe2.LJJIL.get(), c2385091IIe2.LJJIZ);
                                        c2385091IIe2.LJJIL.incrementAndGet();
                                        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
                                        if (jCurrentTimeMillis8 >= 100) {
                                            IMLog.i("saveAudioBuffer too slow");
                                            c2385091IIe2.LJIJI.LJI(jCurrentTimeMillis8, "saveAudioBuffer too slow");
                                        }
                                        short sLJIIZILJ = c2385091IIe2.LJIIZILJ(i);
                                        if (sLJIIZILJ > c2385091IIe2.LJJIJIL.get()) {
                                            c2385091IIe2.LJJIJIL.set(sLJIIZILJ);
                                        }
                                        if (i == -3) {
                                            IMLog.LIZJ("Error ERROR_INVALID_OPERATION");
                                        } else if (i == -2) {
                                            IMLog.LIZJ("Error ERROR_BAD_VALUE");
                                        } else if (i > 0) {
                                            c2385091IIe2.LJJ.queueInputBuffer(iDequeueInputBuffer, 0, i, c2385091IIe2.LJJIJ, 0);
                                            long j2 = c2385091IIe2.LJJIJIIJI + i;
                                            c2385091IIe2.LJJIJIIJI = j2;
                                            c2385091IIe2.LJJIJ = (j2 * 1000000) / 88200;
                                            long jCurrentTimeMillis9 = System.currentTimeMillis();
                                            c2385091IIe2.LJIIJJI();
                                            long jCurrentTimeMillis10 = System.currentTimeMillis() - jCurrentTimeMillis9;
                                            if (jCurrentTimeMillis10 >= 100) {
                                                IMLog.i("drainAudioEncoder too slow");
                                                c2385091IIe2.LJIJI.LJI(jCurrentTimeMillis10, "drainAudioEncoder too slow");
                                            }
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("readSize: ");
                                            sb2.append(i);
                                            sb2.append(", < 0");
                                            IMLog.LIZJ(StringBuilderCache.release(sb2));
                                        }
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("inputBufferIndex < 0, ");
                                        sb3.append(iDequeueInputBuffer);
                                        IMLog.LIZJ(StringBuilderCache.release(sb3));
                                    }
                                }
                                c2385091IIe2.LJJJ = true;
                                C2348811GqC c2348811GqC2 = c2385091IIe2.LJIJI;
                                c2348811GqC2.getClass();
                                C2348811GqC.LJFF(c2348811GqC2, 7, null, 6);
                                c2385091IIe2.LJIILJJIL.post(new ARunnableS387S0100000_51(c2385091IIe2, 12));
                            }
                        });
                        c2385091IIe.LJII.LIZ(true);
                        c2385091IIe.LJIJ(str2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.h.aud", "rea1stbaurec", "java/lang/Exception", ProfileManager.VERSION);
                        C1IIV c1iiv = c2385091IIe.LJII;
                        if (c1iiv != null) {
                            AudioRecordStatus audioRecordStatus = AudioRecordStatus.RECORD_INIT_ERROR;
                            C1IIU c1iiu = new C1IIU();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("start bpeaCert = ");
                            sb.append(str2);
                            StringBuilderCache.release(sb);
                            c1iiu.LIZ.getClass();
                            c1iiu.LIZ(c2385091IIe.LJIIJ);
                            c1iiv.LIZIZ(audioRecordStatus, c1iiu.LIZ);
                        }
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJI(Boolean.FALSE, "init_media_recorder_success");
                        C1866710yZG.LJFF("audio_init_error", c1849320y7D.builder());
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start exception = ");
                        sb2.append(StackTraceUtils.getStackTraceString(e));
                        String strRelease = StringBuilderCache.release(sb2);
                        IMLog.LIZJ(strRelease);
                        C2348811GqC c2348811GqC = c2385091IIe.LJIJI;
                        c2348811GqC.getClass();
                        C2348811GqC.LJFF(c2348811GqC, 12, strRelease, 4);
                    }
                }
            });
        }
        C2348811GqC c2348811GqC = this.LJIJI;
        c2348811GqC.getClass();
        C2348811GqC.LJFF(c2348811GqC, 5, null, 4);
    }

    @Override // X.InterfaceC1726660uvN
    public final void LJIIIIZZ(boolean z, boolean z2) {
        this.LJJIIJ = z2;
        if (!this.LIZJ) {
            IMLog.i("AudioRecordManager", "stop already stopped");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop, isCancel: ");
        sb.append(z);
        sb.append(", isASRIng: ");
        sb.append(z2);
        IMLog.i("AudioRecordManager", StringBuilderCache.release(sb));
        this.LIZJ = false;
        this.LJJJIL.LIZIZ = Long.valueOf(System.currentTimeMillis());
        this.LIZLLL = z;
        if (this.LJJIJLIJ) {
            LJJI();
        } else {
            this.LJIILJJIL.post(new ARunnableS388S0100000_52(this, 3));
        }
        C2348811GqC c2348811GqC = this.LJIJI;
        c2348811GqC.getClass();
        C2348811GqC.LJFF(c2348811GqC, 6, null, 6);
    }

    public final void LJJIII(ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("encoderOutputBuffer ");
            sb.append(i);
            sb.append(" was null");
            String strRelease = StringBuilderCache.release(sb);
            IMLog.LIZJ(strRelease);
            C559630LqQ.LIZJ(new RuntimeException(strRelease));
            return;
        }
        if ((this.LJJIIZ.flags & 2) != 0) {
            IMLog.i("ignoring BUFFER_FLAG_CODEC_CONFIG");
            this.LJJIIZ.size = 0;
        }
        if (this.LJJIIZ.size != 0 && this.LJJIIJZLJL && this.LJJIFFI != -1) {
            byteBuffer.position(this.LJJIIZ.offset);
            MediaCodec.BufferInfo bufferInfo = this.LJJIIZ;
            byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
            this.LJJI.writeSampleData(this.LJJIFFI, byteBuffer, this.LJJIIZ);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("audioTrackIndex: ");
            sb2.append(this.LJJIFFI);
            sb2.append("bufferInfo size: ");
            sb2.append(this.LJJIIZ.size);
            sb2.append("isMuxerStarted: ");
            sb2.append(this.LJJIIJZLJL);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        this.LJJ.releaseOutputBuffer(i, false);
    }
}
