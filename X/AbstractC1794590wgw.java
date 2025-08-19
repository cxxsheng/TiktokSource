package X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1794590wgw {
    public final String LIZ;
    public MediaCodec LIZIZ;
    public AbstractC1794630wh0 LIZJ;
    public final C1794560wgt LIZLLL = new MediaCodec.Callback() { // from class: X.0wgt
        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            getClass();
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            C1794610wgy c1794610wgy = (C1794610wgy) this.LIZ.LIZJ;
            c1794610wgy.getClass();
            BdpLogger.e("tma_ScreenRecorderManager", "VideoEncoder ran into an error! ", codecException);
            Message.obtain(c1794610wgy.LIZ.LJIILIIL, 2, codecException).sendToTarget();
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            MediaFormat mediaFormat2;
            C1794610wgy c1794610wgy = (C1794610wgy) this.LIZ.LIZJ;
            C1794550wgs c1794550wgs = c1794610wgy.LIZ;
            if (c1794550wgs.LJII < 0 && !c1794550wgs.LJIIIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Video output format changed.\n New format: ");
                sb.append(mediaFormat.toString());
                BdpLogger.i("tma_ScreenRecorderManager", StringBuilderCache.release(sb));
                c1794550wgs.LJI = mediaFormat;
                C1794550wgs c1794550wgs2 = c1794610wgy.LIZ;
                if (!c1794550wgs2.LJIIIZ && (mediaFormat2 = c1794550wgs2.LJI) != null) {
                    c1794550wgs2.LJII = c1794550wgs2.LJIIIIZZ.addTrack(mediaFormat2);
                    c1794550wgs2.LJIIIIZZ.start();
                    c1794550wgs2.LJIIIZ = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Started media muxer, videoIndex=");
                    sb2.append(c1794550wgs2.LJII);
                    BdpLogger.i("tma_ScreenRecorderManager", StringBuilderCache.release(sb2));
                    if (!c1794550wgs2.LJIILJJIL.isEmpty()) {
                        BdpLogger.i("tma_ScreenRecorderManager", "Mux pending video output buffers...");
                        while (true) {
                            MediaCodec.BufferInfo bufferInfoPoll = c1794550wgs2.LJIILL.poll();
                            if (bufferInfoPoll != null) {
                                c1794550wgs2.LIZ(c1794550wgs2.LJIILJJIL.poll().intValue(), bufferInfoPoll);
                            } else {
                                BdpLogger.i("tma_ScreenRecorderManager", "Mux pending video output buffers done.");
                                return;
                            }
                        }
                    }
                }
            } else {
                throw new IllegalStateException("output format already changed!");
            }
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i, MediaCodec.BufferInfo bufferInfo) {
            C1794610wgy c1794610wgy = (C1794610wgy) this.LIZ.LIZJ;
            c1794610wgy.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoEncoder output buffer available: index=");
            sb.append(i);
            BdpLogger.i("tma_ScreenRecorderManager", StringBuilderCache.release(sb));
            try {
                c1794610wgy.LIZ.LIZ(i, bufferInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.ScreenRecorderManager$2", "ooutbufava", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("tma_ScreenRecorderManager", "Muxer encountered an error! ", e);
                Message.obtain(c1794610wgy.LIZ.LJIILIIL, 2, e).sendToTarget();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wgt] */
    public AbstractC1794590wgw(String str) {
        this.LIZ = str;
    }
}
