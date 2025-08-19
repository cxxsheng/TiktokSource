package X;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0wgx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1794600wgx {
    public final String LIZ;
    public MediaCodec LIZIZ;
    public AbstractC1794640wh1 LIZJ;
    public final C1794570wgu LIZLLL = new MediaCodec.Callback() { // from class: X.0wgu
        @Override // android.media.MediaCodec.Callback
        public final void onInputBufferAvailable(MediaCodec mediaCodec, int i) {
            getClass();
        }

        @Override // android.media.MediaCodec.Callback
        public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            C1794620wgz c1794620wgz = (C1794620wgz) this.LIZ.LIZJ;
            c1794620wgz.getClass();
            AppBrandLogger.e("tmg_ScreenRecorderManager", "VideoEncoder ran into an error! ", codecException);
            Message.obtain(c1794620wgz.LIZ.LJIILJJIL, 2, codecException).sendToTarget();
        }

        @Override // android.media.MediaCodec.Callback
        public final void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            MediaFormat mediaFormat2;
            C1794620wgz c1794620wgz = (C1794620wgz) this.LIZ.LIZJ;
            C1794540wgr c1794540wgr = c1794620wgz.LIZ;
            if (c1794540wgr.LJII < 0 && !c1794540wgr.LJIIIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Video output format changed.\n New format: ");
                sb.append(mediaFormat.toString());
                AppBrandLogger.i("tmg_ScreenRecorderManager", StringBuilderCache.release(sb));
                c1794540wgr.LJI = mediaFormat;
                C1794540wgr c1794540wgr2 = c1794620wgz.LIZ;
                if (!c1794540wgr2.LJIIIZ && (mediaFormat2 = c1794540wgr2.LJI) != null) {
                    c1794540wgr2.LJII = c1794540wgr2.LJIIIIZZ.addTrack(mediaFormat2);
                    c1794540wgr2.LJIIIIZZ.start();
                    c1794540wgr2.LJIIIZ = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Started media muxer, videoIndex=");
                    sb2.append(c1794540wgr2.LJII);
                    AppBrandLogger.i("tmg_ScreenRecorderManager", StringBuilderCache.release(sb2));
                    if (!c1794540wgr2.LJIILL.isEmpty()) {
                        AppBrandLogger.i("tmg_ScreenRecorderManager", "Mux pending video output buffers...");
                        while (true) {
                            MediaCodec.BufferInfo bufferInfoPoll = c1794540wgr2.LJIILLIIL.poll();
                            if (bufferInfoPoll != null) {
                                c1794540wgr2.LIZ(c1794540wgr2.LJIILL.poll().intValue(), bufferInfoPoll);
                            } else {
                                AppBrandLogger.i("tmg_ScreenRecorderManager", "Mux pending video output buffers done.");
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
            C1794620wgz c1794620wgz = (C1794620wgz) this.LIZ.LIZJ;
            c1794620wgz.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoEncoder output buffer available: index=");
            sb.append(i);
            AppBrandLogger.i("tmg_ScreenRecorderManager", StringBuilderCache.release(sb));
            try {
                c1794620wgz.LIZ.LIZ(i, bufferInfo);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.scr3.ScreenRecorderManager$2", "ooutbufava", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e("tmg_ScreenRecorderManager", "Muxer encountered an error! ", e);
                Message.obtain(c1794620wgz.LIZ.LJIILJJIL, 2, e).sendToTarget();
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0wgu] */
    public AbstractC1794600wgx(String str) {
        this.LIZ = str;
    }
}
