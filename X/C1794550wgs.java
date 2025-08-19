package X;

import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.projection.MediaProjection;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wgs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794550wgs {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public MediaProjection LJ;
    public C1794490wgm LJFF;
    public MediaFormat LJI;
    public MediaMuxer LJIIIIZZ;
    public boolean LJIIIZ;
    public VirtualDisplay LJIIJJI;
    public HandlerC1794580wgv LJIILIIL;
    public long LJIILLIIL;
    public int LJII = -1;
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public final C1794510wgo LJIIL = new MediaProjection.Callback() { // from class: X.0wgo
        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            this.LIZ.LIZJ();
        }
    };
    public final LinkedList<Integer> LJIILJJIL = new LinkedList<>();
    public final LinkedList<MediaCodec.BufferInfo> LJIILL = new LinkedList<>();

    public final boolean LIZJ() {
        if (!this.LJIIJ.get()) {
            LJ();
            return true;
        }
        QmiHandler.sendMessageAtFrontOfQueue2(this.LJIILIIL, Message.obtain(this.LJIILIIL, 1, 0, 0));
        return false;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (this.LJ != null) {
            BdpLogger.e("tma_ScreenRecorderManager", "release() not called!");
            LJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1794550wgs.LIZLLL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r12 = this;
            android.media.projection.MediaProjection r1 = r12.LJ
            if (r1 == 0) goto L9
            X.0wgo r0 = r12.LJIIL
            r1.unregisterCallback(r0)
        L9:
            android.hardware.display.VirtualDisplay r8 = r12.LJIIJJI
            r3 = 2036845568(0x7967cc00, float:7.5222387E34)
            java.lang.String r2 = "()V"
            r1 = 0
            r0 = 0
            if (r8 == 0) goto L4a
            r5 = 102103(0x18ed7, float:1.43077E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lac
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lac
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r1, r2)
            r11.setHashTokenValue(r3)
            r11.psm = r1
            r5 = 102103(0x18ed7, float:1.43077E-40)
            java.lang.String r6 = "android/hardware/display/VirtualDisplay"
            java.lang.String r7 = "release"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r4 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r4 = r4.isIntercept()
            if (r4 == 0) goto Lac
        L48:
            r12.LJIIJJI = r0
        L4a:
            r12.LJI = r0
            r4 = -1
            r12.LJII = r4
            r12.LJIIIZ = r1
            X.0wgm r5 = r12.LJFF
            if (r5 == 0) goto L69
            android.view.Surface r4 = r5.LJFF
            if (r4 == 0) goto L5e
            r4.release()
            r5.LJFF = r0
        L5e:
            android.media.MediaCodec r4 = r5.LIZIZ
            if (r4 == 0) goto L67
            r4.release()
            r5.LIZIZ = r0
        L67:
            r12.LJFF = r0
        L69:
            android.media.projection.MediaProjection r8 = r12.LJ
            if (r8 == 0) goto La3
            r5 = 102102(0x18ed6, float:1.43075E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto La8
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto La8
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r1, r2)
            r11.setHashTokenValue(r3)
            r11.psm = r1
            r5 = 102102(0x18ed6, float:1.43075E-40)
            java.lang.String r6 = "android/media/projection/MediaProjection"
            java.lang.String r7 = "stop"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r1 = r1.isIntercept()
            if (r1 == 0) goto La8
        La1:
            r12.LJ = r0
        La3:
            android.media.MediaMuxer r1 = r12.LJIIIIZZ
            if (r1 == 0) goto Lca
            goto Lb0
        La8:
            r8.stop()
            goto La1
        Lac:
            r8.release()
            goto L48
        Lb0:
            r1.stop()     // Catch: java.lang.Exception -> Lb9
            android.media.MediaMuxer r1 = r12.LJIIIIZZ     // Catch: java.lang.Exception -> Lb9
            r1.release()     // Catch: java.lang.Exception -> Lb9
            goto Lc8
        Lb9:
            r5 = move-exception
            java.lang.String r4 = "c.b.bd.ap.m.se.fee2.scr3.scr19"
            java.lang.String r3 = "rel"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)
            com.bytedance.bdp.appbase.base.log.BdpLogger.printStacktrace(r5)
        Lc8:
            r12.LJIIIIZZ = r0
        Lca:
            X.0wgv r1 = r12.LJIILIIL
            if (r1 == 0) goto Ld3
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r1, r0)
            r12.LJIILIIL = r0
        Ld3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1794550wgs.LJ():void");
    }

    public final void LIZIZ() throws IOException {
        MediaCodec mediaCodecCreateEncoderByType;
        String str;
        int i;
        C1794610wgy c1794610wgy = new C1794610wgy(this);
        C1794490wgm c1794490wgm = this.LJFF;
        if (c1794490wgm.LIZIZ == null) {
            c1794490wgm.LIZJ = c1794610wgy;
            if (Looper.myLooper() != null && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                if (c1794490wgm.LIZIZ == null) {
                    C1794480wgl c1794480wgl = c1794490wgm.LJ;
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(c1794480wgl.LJ, c1794480wgl.LIZ, c1794480wgl.LIZIZ);
                    mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", c1794480wgl.LIZJ);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = c1794480wgl.LJFF;
                    if (codecProfileLevel != null && (i = codecProfileLevel.profile) != 0 && codecProfileLevel.level != 0) {
                        mediaFormatCreateVideoFormat.setInteger("profile", i);
                        mediaFormatCreateVideoFormat.setInteger("level", c1794480wgl.LJFF.level);
                    }
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Create media format: ");
                        sb.append(mediaFormatCreateVideoFormat);
                        BdpLogger.d("tma_BaseEncoder", StringBuilderCache.release(sb));
                    }
                    String string = mediaFormatCreateVideoFormat.getString("mime");
                    try {
                        str = c1794490wgm.LIZ;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.scr3.bas95", "cenc2", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Create MediaCodec by name '");
                        sb2.append(c1794490wgm.LIZ);
                        sb2.append("' failure!");
                        BdpLogger.w("tma_BaseEncoder", StringBuilderCache.release(sb2), e);
                    }
                    if (str != null) {
                        mediaCodecCreateEncoderByType = MediaCodec.createByCodecName(str);
                    } else {
                        mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string);
                    }
                    try {
                        if (c1794490wgm.LIZJ != null) {
                            mediaCodecCreateEncoderByType.setCallback(c1794490wgm.LIZLLL);
                        }
                        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                        c1794490wgm.LJFF = mediaCodecCreateEncoderByType.createInputSurface();
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("VideoEncoder create input surface: ");
                            sb3.append(c1794490wgm.LJFF);
                            BdpLogger.d("tma_VideoEncoder", StringBuilderCache.release(sb3));
                        }
                        mediaCodecCreateEncoderByType.start();
                        c1794490wgm.LIZIZ = mediaCodecCreateEncoderByType;
                        return;
                    } catch (MediaCodec.CodecException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.fee2.scr3.bas95", "pre2", "android/media/MediaCodec$CodecException", ProfileManager.VERSION);
                        if (DebugUtil.DEBUGLOG) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Configure codec failure!\n  with format");
                            sb4.append(mediaFormatCreateVideoFormat);
                            BdpLogger.d("tma_BaseEncoder", StringBuilderCache.release(sb4), e2);
                        }
                        throw e2;
                    }
                }
                throw new IllegalStateException("prepared!");
            }
            throw new IllegalStateException("should run in a HandlerThread");
        }
        throw new IllegalStateException("mEncoder is not null");
    }

    public final void LIZ(int i, MediaCodec.BufferInfo bufferInfo) {
        if (!this.LJIIJ.get()) {
            BdpLogger.w("tma_ScreenRecorderManager", "muxVideo: Already stopped!");
            return;
        }
        if (this.LJIIIZ && this.LJII != -1) {
            MediaCodec mediaCodec = this.LJFF.LIZIZ;
            Objects.requireNonNull(mediaCodec, "doesn't prepare()");
            LJFF(this.LJII, bufferInfo, mediaCodec.getOutputBuffer(i));
            MediaCodec mediaCodec2 = this.LJFF.LIZIZ;
            Objects.requireNonNull(mediaCodec2, "doesn't prepare()");
            mediaCodec2.releaseOutputBuffer(i, false);
            if ((bufferInfo.flags & 4) != 0) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("tma_ScreenRecorderManager", "Stop encoder and muxer, since the buffer has been marked with EOS");
                }
                this.LJII = -1;
                QmiHandler.sendMessageAtFrontOfQueue2(this.LJIILIIL, Message.obtain(this.LJIILIIL, 1, 1, 0));
                return;
            }
            return;
        }
        this.LJIILJJIL.add(Integer.valueOf(i));
        this.LJIILL.add(bufferInfo);
    }

    public final void LJFF(int i, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        boolean z;
        if ((bufferInfo.flags & 2) != 0) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_ScreenRecorderManager", "Ignoring BUFFER_FLAG_CODEC_CONFIG");
            }
            bufferInfo.size = 0;
        }
        if ((bufferInfo.flags & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (bufferInfo.size == 0 && !z) {
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("tma_ScreenRecorderManager", "info.size == 0, drop it.");
                return;
            }
            return;
        }
        long j = bufferInfo.presentationTimeUs;
        if (j != 0 && i == this.LJII) {
            long j2 = this.LJIILLIIL;
            if (j2 == 0) {
                this.LJIILLIIL = j;
                bufferInfo.presentationTimeUs = 0L;
            } else {
                bufferInfo.presentationTimeUs = j - j2;
            }
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(ThreadMethodProxy.currentThread().getId());
            sb.append("] Got buffer, track=");
            sb.append(i);
            sb.append(", info: size=");
            sb.append(bufferInfo.size);
            sb.append(", presentationTimeUs=");
            sb.append(bufferInfo.presentationTimeUs);
            BdpLogger.d("tma_ScreenRecorderManager", StringBuilderCache.release(sb));
        }
        if (byteBuffer == null) {
            return;
        }
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        this.LJIIIIZZ.writeSampleData(i, byteBuffer, bufferInfo);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Sent ");
        sb2.append(bufferInfo.size);
        sb2.append(" bytes to MediaMuxer on track ");
        sb2.append(i);
        BdpLogger.i("tma_ScreenRecorderManager", StringBuilderCache.release(sb2));
    }
}
