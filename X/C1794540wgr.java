package X;

import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.projection.MediaProjection;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0wgr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794540wgr {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public MediaProjection LJ;
    public C1794500wgn LJFF;
    public MediaFormat LJI;
    public MediaMuxer LJIIIIZZ;
    public boolean LJIIIZ;
    public VirtualDisplay LJIIJJI;
    public HandlerThread LJIILIIL;
    public HandlerC1794530wgq LJIILJJIL;
    public long LJIIZILJ;
    public int LJII = -1;
    public final AtomicBoolean LJIIJ = new AtomicBoolean(false);
    public final C1794520wgp LJIIL = new MediaProjection.Callback() { // from class: X.0wgp
        @Override // android.media.projection.MediaProjection.Callback
        public final void onStop() {
            this.LIZ.LIZJ();
        }
    };
    public final LinkedList<Integer> LJIILL = new LinkedList<>();
    public final LinkedList<MediaCodec.BufferInfo> LJIILLIIL = new LinkedList<>();

    public final boolean LIZJ() {
        if (!this.LJIIJ.get()) {
            LJ();
            return true;
        }
        QmiHandler.sendMessageAtFrontOfQueue2(this.LJIILJJIL, Message.obtain(this.LJIILJJIL, 1, 0, 0));
        return false;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        if (this.LJ != null) {
            AppBrandLogger.e("tmg_ScreenRecorderManager", "release() not called!");
            LJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1794540wgr.LIZLLL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            r12 = this;
            android.media.projection.MediaProjection r1 = r12.LJ
            if (r1 == 0) goto L9
            X.0wgp r0 = r12.LJIIL
            r1.unregisterCallback(r0)
        L9:
            android.hardware.display.VirtualDisplay r8 = r12.LJIIJJI
            r3 = 103562595(0x62c3d63, float:3.2394704E-35)
            java.lang.String r2 = "()V"
            r1 = 0
            r0 = 0
            if (r8 == 0) goto L4a
            r5 = 102103(0x18ed7, float:1.43077E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lb5
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lb5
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
            if (r4 == 0) goto Lb5
        L48:
            r12.LJIIJJI = r0
        L4a:
            r12.LJI = r0
            r4 = -1
            r12.LJII = r4
            r12.LJIIIZ = r1
            android.os.HandlerThread r4 = r12.LJIILIIL
            if (r4 == 0) goto L5a
            r4.quitSafely()
            r12.LJIILIIL = r0
        L5a:
            X.0wgn r5 = r12.LJFF
            if (r5 == 0) goto L72
            android.view.Surface r4 = r5.LJFF
            if (r4 == 0) goto L67
            r4.release()
            r5.LJFF = r0
        L67:
            android.media.MediaCodec r4 = r5.LIZIZ
            if (r4 == 0) goto L70
            r4.release()
            r5.LIZIZ = r0
        L70:
            r12.LJFF = r0
        L72:
            android.media.projection.MediaProjection r8 = r12.LJ
            if (r8 == 0) goto Lac
            r5 = 102102(0x18ed6, float:1.43075E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto Lb1
            java.lang.Object[] r9 = new java.lang.Object[r1]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto Lb1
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
            if (r1 == 0) goto Lb1
        Laa:
            r12.LJ = r0
        Lac:
            android.media.MediaMuxer r1 = r12.LJIIIIZZ
            if (r1 == 0) goto Ldb
            goto Lb9
        Lb1:
            r8.stop()
            goto Laa
        Lb5:
            r8.release()
            goto L48
        Lb9:
            r1.stop()     // Catch: java.lang.Exception -> Lc2
            android.media.MediaMuxer r1 = r12.LJIIIIZZ     // Catch: java.lang.Exception -> Lc2
            r1.release()     // Catch: java.lang.Exception -> Lc2
            goto Ld9
        Lc2:
            r5 = move-exception
            java.lang.String r4 = "c.mi.me.m.fee2.scr3.scr19"
            java.lang.String r3 = "rel"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r2, r1)
            java.lang.StackTraceElement[] r3 = r5.getStackTrace()
            r2 = 6
            java.lang.String r1 = "tmg_ScreenRecorderManager"
            com.tt.miniapphost.AppBrandLogger.stacktrace(r2, r1, r3)
        Ld9:
            r12.LJIIIIZZ = r0
        Ldb:
            r12.LJIILJJIL = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1794540wgr.LJ():void");
    }

    public final void LIZIZ() throws IOException {
        MediaCodec mediaCodecCreateEncoderByType;
        String str;
        int i;
        C1794620wgz c1794620wgz = new C1794620wgz(this);
        C1794500wgn c1794500wgn = this.LJFF;
        if (c1794500wgn.LIZIZ == null) {
            c1794500wgn.LIZJ = c1794620wgz;
            if (Looper.myLooper() != null && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                if (c1794500wgn.LIZIZ == null) {
                    C1794470wgk c1794470wgk = c1794500wgn.LJ;
                    MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(c1794470wgk.LJ, c1794470wgk.LIZ, c1794470wgk.LIZIZ);
                    mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
                    mediaFormatCreateVideoFormat.setInteger("bitrate", c1794470wgk.LIZJ);
                    mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
                    mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = c1794470wgk.LJFF;
                    if (codecProfileLevel != null && (i = codecProfileLevel.profile) != 0 && codecProfileLevel.level != 0) {
                        mediaFormatCreateVideoFormat.setInteger("profile", i);
                        mediaFormatCreateVideoFormat.setInteger("level", c1794470wgk.LJFF.level);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Create media format: ");
                    sb.append(mediaFormatCreateVideoFormat);
                    AppBrandLogger.d("tmg_BaseEncoder", StringBuilderCache.release(sb));
                    String string = mediaFormatCreateVideoFormat.getString("mime");
                    try {
                        str = c1794500wgn.LIZ;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.scr3.bas95", "cenc2", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Create MediaCodec by name '");
                        sb2.append(c1794500wgn.LIZ);
                        sb2.append("' failure!");
                        AppBrandLogger.w("tmg_BaseEncoder", StringBuilderCache.release(sb2), e);
                    }
                    if (str != null) {
                        mediaCodecCreateEncoderByType = MediaCodec.createByCodecName(str);
                    } else {
                        mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(string);
                    }
                    try {
                        if (c1794500wgn.LIZJ != null) {
                            mediaCodecCreateEncoderByType.setCallback(c1794500wgn.LIZLLL);
                        }
                        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                        c1794500wgn.LJFF = mediaCodecCreateEncoderByType.createInputSurface();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("VideoEncoder create input surface: ");
                        sb3.append(c1794500wgn.LJFF);
                        AppBrandLogger.d("tmg_VideoEncoder", StringBuilderCache.release(sb3));
                        mediaCodecCreateEncoderByType.start();
                        c1794500wgn.LIZIZ = mediaCodecCreateEncoderByType;
                        return;
                    } catch (MediaCodec.CodecException e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.fee2.scr3.bas95", "pre2", "android/media/MediaCodec$CodecException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Configure codec failure!\n  with format");
                        sb4.append(mediaFormatCreateVideoFormat);
                        AppBrandLogger.d("tmg_BaseEncoder", StringBuilderCache.release(sb4), e2);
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
            AppBrandLogger.w("tmg_ScreenRecorderManager", "muxVideo: Already stopped!");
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
                AppBrandLogger.d("tmg_ScreenRecorderManager", "Stop encoder and muxer, since the buffer has been marked with EOS");
                this.LJII = -1;
                QmiHandler.sendMessageAtFrontOfQueue2(this.LJIILJJIL, Message.obtain(this.LJIILJJIL, 1, 1, 0));
                return;
            }
            return;
        }
        this.LJIILL.add(Integer.valueOf(i));
        this.LJIILLIIL.add(bufferInfo);
    }

    public final void LJFF(int i, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        boolean z;
        if ((bufferInfo.flags & 2) != 0) {
            AppBrandLogger.d("tmg_ScreenRecorderManager", "Ignoring BUFFER_FLAG_CODEC_CONFIG");
            bufferInfo.size = 0;
        }
        if ((bufferInfo.flags & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (bufferInfo.size == 0 && !z) {
            AppBrandLogger.d("tmg_ScreenRecorderManager", "info.size == 0, drop it.");
            return;
        }
        long j = bufferInfo.presentationTimeUs;
        if (j != 0 && i == this.LJII) {
            long j2 = this.LJIIZILJ;
            if (j2 == 0) {
                this.LJIIZILJ = j;
                bufferInfo.presentationTimeUs = 0L;
            } else {
                bufferInfo.presentationTimeUs = j - j2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("] Got buffer, track=");
        sb.append(i);
        sb.append(", info: size=");
        sb.append(bufferInfo.size);
        sb.append(", presentationTimeUs=");
        sb.append(bufferInfo.presentationTimeUs);
        AppBrandLogger.d("tmg_ScreenRecorderManager", StringBuilderCache.release(sb));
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
        AppBrandLogger.i("tmg_ScreenRecorderManager", StringBuilderCache.release(sb2));
    }
}
