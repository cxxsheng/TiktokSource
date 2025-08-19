package X;

import O.O;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.base.codec.AudioConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800020wph {
    public volatile int LIZ;
    public volatile PthreadHandlerThreadV2 LIZIZ;
    public HandlerC1800040wpj LIZJ;
    public volatile MediaCodec LIZLLL;
    public volatile InterfaceC1800130wps LJFF;
    public String LJI;
    public String LJII;
    public int LJIIJ;
    public AudioConfig LJIIJJI;
    public Queue<C1800060wpl> LJIIL;
    public byte[] LJIILJJIL;
    public final MediaCodec.BufferInfo LJ = new MediaCodec.BufferInfo();
    public volatile AtomicInteger LJIIIIZZ = new AtomicInteger(0);
    public volatile AtomicInteger LJIIIZ = new AtomicInteger(0);
    public final AtomicInteger LJIILIIL = new AtomicInteger();
    public final Queue<C1800060wpl> LJIILL = new ConcurrentLinkedQueue();
    public int LJIILLIIL = 0;
    public int LJIIZILJ = 10;
    public int LJIJ = 0;
    public int LJIJI = 2;
    public int LJIJJ = 0;
    public long LJIJJLI = -1;

    public final synchronized void LJFF() {
        if (this.LIZ == 0) {
            RecorderLog.LJI("AudioEncoder", "Encoder is not start");
            return;
        }
        if (this.LIZ == 4) {
            RecorderLog.LJI("AudioEncoder", "Alread call stop");
            return;
        }
        if (this.LIZIZ != null && ThreadMethodProxy.isAlive(this.LIZIZ)) {
            this.LIZ = 4;
            sendEmptyMessage(3);
        } else {
            LIZLLL();
        }
    }

    public final void LIZLLL() throws JSONException {
        if (this.LIZLLL != null) {
            try {
                this.LIZLLL.stop();
                this.LIZLLL.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.AudioEncoder", "onStopEncoder", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                RecorderLog.LIZIZ("AudioEncoder", O.C("Encoder.stop err:", e.getMessage()));
            }
            this.LIZLLL = null;
        }
        int i = this.LJIJJ;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("used_buffer_size", i);
            C1799610wp2.LIZ("grecorder_max_audio_buffer_used_size", null, jSONObject, null);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.gre3.cod1.AudioEncoder", "reportEachRecordMaxBufferUsedSize", "org/json/JSONException", ProfileManager.VERSION);
        }
        Queue<C1800060wpl> queue = this.LJIIL;
        if (queue != null) {
            ((ConcurrentLinkedQueue) queue).clear();
            this.LJIILIIL.set(0);
            this.LJIIL = null;
        }
        ((ConcurrentLinkedQueue) this.LJIILL).clear();
        this.LJIILJJIL = null;
        C1800050wpk c1800050wpk = C1800050wpk.LIZLLL;
        c1800050wpk.LIZ = null;
        c1800050wpk.LIZIZ = null;
        c1800050wpk.LIZJ = null;
        this.LIZ = 0;
        if (this.LJFF != null) {
            ((C1800090wpo) this.LJFF).LIZ.LJIIIZ();
        }
    }

    public final void LJ() {
        RecorderLog.LIZ("AudioEncoder", "start()");
        if (this.LIZ > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Encoder has been started, state:");
            sb.append(this.LIZ);
            RecorderLog.LJI("AudioEncoder", StringBuilderCache.release(sb));
            return;
        }
        this.LJIJJLI = 0L;
        this.LJIIJ = 0;
        this.LJIJ = 0;
        this.LJIILLIIL = 0;
        this.LJIIIZ.set(0);
        this.LJIIIIZZ.set(0);
        this.LJIILIIL.set(0);
        ((ConcurrentLinkedQueue) this.LJIILL).clear();
        this.LIZ = 0;
        if (this.LIZIZ == null) {
            this.LIZIZ = new PthreadHandlerThreadV2("AudioEncoder");
            ThreadMethodProxy.start(this.LIZIZ);
            final Looper looper = this.LIZIZ.getLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looper, this) { // from class: X.0wpj
                public final WeakReference<C1800020wph> r;

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message message) throws JSONException {
                    int i = message.what;
                    int i2 = 3;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && this.r.get() != null) {
                                C1800020wph c1800020wph = this.r.get();
                                c1800020wph.getClass();
                                RecorderLog.LIZ("AudioEncoder", "stopEncoder");
                                c1800020wph.LIZJ(true, null);
                                c1800020wph.LIZLLL();
                                return;
                            }
                            return;
                        }
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("AudioEncoder", "handleMsg MSG_FRAME");
                        }
                        if (this.r.get() == null) {
                            return;
                        }
                        C1800020wph c1800020wph2 = this.r.get();
                        C1800060wpl c1800060wpl = (C1800060wpl) message.obj;
                        int iDecrementAndGet = c1800020wph2.LJIIIIZZ.decrementAndGet();
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("handleFrame frame message count = ");
                            sb2.append(iDecrementAndGet);
                            RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb2));
                        }
                        c1800020wph2.LIZJ(false, c1800060wpl);
                        return;
                    }
                    if (this.r.get() == null) {
                        return;
                    }
                    C1800020wph c1800020wph3 = this.r.get();
                    c1800020wph3.getClass();
                    RecorderLog.LIZ("AudioEncoder", "startEncoder.");
                    if (c1800020wph3.LIZLLL != null) {
                        RecorderLog.LIZIZ("AudioEncoder", "Encoder has been started!");
                    } else {
                        AudioConfig audioConfig = c1800020wph3.LJIIJJI;
                        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", audioConfig.sampleRate, audioConfig.channelCount);
                        mediaFormatCreateAudioFormat.setInteger("aac-profile", c1800020wph3.LJIIJJI.LIZ);
                        mediaFormatCreateAudioFormat.setInteger("bitrate", c1800020wph3.LJIIJJI.bitRate);
                        AudioConfig audioConfig2 = c1800020wph3.LJIIJJI;
                        mediaFormatCreateAudioFormat.setInteger("max-input-size", audioConfig2.sampleRate * audioConfig2.channelCount * 2);
                        if (RecorderLog.LIZJ()) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("format = ");
                            sb3.append(mediaFormatCreateAudioFormat);
                            RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb3));
                        }
                        String string = mediaFormatCreateAudioFormat.getString("mime");
                        if (TextUtils.isEmpty(string)) {
                            RecorderLog.LJFF("AudioEncoder", new IllegalStateException("Mine type must not empty!"));
                        }
                        c1800020wph3.LJI = "BaseEncoder#encodeTotal-audio";
                        c1800020wph3.LJII = "BaseEncoder#encodeConsume-audio";
                        try {
                            RecorderLog.LIZ("AudioEncoder", "before createEncoderByType");
                            c1800020wph3.LIZLLL = MediaCodec.createEncoderByType(string);
                            RecorderLog.LIZ("AudioEncoder", "after createEncoderByType");
                            try {
                                c1800020wph3.LIZLLL.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("configure() called:");
                                sb4.append(c1800020wph3.LIZLLL.getCodecInfo().getName());
                                sb4.append(", mediaFormat:");
                                sb4.append(c1800020wph3.LIZLLL.getOutputFormat());
                                RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb4));
                                try {
                                    c1800020wph3.LIZLLL.start();
                                    RecorderLog.LIZ("AudioEncoder", "startEncoder() called: mEncoder.start end");
                                    i2 = 2;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.AudioEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(" encoder start err:");
                                    sb5.append(e.getMessage());
                                    RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb5));
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.gre3.cod1.AudioEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                RecorderLog.LIZIZ("AudioEncoder", "Mediacodec configure err.");
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.gre3.cod1.AudioEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            RecorderLog.LIZIZ("AudioEncoder", "Mediacodec createEncoderByType err.");
                        }
                    }
                    c1800020wph3.LIZ = i2;
                    if (c1800020wph3.LJFF == null) {
                        return;
                    }
                    c1800020wph3.LJFF.getClass();
                }

                {
                    this.r = new WeakReference<>(this);
                }
            };
            QmiHandler.setName2(transmitHandler, "AudioEncoder_start_mHandler");
            this.LIZJ = (HandlerC1800040wpj) transmitHandler;
        }
        sendEmptyMessage(1);
        C1799980wpd c1799980wpd = C1799960wpb.LIZ().LJ;
        this.LJIIZILJ = c1799980wpd.LIZJ;
        int i = c1799980wpd.LJI;
        if (i <= 0) {
            i = 2;
        }
        this.LJIJI = i;
        this.LJIJJ = 0;
        this.LIZ = 1;
    }

    public final void LIZ(C1800060wpl c1800060wpl) {
        if (((ConcurrentLinkedQueue) this.LJIILL).size() < this.LJIIZILJ) {
            ((ConcurrentLinkedQueue) this.LJIILL).offer(c1800060wpl);
        } else {
            int i = this.LJIJ + 1;
            this.LJIJ = i;
            if (i % this.LJIJI == 0) {
                int i2 = this.LJIILLIIL + 1;
                this.LJIILLIIL = i2;
                if (i2 % 10 == 0) {
                    this.LJIILLIIL = 0;
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("AudioEncoder", "logUnConsumeFrameEach10Time");
                    }
                }
                Object objPoll = ((ConcurrentLinkedQueue) this.LJIILL).poll();
                Queue<C1800060wpl> queue = this.LJIIL;
                if (queue != null && objPoll != null) {
                    ((ConcurrentLinkedQueue) queue).offer(objPoll);
                }
                this.LJIILIIL.decrementAndGet();
                ((ConcurrentLinkedQueue) this.LJIILL).offer(c1800060wpl);
            } else {
                Queue<C1800060wpl> queue2 = this.LJIIL;
                if (queue2 != null && c1800060wpl != null) {
                    ((ConcurrentLinkedQueue) queue2).offer(c1800060wpl);
                }
                this.LJIILIIL.decrementAndGet();
            }
        }
        if (this.LJIJJ < ((ConcurrentLinkedQueue) this.LJIILL).size()) {
            this.LJIJJ = ((ConcurrentLinkedQueue) this.LJIILL).size();
        }
    }

    public C1800020wph(AudioConfig audioConfig, C1800090wpo c1800090wpo) {
        this.LJFF = c1800090wpo;
        this.LJIIJJI = audioConfig;
    }

    public final boolean LIZIZ(boolean z, C1800060wpl c1800060wpl) throws JSONException, MediaCodec.CryptoException {
        long j;
        byte[] bArr;
        boolean z2;
        if (!z && c1800060wpl == null) {
            if (RecorderLog.LIZJ()) {
                RecorderLog.LJI("AudioEncoder", "inputBufferByMediaCodec frame == null.");
            }
            return false;
        }
        if (c1800060wpl != null) {
            j = c1800060wpl.LIZLLL / 1000;
            if (RecorderLog.LIZJ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dequeueInputBuffer pts(us): ");
                sb.append(j);
                RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb));
            }
            if (this.LJIJJLI > j) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dequeueInputBuffer get err pts(us), last:");
                sb2.append(this.LJIJJLI);
                sb2.append(" > cur:");
                sb2.append(j);
                RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb2));
            }
            this.LJIJJLI = j;
            byte[] bArr2 = this.LJIILJJIL;
            if (bArr2 == null || bArr2.length != c1800060wpl.LIZJ) {
                this.LJIILJJIL = new byte[c1800060wpl.LIZJ];
            }
            System.arraycopy(c1800060wpl.LIZIZ, 0, this.LJIILJJIL, 0, c1800060wpl.LIZJ);
            bArr = this.LJIILJJIL;
            if (bArr == null) {
                RecorderLog.LIZIZ("AudioEncoder", "dequeueInputBuffer failed to extract data from frame object");
                return false;
            }
        } else {
            j = 0;
            bArr = null;
        }
        if (this.LIZLLL == null) {
            RecorderLog.LJI("AudioEncoder", "Encoder might be release!");
            C1784450wQa.LIZ().LIZLLL(1, 2600, j);
            return false;
        }
        try {
            int iDequeueInputBuffer = this.LIZLLL.dequeueInputBuffer(1000L);
            if (iDequeueInputBuffer >= 0) {
                if (z) {
                    try {
                        z2 = true;
                        z2 = true;
                        z2 = true;
                    } catch (Exception e) {
                        e = e;
                        z2 = true;
                    }
                    try {
                        this.LIZLLL.queueInputBuffer(iDequeueInputBuffer, 0, 0, j, 4);
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LJI("AudioEncoder", "inputBuffer signEOF");
                        }
                    } catch (Exception e2) {
                        e = e2;
                        CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.AudioEncoder", "onDequeueInputBufferInMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("dequeueInputBuffer queueInputBuffer err:");
                        sb3.append(e.getMessage());
                        RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb3));
                        C1784450wQa.LIZ().LIZLLL(z2 ? 1 : 0, 2640, j);
                        this.LJIIJ = 0;
                        return z2;
                    }
                } else {
                    z2 = true;
                    z2 = true;
                    int length = bArr.length;
                    try {
                        ByteBuffer inputBuffer = this.LIZLLL.getInputBuffer(iDequeueInputBuffer);
                        inputBuffer.clear();
                        inputBuffer.put(bArr);
                        try {
                        } catch (Exception e3) {
                            e = e3;
                        }
                        try {
                            this.LIZLLL.queueInputBuffer(iDequeueInputBuffer, 0, length, j, 0);
                            if (RecorderLog.LIZJ()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("encode: with index: ");
                                sb4.append(iDequeueInputBuffer);
                                sb4.append(", length(byte):");
                                sb4.append(length);
                                sb4.append(", pts(us):");
                                sb4.append(j);
                                RecorderLog.LIZ("AudioEncoder", StringBuilderCache.release(sb4));
                            }
                        } catch (Exception e4) {
                            e = e4;
                            CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.AudioEncoder", "onDequeueInputBufferInMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append(" encoder queueInputBuffer err:");
                            sb5.append(e.getMessage());
                            RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb5));
                            C1784450wQa.LIZ().LIZLLL(1, 2620, j);
                            return false;
                        }
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.b.gre3.cod1.AudioEncoder", "onDequeueInputBufferInMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("dequeueInputBuffer getInputBuffer err:");
                        sb6.append(e5.getMessage());
                        sb6.append(", index:");
                        sb6.append(iDequeueInputBuffer);
                        RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb6));
                        C1784450wQa.LIZ().LIZLLL(1, 2630, j);
                        return false;
                    }
                }
                this.LJIIJ = 0;
                return z2;
            }
            if (RecorderLog.LIZJ()) {
                RecorderLog.LJ("AudioEncoder", "input buffer not available");
            }
            int i = this.LJIIJ + 1;
            this.LJIIJ = i;
            if (i == 10) {
                RecorderLog.LJ("AudioEncoder", "audio onInputBufferCountErrEvent errCount10");
                try {
                    new JSONObject();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "audio");
                    jSONObject.put("errCount", 10);
                    C1799610wp2.LIZ("grecorder_err_input_no_available_many_time", jSONObject, null, null);
                    return false;
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.gre3.cod1.AudioEncoder", "onInputBufferCountErrEvent", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                }
            }
            return false;
        } catch (Exception e7) {
            CatcherTrace.reportThrowable(e7, "c.b.gre3.cod1.AudioEncoder", "onDequeueInputBufferInMediaCodec", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(" BaseEncoder dequeueInputBuffer err:");
            sb7.append(e7.getMessage());
            RecorderLog.LIZIZ("AudioEncoder", StringBuilderCache.release(sb7));
            C1784450wQa.LIZ().LIZLLL(1, 2610, j);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r19, X.C1800060wpl r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1800020wph.LIZJ(boolean, X.0wpl):void");
    }
}
