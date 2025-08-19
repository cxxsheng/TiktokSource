package X;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.GLES20;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import java.nio.ByteBuffer;
import t.TimonTransmit;

/* renamed from: X.0wPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784000wPr {
    public static boolean LJIJJLI = true;
    public static String LJIL = null;
    public static String LJJ = "video/avc";
    public MediaFormat LIZ;
    public SurfaceTexture LIZLLL;
    public Surface LJ;
    public C1784010wPs LJFF;
    public ByteBuffer[] LJII;
    public MediaCodec LJIIIIZZ;
    public final PthreadHandlerThreadV2 LJIIIZ;
    public final TransmitHandler LJIIJ;
    public boolean LIZIZ = true;
    public final int[] LIZJ = new int[1];
    public final MediaCodec.BufferInfo LJI = new MediaCodec.BufferInfo();
    public final int LJIIJJI = 30;
    public int LJIIL = 0;
    public final Object LJIILIIL = new Object();
    public boolean LJIILJJIL = false;
    public final C1784020wPt LJIILL = new SurfaceTexture.OnFrameAvailableListener() { // from class: X.0wPt
        public DelegateOnFrameAvailableListener _d_p;

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
            synchronized (this.a.LJIILIIL) {
                C1784000wPr c1784000wPr = this.a;
                c1784000wPr.LJIILJJIL = true;
                c1784000wPr.LJIILIIL.notify();
            }
        }
    };
    public boolean LJIILLIIL = false;
    public final long LJIIZILJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public final long LJIJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public int LJIJI = 0;
    public int LJIJJ = 0;

    public final void LIZLLL() {
        try {
            this.LJIIIIZZ.stop();
        } catch (Exception unused) {
            C1784050wPw.LJ("BXHwDecoder");
        }
        this.LJIIIIZZ.release();
        this.LJIIIZ.quit();
        if (this.LIZIZ) {
            C1784010wPs c1784010wPs = this.LJFF;
            int i = c1784010wPs.LIZLLL;
            if (i != 0) {
                GLES20.glDeleteProgram(i);
                c1784010wPs.LIZLLL = 0;
            }
            int[] iArr = c1784010wPs.LJIIIIZZ;
            if (iArr[0] != 0) {
                GLES20.glDeleteFramebuffers(1, iArr, 0);
            }
            this.LJ.release();
            this.LIZLLL.release();
            int[] iArr2 = this.LIZJ;
            if (iArr2[0] != 0) {
                GLES20.glDeleteTextures(1, iArr2, 0);
                this.LIZJ[0] = 0;
            }
        }
        C1784050wPw.LIZJ("BXHwDecoder");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r7 = this;
            int[] r0 = r7.LIZJ
            r6 = 1
            r5 = 0
            android.opengl.GLES20.glGenTextures(r6, r0, r5)
            int r4 = android.opengl.GLES20.glGetError()
            r3 = 0
        Lc:
            if (r4 == 0) goto L47
            switch(r4) {
                case 1280: goto L38;
                case 1281: goto L3b;
                case 1282: goto L3e;
                case 1283: goto L11;
                case 1284: goto L11;
                case 1285: goto L41;
                case 1286: goto L44;
                default: goto L11;
            }
        L11:
            java.lang.String r1 = "unknown error"
        L14:
            r0 = 3
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r0 = "glGenTextures"
            r2[r5] = r0
            r2[r6] = r1
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2[r1] = r0
            java.lang.String r0 = "After tag \"%s\" glGetError %s(0x%x) "
            java.lang.String.format(r0, r2)
            java.lang.String r0 = "BXGLUtils"
            X.C1784050wPw.LIZIZ(r0)
            int r4 = android.opengl.GLES20.glGetError()
            int r3 = r3 + 1
            r0 = 4
            if (r3 >= r0) goto L47
            goto Lc
        L38:
            java.lang.String r1 = "invalid enum"
            goto L14
        L3b:
            java.lang.String r1 = "invalid value"
            goto L14
        L3e:
            java.lang.String r1 = "invalid operation"
            goto L14
        L41:
            java.lang.String r1 = "out of memory"
            goto L14
        L44:
            java.lang.String r1 = "invalid framebuffer operation"
            goto L14
        L47:
            int[] r0 = r7.LIZJ
            r0 = r0[r5]
            if (r0 > 0) goto L53
            java.lang.String r0 = "BXHwDecoder"
            X.C1784050wPw.LIZIZ(r0)
            return
        L53:
            r2 = 36197(0x8d65, float:5.0723E-41)
            android.opengl.GLES20.glBindTexture(r2, r0)
            r1 = 10241(0x2801, float:1.435E-41)
            r0 = 1175977984(0x46180000, float:9728.0)
            android.opengl.GLES20.glTexParameterf(r2, r1, r0)
            r1 = 10240(0x2800, float:1.4349E-41)
            r0 = 1175979008(0x46180400, float:9729.0)
            android.opengl.GLES20.glTexParameterf(r2, r1, r0)
            r0 = 10242(0x2802, float:1.4352E-41)
            r1 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r2, r0, r1)
            r0 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r2, r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1784000wPr.LIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0wPt] */
    public C1784000wPr(boolean z, String str, String str2) {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BXHwDecoder");
        this.LJIIIZ = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "TEHwDecoder_<init>_mHandler");
        this.LJIIJ = transmitHandler;
        LJIJJLI = z;
        LJIL = str;
        LJJ = str2;
    }

    public final int LIZJ(byte[] bArr, int i, byte[] bArr2, int i2, int i3, int i4, boolean z) {
        MediaCodecInfo mediaCodecInfo;
        this.LIZIZ = z;
        String str = LJJ;
        MediaCodecInfo[] codecInfos = new MediaCodecList(1).getCodecInfos();
        if (codecInfos != null && codecInfos.length != 0) {
            int length = codecInfos.length;
            loop0: for (int i5 = 0; i5 < length; i5++) {
                mediaCodecInfo = codecInfos[i5];
                if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                    String name = mediaCodecInfo.getName();
                    if (!name.startsWith("OMX.google.") && !name.startsWith("OMX.Nvidia.") && !name.equals("OMX.TI.DUCATI1.VIDEO.H264E")) {
                        for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                            if (str2.equalsIgnoreCase(str)) {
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MediaCodecInfo is null, ");
            sb.append(LJJ);
            sb.append(" is not supported!");
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXHwDecoder");
            return -100;
        }
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(LJJ, i3, i4);
        this.LIZ = mediaFormatCreateVideoFormat;
        if (i > 0) {
            mediaFormatCreateVideoFormat.setByteBuffer("csd-0", ByteBuffer.wrap(bArr));
        }
        if (i2 > 0 && LJJ.equals("video/avc")) {
            this.LIZ.setByteBuffer("csd-1", ByteBuffer.wrap(bArr2));
        }
        try {
            this.LJIIIIZZ = MediaCodec.createDecoderByType(LJJ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("use decode to surface: ");
            sb2.append(z);
            StringBuilderCache.release(sb2);
            C1784050wPw.LIZJ("BXHwDecoder");
            try {
                if (z) {
                    if (this.LIZJ[0] == 0) {
                        LIZ();
                    }
                    SurfaceTexture surfaceTexture = new SurfaceTexture(this.LIZJ[0]);
                    this.LIZLLL = surfaceTexture;
                    TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(surfaceTexture, this.LJIILL, this.LJIIJ);
                    this.LJ = new Surface(this.LIZLLL);
                    C1784010wPs c1784010wPs = new C1784010wPs(this.LIZLLL);
                    this.LJFF = c1784010wPs;
                    c1784010wPs.LIZJ();
                    this.LJIIIIZZ.configure(this.LIZ, this.LJ, (MediaCrypto) null, 0);
                } else {
                    this.LJIIIIZZ.configure(this.LIZ, (Surface) null, (MediaCrypto) null, 0);
                }
                this.LJIIIIZZ.start();
                return 0;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startDecoder failed..., ");
                sb3.append(e.getMessage());
                StringBuilderCache.release(sb3);
                C1784050wPw.LIZIZ("BXHwDecoder");
                LIZLLL();
                return -105;
            }
        } catch (IOException e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("createDecoderByType failed: ");
            sb4.append(e2.getMessage());
            StringBuilderCache.release(sb4);
            C1784050wPw.LIZIZ("BXHwDecoder");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return -102;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d9  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(long r26, byte[] r28, int r29, int r30, byte[] r31, int r32, int r33) throws android.media.MediaCodec.CryptoException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1784000wPr.LIZIZ(long, byte[], int, int, byte[], int, int):int");
    }
}
