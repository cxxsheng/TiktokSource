package X;

import android.hardware.display.VirtualDisplay;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.projection.MediaProjection;
import android.view.Surface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.oscar.logger.LLog;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OgL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629820OgL {
    public static final /* synthetic */ int LJIIJ = 0;
    public MediaCodec LIZ;
    public Surface LIZIZ;
    public MediaMuxer LIZJ;
    public boolean LIZLLL;
    public int LJ = -1;
    public final MediaCodec.BufferInfo LJFF = new MediaCodec.BufferInfo();
    public VirtualDisplay LJI;
    public boolean LJII;
    public final MediaProjection LJIIIIZZ;
    public final String LJIIIZ;

    public static VirtualDisplay LIZ(MediaProjection mediaProjection, int i, int i2, int i3, Surface surface) {
        if (HeliosOptimize.shouldSkip(102107, mediaProjection)) {
            return mediaProjection.createVirtualDisplay("ScreenRecorder-display", i, i2, i3, 1, surface, null, null);
        }
        Object[] objArr = {"ScreenRecorder-display", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), 1, surface, null, null};
        if (HeliosOptimize.shouldSkip(102107, mediaProjection, objArr)) {
            return mediaProjection.createVirtualDisplay("ScreenRecorder-display", i, i2, i3, 1, surface, null, null);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;");
        extraInfo.setHashTokenValue(-791489780);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102107, "android/media/projection/MediaProjection", "createVirtualDisplay", mediaProjection, objArr, "android.hardware.display.VirtualDisplay", extraInfo);
        return resultPreInvoke.isIntercept() ? (VirtualDisplay) resultPreInvoke.getReturnValue() : mediaProjection.createVirtualDisplay("ScreenRecorder-display", i, i2, i3, 1, surface, null, null);
    }

    public final void LIZJ() {
        while (!this.LJII) {
            MediaCodec mediaCodec = this.LIZ;
            if (mediaCodec == null) {
                Intrinsics.throwNpe();
            }
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(this.LJFF, 10000);
            if (iDequeueOutputBuffer == -2) {
                if (!this.LIZLLL) {
                    MediaCodec mediaCodec2 = this.LIZ;
                    if (mediaCodec2 == null) {
                        Intrinsics.throwNpe();
                    }
                    MediaFormat outputFormat = mediaCodec2.getOutputFormat();
                    Intrinsics.checkExpressionValueIsNotNull(outputFormat, "encoder!!.outputFormat");
                    MediaMuxer mediaMuxer = this.LIZJ;
                    if (mediaMuxer == null) {
                        Intrinsics.throwNpe();
                    }
                    this.LJ = mediaMuxer.addTrack(outputFormat);
                    MediaMuxer mediaMuxer2 = this.LIZJ;
                    if (mediaMuxer2 == null) {
                        Intrinsics.throwNpe();
                    }
                    mediaMuxer2.start();
                    this.LIZLLL = true;
                } else {
                    "output format already changed!".toString();
                    throw new IllegalStateException("output format already changed!");
                }
            } else if (iDequeueOutputBuffer != -1 && iDequeueOutputBuffer >= 0) {
                if (this.LIZLLL) {
                    MediaCodec mediaCodec3 = this.LIZ;
                    if (mediaCodec3 == null) {
                        Intrinsics.throwNpe();
                    }
                    ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(iDequeueOutputBuffer);
                    MediaCodec.BufferInfo bufferInfo = this.LJFF;
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size != 0 && outputBuffer != null) {
                        outputBuffer.position(bufferInfo.offset);
                        MediaCodec.BufferInfo bufferInfo2 = this.LJFF;
                        outputBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                        MediaMuxer mediaMuxer3 = this.LIZJ;
                        if (mediaMuxer3 == null) {
                            Intrinsics.throwNpe();
                        }
                        mediaMuxer3.writeSampleData(this.LJ, outputBuffer, this.LJFF);
                    }
                    MediaCodec mediaCodec4 = this.LIZ;
                    if (mediaCodec4 == null) {
                        Intrinsics.throwNpe();
                    }
                    mediaCodec4.releaseOutputBuffer(iDequeueOutputBuffer, false);
                } else {
                    "MediaMuxer dose not call addTrack(format) ".toString();
                    throw new IllegalStateException("MediaMuxer dose not call addTrack(format) ");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r12 = this;
            android.media.MediaCodec r0 = r12.LIZ
            r3 = 0
            if (r0 == 0) goto L14
            r0.stop()
            android.media.MediaCodec r0 = r12.LIZ
            if (r0 != 0) goto Lf
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Lf:
            r0.release()
            r12.LIZ = r3
        L14:
            android.hardware.display.VirtualDisplay r8 = r12.LJI
            r2 = -1025442024(0xffffffffc2e0ff18, float:-112.49823)
            java.lang.String r1 = "()V"
            r0 = 0
            if (r8 == 0) goto L51
            r5 = 102103(0x18ed7, float:1.43077E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto L9d
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto L9d
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r1)
            r11.setHashTokenValue(r2)
            r11.psm = r0
            r5 = 102103(0x18ed7, float:1.43077E-40)
            java.lang.String r6 = "android/hardware/display/VirtualDisplay"
            java.lang.String r7 = "release"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r4 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r4 = r4.isIntercept()
            if (r4 == 0) goto L9d
        L51:
            android.media.projection.MediaProjection r8 = r12.LJIIIIZZ
            if (r8 == 0) goto L88
            r5 = 102102(0x18ed6, float:1.43075E-40)
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            if (r4 != 0) goto L99
            java.lang.Object[] r9 = new java.lang.Object[r0]
            boolean r4 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r4 != 0) goto L99
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            r11.<init>(r0, r1)
            r11.setHashTokenValue(r2)
            r11.psm = r0
            r5 = 102102(0x18ed6, float:1.43075E-40)
            java.lang.String r6 = "android/media/projection/MediaProjection"
            java.lang.String r7 = "stop"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L99
        L88:
            android.media.MediaMuxer r0 = r12.LIZJ
            if (r0 == 0) goto L98
            r0.stop()
            android.media.MediaMuxer r0 = r12.LIZJ
            if (r0 == 0) goto L96
            r0.release()
        L96:
            r12.LIZJ = r3
        L98:
            return
        L99:
            r8.stop()
            goto L88
        L9d:
            r8.release()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C629820OgL.LIZLLL():void");
    }

    public C629820OgL(MediaProjection mediaProjection, String str) {
        this.LJIIIIZZ = mediaProjection;
        this.LJIIIZ = str;
    }

    public final void LIZIZ(int i, int i2) throws IOException {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        Intrinsics.checkExpressionValueIsNotNull(mediaFormatCreateVideoFormat, "MediaFormat.createVideoFormat(MIME_TYPE, w, h)");
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", 256000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 24);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 10);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        this.LIZ = mediaCodecCreateEncoderByType;
        if (mediaCodecCreateEncoderByType == null) {
            Intrinsics.throwNpe();
        }
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        MediaCodec mediaCodec = this.LIZ;
        if (mediaCodec == null) {
            Intrinsics.throwNpe();
        }
        this.LIZIZ = mediaCodec.createInputSurface();
        MediaCodec mediaCodec2 = this.LIZ;
        if (mediaCodec2 == null) {
            Intrinsics.throwNpe();
        }
        mediaCodec2.start();
    }

    public final void LJ(int i, int i2, int i3) {
        VirtualDisplay virtualDisplayLIZ;
        if (i3 == 3) {
            LLog.LIZJ("ScreenRecorder", "start failed: count = 3", new Object[0]);
            return;
        }
        try {
            LIZIZ(i, i2);
            this.LIZJ = new MediaMuxer(this.LJIIIZ, 0);
            MediaProjection mediaProjection = this.LJIIIIZZ;
            if (mediaProjection != null) {
                virtualDisplayLIZ = LIZ(mediaProjection, i, i2, 1, this.LIZIZ);
            } else {
                virtualDisplayLIZ = null;
            }
            this.LJI = virtualDisplayLIZ;
            LIZJ();
        } finally {
            try {
            } finally {
            }
        }
    }
}
