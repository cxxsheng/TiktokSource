package com.benchmark.mediacodec;

import X.C1783920wPj;
import X.C1784050wPw;
import X.C1784080wPz;
import X.C1787310wVC;
import X.C1787330wVE;
import X.InterfaceC1787360wVH;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import com.benchmark.mediacodec.TEMediaCodecEncoder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes30.dex */
public abstract class TEMediaCodecEncoder {
    public TEMediaCodecEncodeSettings LIZ;
    public MediaCodec LIZIZ;
    public MediaFormat LIZJ;
    public Surface LIZLLL;
    public InterfaceC1787360wVH LJ;
    public PthreadHandlerThreadV2 LJFF;
    public TransmitHandler LJI;
    public int LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIILJJIL;
    public int LJIILL;
    public byte[] LJIJ;
    public int LJIIJ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public long LJIILIIL = -1;
    public final LinkedBlockingQueue<Long> LJIILLIIL = new LinkedBlockingQueue<>();
    public volatile EncoderStatus LJIIZILJ = EncoderStatus.UNSET;

    public enum EncoderStatus {
        UNSET,
        INITED,
        STARTED,
        STOPPED,
        RELEASED
    }

    public abstract void LIZ();

    public abstract int LIZJ(C1787310wVC c1787310wVC);

    public void LJIIIIZZ() {
        LJII();
    }

    public TEMediaCodecEncoder() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TECodecEncoder");
        this.LJFF = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(this.LJFF.getLooper(), new Handler.Callback(this) { // from class: X.0wV7
            public final WeakReference<TEMediaCodecEncoder> a;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    return LIZ(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.a = new WeakReference<>(this);
            }

            /* JADX WARN: Removed duplicated region for block: B:32:0x013f A[Catch: Exception -> 0x01a0, TryCatch #0 {Exception -> 0x01a0, blocks: (B:17:0x0040, B:19:0x0046, B:20:0x005a, B:22:0x00ca, B:23:0x00cf, B:25:0x00dc, B:27:0x00fc, B:29:0x0116, B:30:0x0124, B:32:0x013f, B:33:0x014a, B:35:0x0174, B:36:0x017c, B:37:0x0181, B:38:0x019a, B:26:0x00e2), top: B:44:0x0040 }] */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0174 A[Catch: Exception -> 0x01a0, TryCatch #0 {Exception -> 0x01a0, blocks: (B:17:0x0040, B:19:0x0046, B:20:0x005a, B:22:0x00ca, B:23:0x00cf, B:25:0x00dc, B:27:0x00fc, B:29:0x0116, B:30:0x0124, B:32:0x013f, B:33:0x014a, B:35:0x0174, B:36:0x017c, B:37:0x0181, B:38:0x019a, B:26:0x00e2), top: B:44:0x0040 }] */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0181 A[Catch: Exception -> 0x01a0, TryCatch #0 {Exception -> 0x01a0, blocks: (B:17:0x0040, B:19:0x0046, B:20:0x005a, B:22:0x00ca, B:23:0x00cf, B:25:0x00dc, B:27:0x00fc, B:29:0x0116, B:30:0x0124, B:32:0x013f, B:33:0x014a, B:35:0x0174, B:36:0x017c, B:37:0x0181, B:38:0x019a, B:26:0x00e2), top: B:44:0x0040 }] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.os.Message r16) {
                /*
                    Method dump skipped, instructions count: 427
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1787260wV7.LIZ(android.os.Message):boolean");
            }
        });
        QmiHandler.setName2(transmitHandler, "TEMediaCodecEncoder_<init>_mEncodeHandler");
        this.LJI = transmitHandler;
    }

    public final int LJI() {
        if (this.LJIIZILJ != EncoderStatus.INITED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start encode with invalid status. Current status: ");
            sb.append(this.LJIIZILJ);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return -607;
        }
        C1784050wPw.LIZJ("BXMediaCodecEncoder");
        this.LIZIZ.start();
        this.LJIIZILJ = EncoderStatus.STARTED;
        return 0;
    }

    public final void LJII() {
        if (this.LJIIZILJ != EncoderStatus.STARTED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start encode with invalid status. Current status: ");
            sb.append(this.LJIIZILJ);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return;
        }
        C1784050wPw.LIZJ("BXMediaCodecEncoder");
        this.LJIIZILJ = EncoderStatus.STOPPED;
        MediaCodec mediaCodec = this.LIZIZ;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
    }

    public final void LJFF() {
        if (this.LJIIZILJ != EncoderStatus.UNSET && this.LJIIZILJ != EncoderStatus.RELEASED) {
            C1784050wPw.LIZJ("BXMediaCodecEncoder");
            if (this.LJIIZILJ != EncoderStatus.STOPPED) {
                LJIIIIZZ();
            }
            Surface surface = this.LIZLLL;
            if (surface != null) {
                surface.release();
                this.LIZLLL = null;
            }
            MediaCodec mediaCodec = this.LIZIZ;
            if (mediaCodec != null) {
                mediaCodec.release();
            }
            this.LIZ = null;
            this.LIZIZ = null;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start encode with invalid status. Current status: ");
        sb.append(this.LJIIZILJ);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZIZ("BXMediaCodecEncoder");
    }

    public final int LIZIZ() throws IOException {
        MediaCodecInfo mediaCodecInfo;
        if (this.LJIIZILJ != EncoderStatus.UNSET) {
            return -607;
        }
        String mimeType = this.LIZ.getMimeType();
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        if (codecInfos != null && codecInfos.length != 0) {
            int length = codecInfos.length;
            loop0: for (int i = 0; i < length; i++) {
                mediaCodecInfo = codecInfos[i];
                mediaCodecInfo.getName();
                C1784050wPw.LIZJ("codec info name: ");
                if (mediaCodecInfo.isEncoder()) {
                    String name = mediaCodecInfo.getName();
                    if (!name.startsWith("OMX.google.") && !name.startsWith("OMX.Nvidia.") && !name.equals("OMX.TI.DUCATI1.VIDEO.H264E")) {
                        for (String str : mediaCodecInfo.getSupportedTypes()) {
                            C1784050wPw.LIZJ("codec name: ");
                            if (str.equalsIgnoreCase(mimeType)) {
                                break loop0;
                            }
                        }
                    }
                }
            }
            mediaCodecInfo = null;
        } else {
            mediaCodecInfo = null;
        }
        if (mediaCodecInfo == null) {
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return -600;
        }
        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(this.LIZ.getMimeType());
        if (capabilitiesForType.colorFormats != null) {
            for (int i2 = 0; i2 < capabilitiesForType.colorFormats.length; i2++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("support color format: ");
                sb.append(capabilitiesForType.colorFormats[i2]);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZ("BXMediaCodecEncoder");
                if (capabilitiesForType.colorFormats[i2] == this.LIZ.getInputColorFormat()) {
                    try {
                        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.LIZ.getMimeType());
                        this.LIZIZ = mediaCodecCreateEncoderByType;
                        String name2 = mediaCodecCreateEncoderByType.getCodecInfo().getName();
                        if (!name2.equals(mediaCodecInfo.getName())) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Don't find proper codec, find: ");
                            sb2.append(name2);
                            sb2.append("; require: ");
                            sb2.append(mediaCodecInfo.getName());
                            StringBuilderCache.release(sb2);
                            C1784050wPw.LJ("BXMediaCodecEncoder");
                            if (!name2.startsWith("OMX.google.")) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("Update codec: ");
                                sb3.append(name2);
                                StringBuilderCache.release(sb3);
                                C1784050wPw.LJ("BXMediaCodecEncoder");
                                return 0;
                            }
                            return -601;
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Create codec: ");
                        sb4.append(name2);
                        StringBuilderCache.release(sb4);
                        C1784050wPw.LIZJ("BXMediaCodecEncoder");
                        return 0;
                    } catch (Exception e) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("createByCodecName throw exception: ");
                        sb5.append(e.toString());
                        StringBuilderCache.release(sb5);
                        C1784050wPw.LIZIZ("BXMediaCodecEncoder");
                        return -600;
                    }
                }
            }
        }
        return -600;
    }

    public final int LIZLLL(C1787310wVC c1787310wVC) throws TEMediaCodecException {
        int iLIZJ;
        if (this.LJIIZILJ != EncoderStatus.STARTED) {
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return -607;
        }
        if (this.LJ == null) {
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return -606;
        }
        if (!c1787310wVC.LIZ() && !c1787310wVC.LJI) {
            c1787310wVC.toString();
            C1784050wPw.LIZIZ("BXMediaCodecEncoder");
            return -100;
        }
        int i = this.LJIILJJIL;
        if (i > 0 && i == this.LJII + 1) {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.LIZIZ.setParameters(bundle);
            this.LJIILJJIL = 0;
        }
        if (this.LJIILL > 0 && this.LJII + 1 == 26) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("video-bitrate", this.LJIILL);
            this.LIZIZ.setParameters(bundle2);
            this.LJIILL = 0;
        }
        try {
            if (this.LIZ.useSurfaceInput()) {
                iLIZJ = LJ(c1787310wVC);
            } else {
                iLIZJ = LIZJ(c1787310wVC);
            }
            if (c1787310wVC.LIZLLL == 0) {
                this.LJIILIIL = System.currentTimeMillis();
            }
            if (iLIZJ == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encode... ");
                sb.append(c1787310wVC);
                sb.append(" index: ");
                sb.append(this.LJII);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZJ("BXMediaCodecEncoder");
                this.LJII++;
                this.LJIILLIIL.offer(Long.valueOf(c1787310wVC.LIZLLL));
                if (c1787310wVC.LJI) {
                    this.LJIIIZ = true;
                }
            }
            return iLIZJ;
        } catch (Exception e) {
            throw new TEMediaCodecException(e);
        }
    }

    public final int LJ(C1787310wVC c1787310wVC) {
        if (this.LJIIZILJ != EncoderStatus.STARTED) {
            return -607;
        }
        int i = 0;
        if (c1787310wVC.LIZ()) {
            C1787330wVE c1787330wVE = (C1787330wVE) this.LJ;
            if (c1787330wVE.LIZJ.c.mSettings.useSurfaceInput()) {
                GLES20.glViewport(0, 0, c1787330wVE.LIZ, c1787330wVE.LIZIZ);
                C1784080wPz c1784080wPz = c1787330wVE.LIZJ.c.yuvTextureDrawer;
                if (c1784080wPz.LJIIJ > 0 && c1784080wPz.LJIIJJI > 0) {
                    GLES20.glUseProgram(c1784080wPz.LIZJ);
                    GLES20.glEnableVertexAttribArray(c1784080wPz.LIZLLL);
                    GLES20.glEnableVertexAttribArray(c1784080wPz.LJ);
                    GLES20.glBindBuffer(34962, c1784080wPz.LJFF[0]);
                    GLES20.glVertexAttribPointer(c1784080wPz.LIZLLL, 3, 5126, false, 12, 0);
                    i = 0;
                    GLES20.glVertexAttribPointer(c1784080wPz.LJ, 3, 5126, false, 12, 48);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, c1784080wPz.LJIIIZ[0]);
                    GLES20.glTexImage2D(3553, 0, 6409, c1784080wPz.LJIIJ, c1784080wPz.LJIIJJI, 0, 6409, 5121, c1784080wPz.LJIIL);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, c1784080wPz.LJIIIZ[1]);
                    GLES20.glTexImage2D(3553, 0, 6409, c1784080wPz.LJIIJ / 2, c1784080wPz.LJIIJJI / 2, 0, 6409, 5121, c1784080wPz.LJIILIIL);
                    GLES20.glActiveTexture(33986);
                    GLES20.glBindTexture(3553, c1784080wPz.LJIIIZ[2]);
                    GLES20.glTexImage2D(3553, 0, 6409, c1784080wPz.LJIIJ / 2, c1784080wPz.LJIIJJI / 2, 0, 6409, 5121, c1784080wPz.LJIILJJIL);
                    GLES20.glUniform1i(c1784080wPz.LJI, 0);
                    GLES20.glUniform1i(c1784080wPz.LJII, 1);
                    GLES20.glUniform1i(c1784080wPz.LJIIIIZZ, 2);
                    GLES20.glDrawArrays(5, 0, C1784080wPz.LJIJ);
                    GLES20.glDisableVertexAttribArray(c1784080wPz.LIZLLL);
                    GLES20.glDisableVertexAttribArray(c1784080wPz.LJ);
                }
                GLES20.glFinish();
                C1783920wPj c1783920wPj = c1787330wVE.LIZJ.b;
                EGLExt.eglPresentationTimeANDROID(c1783920wPj.LIZJ, c1783920wPj.LIZLLL, c1787310wVC.LIZLLL * 1000);
                C1783920wPj.LIZ("eglPresentationTimeANDROID");
                C1783920wPj c1783920wPj2 = c1787330wVE.LIZJ.b;
                EGL14.eglSwapBuffers(c1783920wPj2.LIZJ, c1783920wPj2.LIZLLL);
            }
        }
        if (c1787310wVC.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("signal end of stream...  pts: ");
            sb.append(c1787310wVC.LIZLLL);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZJ("BXMediaCodecEncoder");
            this.LIZIZ.signalEndOfInputStream();
        }
        return i;
    }
}
