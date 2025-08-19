package X;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.GRecorderSDK;
import com.bytedance.grecorder.base.api.IConsumer;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.codec.VideoConfig;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.grecorder.codec.UnityMediaCodecEncoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0wpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800030wpi {
    public volatile PthreadHandlerThreadV2 LIZ;
    public volatile HandlerC1800010wpg LIZIZ;
    public volatile MediaCodec LIZJ;
    public final MediaCodec.BufferInfo LIZLLL = new MediaCodec.BufferInfo();
    public volatile InterfaceC1800140wpt LJ;
    public long LJFF;
    public volatile long LJI;
    public long LJII;
    public VideoConfig LJIIIIZZ;
    public volatile AtomicInteger LJIIIZ;

    public final void LIZIZ() {
        if (RecorderLog.LIZJ()) {
            RecorderLog.LIZ("HWVideoEncoder", "start()");
        }
        if (this.LIZ != null) {
            RecorderLog.LJI("HWVideoEncoder", "Encoder has been started!");
            return;
        }
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LIZ = new PthreadHandlerThreadV2("HWVideoEncoder");
        ThreadMethodProxy.start(this.LIZ);
        TransmitHandler transmitHandler = new TransmitHandler(this.LIZ.getLooper(), this) { // from class: X.0wpg
            public final WeakReference<C1800030wpi> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                InterfaceC1800160wpv interfaceC1800160wpv;
                UnityRecorderV2 unityRecorderV2;
                IEncoder iEncoder;
                MediaCodec mediaCodec;
                C1800030wpi c1800030wpi = this.r.get();
                if (c1800030wpi == null) {
                    return;
                }
                int i = message.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4 && (mediaCodec = c1800030wpi.LIZJ) != null) {
                                Bundle bundle = new Bundle();
                                bundle.putInt("request-sync", 0);
                                mediaCodec.setParameters(bundle);
                                return;
                            }
                            return;
                        }
                        RecorderLog.LIZ("HWVideoEncoder", "Encoder release");
                        c1800030wpi.LIZ(true);
                        if (c1800030wpi.LIZJ != null) {
                            try {
                                c1800030wpi.LIZJ.stop();
                                c1800030wpi.LIZJ.release();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.HarewareVideoEncoder", "stopEncoder", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                RecorderLog.LIZIZ("HWVideoEncoder", "Encoder.stop err:" + e.getMessage());
                            }
                            c1800030wpi.LIZJ = null;
                        }
                        if (c1800030wpi.LJ == null) {
                            return;
                        }
                        ((C1800080wpn) c1800030wpi.LJ).LIZ.LJIIIZ();
                        return;
                    }
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("HWVideoEncoder", "handleMsg MSG_FRAME");
                    }
                    int iDecrementAndGet = c1800030wpi.LJIIIZ.decrementAndGet();
                    if (RecorderLog.LIZJ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleFrame frame message count = ");
                        sb.append(iDecrementAndGet);
                        RecorderLog.LIZ("HWVideoEncoder", StringBuilderCache.release(sb));
                    }
                    c1800030wpi.LIZ(false);
                    return;
                }
                RecorderLog.LIZ("HWVideoEncoder", "startEncoder.");
                if (c1800030wpi.LIZJ != null) {
                    RecorderLog.LIZIZ("HWVideoEncoder", "Encoder has been started!");
                } else {
                    VideoConfig videoConfig = c1800030wpi.LJIIIIZZ;
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", videoConfig.LIZ, videoConfig.LIZIZ);
                    mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", c1800030wpi.LJIIIIZZ.LIZJ);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", c1800030wpi.LJIIIIZZ.LIZLLL);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", c1800030wpi.LJIIIIZZ.LJ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("createMediaFormat:");
                    sb2.append(mediaFormatCreateVideoFormat);
                    RecorderLog.LJ("HWVideoEncoder", StringBuilderCache.release(sb2));
                    String string = mediaFormatCreateVideoFormat.getString("mime");
                    if (TextUtils.isEmpty(string)) {
                        RecorderLog.LJFF("HWVideoEncoder", new IllegalStateException("Mine type must not empty!"));
                    }
                    try {
                        RecorderLog.LIZ("HWVideoEncoder", "before createEncoderByType");
                        c1800030wpi.LIZJ = MediaCodec.createEncoderByType(string);
                        RecorderLog.LIZ("HWVideoEncoder", "after createEncoderByType");
                        try {
                            c1800030wpi.LIZJ.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                            if (c1800030wpi.LJ != null && (interfaceC1800160wpv = ((C1800080wpn) c1800030wpi.LJ).LIZ.LJIIIZ) != null && (iEncoder = (unityRecorderV2 = (UnityRecorderV2) interfaceC1800160wpv).LJIIIIZZ) != null) {
                                unityRecorderV2.LIZIZ.LIZIZ(iEncoder.createInputSurface());
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("configure() called:");
                            sb3.append(c1800030wpi.LIZJ.getCodecInfo().getName());
                            sb3.append(", mediaFormat:");
                            sb3.append(c1800030wpi.LIZJ.getOutputFormat());
                            RecorderLog.LIZ("HWVideoEncoder", StringBuilderCache.release(sb3));
                            try {
                                c1800030wpi.LIZJ.start();
                                RecorderLog.LIZ("HWVideoEncoder", "startEncoder() called: mEncoder.start end");
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.gre3.cod1.HarewareVideoEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(" encoder start err:");
                                sb4.append(e2.getMessage());
                                RecorderLog.LIZIZ("HWVideoEncoder", StringBuilderCache.release(sb4));
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.gre3.cod1.HarewareVideoEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            RecorderLog.LIZIZ("HWVideoEncoder", "Mediacodec configure err.");
                        }
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.gre3.cod1.HarewareVideoEncoder", "onStartEncoder", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        RecorderLog.LIZIZ("HWVideoEncoder", "Mediacodec createEncoderByType err.");
                    }
                }
                if (c1800030wpi.LJ == null) {
                    return;
                }
                c1800030wpi.LJ.getClass();
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "HarewareVideoEncoder_start_mHandler");
        this.LIZIZ = (HandlerC1800010wpg) transmitHandler;
        sendEmptyMessage(1);
        this.LJIIIZ = new AtomicInteger(0);
    }

    public final synchronized int LIZJ() {
        int i = 0;
        if (this.LIZ == null) {
            RecorderLog.LJI("HWVideoEncoder", "Encoder is not start");
            return 0;
        }
        sendEmptyMessage(3);
        this.LIZ.quitSafely();
        this.LIZ = null;
        this.LIZIZ = null;
        if (this.LJI > 0) {
            long j = this.LJFF;
            if (j != 0) {
                i = (int) ((((j * 1000) * 1000) * 1000) / this.LJI);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Average fps = ");
        sb.append(i);
        RecorderLog.LJ("HWVideoEncoder", StringBuilderCache.release(sb));
        return i;
    }

    public final void LIZ(boolean z) {
        int iDequeueOutputBuffer;
        if (z) {
            try {
                this.LIZJ.signalEndOfInputStream();
                RecorderLog.LIZ("HWVideoEncoder", "signalEOF");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gre3.cod1.HarewareVideoEncoder", "onHandleFrame", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("drainEncoderData Encoder.signalEndOfInputStream err:");
                sb.append(e.getMessage());
                RecorderLog.LIZIZ("HWVideoEncoder", StringBuilderCache.release(sb));
                C1784450wQa.LIZ().LIZIZ(0, 2700, -1L, null);
                return;
            }
        }
        while (true) {
            if (RecorderLog.LIZJ()) {
                C1784440wQZ.LIZIZ("video dequeueOutputBuffer");
            }
            MediaCodec.BufferInfo bufferInfo = this.LIZLLL;
            bufferInfo.set(0, 0, 0L, 0);
            boolean z2 = false;
            try {
                iDequeueOutputBuffer = this.LIZJ.dequeueOutputBuffer(bufferInfo, 1000L);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.gre3.cod1.HarewareVideoEncoder", "drainEncoderData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Encoder.dequeueOutputBuffer err:");
                sb2.append(e2.getMessage());
                RecorderLog.LIZIZ("HWVideoEncoder", StringBuilderCache.release(sb2));
                z2 = false;
                C1784450wQa.LIZ().LIZJ(0, 2710, bufferInfo.presentationTimeUs, e2.getMessage());
                iDequeueOutputBuffer = 0;
            }
            if (RecorderLog.LIZJ()) {
                C1784440wQZ.LIZJ("video dequeueOutputBuffer");
            }
            if (iDequeueOutputBuffer == -1) {
                if (RecorderLog.LIZJ()) {
                    RecorderLog.LIZ("HWVideoEncoder", "drainEncoderData no output available");
                    return;
                }
                return;
            }
            if (iDequeueOutputBuffer == -2) {
                try {
                    MediaFormat outputFormat = this.LIZJ.getOutputFormat();
                    if (RecorderLog.LIZJ()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("drainEncoderData Output Format changed with mediaFormat:");
                        sb3.append(this.LIZJ.getOutputFormat());
                        RecorderLog.LIZ("HWVideoEncoder", StringBuilderCache.release(sb3));
                    }
                    if (this.LJ != null) {
                        C1800080wpn c1800080wpn = (C1800080wpn) this.LJ;
                        c1800080wpn.LIZ.LIZJ = outputFormat;
                        synchronized (c1800080wpn.LIZ) {
                            c1800080wpn.LIZ.LJIILIIL();
                        }
                    } else {
                        continue;
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.gre3.cod1.HarewareVideoEncoder", "drainEncoderData", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("drainEncoderData Encoder.getOutputFormat err");
                    sb4.append(e3.getMessage());
                    RecorderLog.LIZIZ("HWVideoEncoder", StringBuilderCache.release(sb4));
                }
            } else if (iDequeueOutputBuffer < 0) {
                RecorderLog.LJ("HWVideoEncoder", "drainEncoderData unexpected result from encoder.dequeueOutputBuffer: " + iDequeueOutputBuffer);
            } else {
                long j = bufferInfo.presentationTimeUs;
                if ((bufferInfo.flags & 1) != 0) {
                    this.LJII = j;
                }
                long j2 = this.LJII;
                if (j2 != -1) {
                    long j3 = GRecorderSDK.customKeyFrameIntervalUs;
                    if (j3 > 0 && j - j2 > j3) {
                        this.LJII = j;
                        Message messageObtain = Message.obtain(this.LIZIZ, 4);
                        if (messageObtain.getTarget() != null) {
                            messageObtain.sendToTarget();
                        }
                    }
                }
                try {
                    ByteBuffer outputBuffer = this.LIZJ.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer == null) {
                        break;
                    }
                    if ((bufferInfo.flags & 2) != 0) {
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("HWVideoEncoder", "drainEncoderData ignoring BUFFER_FLAG_CODEC_CONFIG");
                        }
                        bufferInfo.size = z2 ? 1 : 0;
                    }
                    if (bufferInfo.size != 0) {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        if (this.LJ != null) {
                            C1800080wpn c1800080wpn2 = (C1800080wpn) this.LJ;
                            if (RecorderLog.LIZJ()) {
                                c1800080wpn2.getClass();
                                RecorderLog.LIZ("UnityMediaCodecEncoder", "onDataAvailable(video)");
                            }
                            if (!c1800080wpn2.LIZ.LJ) {
                                if (RecorderLog.LIZJ()) {
                                    RecorderLog.LJ("UnityMediaCodecEncoder", "Consumer not start, save it first, type is video");
                                }
                                UnityMediaCodecEncoder unityMediaCodecEncoder = c1800080wpn2.LIZ;
                                unityMediaCodecEncoder.getClass();
                                byte[] bArr = new byte[outputBuffer.remaining()];
                                outputBuffer.get(bArr);
                                MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
                                bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
                                ((ConcurrentLinkedQueue) unityMediaCodecEncoder.LJII).add(new Pair(ByteBuffer.wrap(bArr), bufferInfo2));
                            } else {
                                UnityMediaCodecEncoder unityMediaCodecEncoder2 = c1800080wpn2.LIZ;
                                if (((CopyOnWriteArrayList) unityMediaCodecEncoder2.LJIIJ).isEmpty()) {
                                    RecorderLog.LIZIZ("UnityMediaCodecEncoder", "video comsumer list empty.");
                                    C1784450wQa.LIZ().LIZLLL(z2 ? 1 : 0, 13100, bufferInfo.presentationTimeUs);
                                } else {
                                    Iterator it = ((CopyOnWriteArrayList) unityMediaCodecEncoder2.LJIIJ).iterator();
                                    while (it.hasNext()) {
                                        ((IConsumer) it.next()).LJ(outputBuffer, bufferInfo);
                                    }
                                }
                            }
                        } else {
                            RecorderLog.LIZIZ("HWVideoEncoder", "comsumer listener null!");
                            C1784450wQa c1784450wQaLIZ = C1784450wQa.LIZ();
                            long j4 = bufferInfo.presentationTimeUs;
                            z2 = z2 ? 1 : 0;
                            c1784450wQaLIZ.LIZJ(z2 ? 1 : 0, 2730, j4, null);
                        }
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("HWVideoEncoder", "drainEncoderData consumer end with BufferInfo: offset=" + bufferInfo.offset + ", size=" + bufferInfo.size + ",pts(us)=" + bufferInfo.presentationTimeUs);
                        }
                        this.LJFF++;
                        this.LJI = bufferInfo.presentationTimeUs * 1000;
                    }
                    try {
                        this.LIZJ.releaseOutputBuffer(iDequeueOutputBuffer, z2);
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.gre3.cod1.HarewareVideoEncoder", "drainEncoderData", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        if (RecorderLog.LIZJ()) {
                            RecorderLog.LIZ("HWVideoEncoder", "Encoder.releaseOutputBuffer err:" + e4.getMessage());
                        }
                        C1784450wQa.LIZ().LIZJ(0, 2740, bufferInfo.presentationTimeUs, e4.getMessage());
                    }
                    if ((bufferInfo.flags & 4) != 0) {
                        RecorderLog.LJ("HWVideoEncoder", "drainEncoderData reached end of stream unexpectedly");
                        return;
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.gre3.cod1.HarewareVideoEncoder", "drainEncoderData", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                    if (RecorderLog.LIZJ()) {
                        RecorderLog.LIZ("HWVideoEncoder", "drainEncoderData Encoder.getOutputBuffer err:" + e5.getMessage());
                    }
                    C1784450wQa.LIZ().LIZJ(z2 ? 1 : 0, 2720, bufferInfo.presentationTimeUs, null);
                }
            }
        }
        RecorderLog.LJFF("HWVideoEncoder", new RuntimeException("encoderOutputBuffer " + iDequeueOutputBuffer + " was null"));
    }

    public C1800030wpi(VideoConfig videoConfig, C1800080wpn c1800080wpn) {
        this.LJ = c1800080wpn;
        this.LJIIIIZZ = videoConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoConfig:");
        sb.append(videoConfig);
        RecorderLog.LJ("HWVideoEncoder", StringBuilderCache.release(sb));
    }
}
