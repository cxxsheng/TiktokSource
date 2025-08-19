package X;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Message;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0wQm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784570wQm implements Handler.Callback {
    public C1784680wQx a;
    public InterfaceC1778820wHV b;
    public final String c;
    public final List<C1784640wQt> d;
    public List<AbstractC1784610wQq> e;
    public C1784580wQn f;
    public PthreadHandlerThreadV2 g = null;
    public TransmitHandler h = null;
    public boolean i = false;

    public C1784570wQm(C1778810wHU c1778810wHU, String str, List list) {
        this.b = c1778810wHU;
        this.c = str;
        this.d = list;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZJ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZ() {
        List<AbstractC1784610wQq> list = this.e;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                try {
                    ((AbstractC1784610wQq) it.next()).LIZJ();
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("trackTranscoder stop error: ");
                    sb.append(e.getMessage());
                    StringBuilderCache.release(sb);
                }
            }
            this.e = null;
        }
        InterfaceC1778820wHV interfaceC1778820wHV = this.b;
        if (interfaceC1778820wHV != null) {
            try {
                ((C1778810wHU) interfaceC1778820wHV).LIZ.release();
            } catch (Exception e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mediaSource release error: ");
                sb2.append(e2.getMessage());
                StringBuilderCache.release(sb2);
            }
            this.b = null;
        }
        C1784580wQn c1784580wQn = this.f;
        if (c1784580wQn != null) {
            try {
                c1784580wQn.LIZJ.release();
                this.f = null;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Exception e3) {
                    this.i = false;
                    e3.getMessage();
                }
            }
        }
        TransmitHandler transmitHandler = this.h;
        if (transmitHandler != null) {
            transmitHandler.removeCallbacksAndMessages(null);
            this.h = null;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.g;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
            this.g = null;
        }
        C1784680wQx c1784680wQx = this.a;
        if (c1784680wQx != null) {
            if (this.i) {
                c1784680wQx.LIZ[0] = true;
                c1784680wQx.LIZIZ.countDown();
            } else {
                c1784680wQx.LIZ[0] = false;
                c1784680wQx.LIZIZ.countDown();
            }
            this.a = null;
        }
    }

    public final void LIZIZ() {
        List<AbstractC1784610wQq> list;
        AbstractC1784610wQq abstractC1784610wQq;
        int i;
        int trackCount = ((C1778810wHU) this.b).LIZ.getTrackCount();
        if (trackCount == 0) {
            this.i = false;
            TransmitHandler transmitHandler = this.h;
            if (transmitHandler != null) {
                transmitHandler.sendEmptyMessage(2);
                return;
            }
            return;
        }
        Iterator<C1784640wQt> it = this.d.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().LIZ) {
                i2++;
            }
        }
        this.f = new C1784580wQn(this.c, i2);
        this.e = new ArrayList();
        final int i3 = 0;
        for (final int i4 = 0; i4 < trackCount; i4++) {
            MediaFormat trackFormat = ((C1778810wHU) this.b).LIZ.getTrackFormat(i4);
            if (trackFormat != null) {
                final C1784640wQt c1784640wQt = this.d.get(i4);
                if (c1784640wQt.LIZ) {
                    if (trackFormat.getString("mime") != null && trackFormat.getString("mime").startsWith("audio/")) {
                        list = this.e;
                        final InterfaceC1778820wHV interfaceC1778820wHV = this.b;
                        i = i3 + 1;
                        final C1784580wQn c1784580wQn = this.f;
                        abstractC1784610wQq = new AbstractC1784610wQq(interfaceC1778820wHV, i4, i3, c1784580wQn, c1784640wQt) { // from class: X.0wQl
                            public ByteBuffer LJIIIZ;
                            public MediaCodec.BufferInfo LJIIJ;

                            @Override // X.AbstractC1784610wQq
                            public final void LIZJ() {
                            }

                            @Override // X.AbstractC1784610wQq
                            public final void LIZIZ() {
                                InterfaceC1778820wHV interfaceC1778820wHV2 = this.LIZIZ;
                                ((C1778810wHU) interfaceC1778820wHV2).LIZ.selectTrack(this.LIZJ);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
                            /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
                            @Override // X.AbstractC1784610wQq
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final int LIZ() {
                                /*
                                    r13 = this;
                                    boolean r0 = r13.LJI
                                    r3 = 4
                                    if (r0 == 0) goto L6
                                    return r3
                                L6:
                                    boolean r0 = r13.LJFF
                                    r2 = 1
                                    if (r0 != 0) goto L3f
                                    X.0wHV r0 = r13.LIZIZ
                                    int r1 = r13.LIZJ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    android.media.MediaFormat r3 = r0.getTrackFormat(r1)
                                    X.0wQy r1 = r13.LJ
                                    int r0 = r13.LIZLLL
                                    X.0wQn r1 = (X.C1784580wQn) r1
                                    r1.LIZ(r0, r3)
                                    java.lang.String r1 = "max-input-size"
                                    boolean r0 = r3.containsKey(r1)
                                    if (r0 == 0) goto L3c
                                    int r0 = r3.getInteger(r1)
                                L2c:
                                    java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
                                    r13.LJIIIZ = r0
                                    android.media.MediaCodec$BufferInfo r0 = new android.media.MediaCodec$BufferInfo
                                    r0.<init>()
                                    r13.LJIIJ = r0
                                    r13.LJFF = r2
                                    return r2
                                L3c:
                                    r0 = 1048576(0x100000, float:1.469368E-39)
                                    goto L2c
                                L3f:
                                    X.0wHV r0 = r13.LIZIZ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    int r1 = r0.getSampleTrackIndex()
                                    int r0 = r13.LIZJ
                                    r6 = 2
                                    if (r0 == r1) goto L51
                                    r0 = -1
                                    if (r1 != r0) goto Lae
                                L51:
                                    java.nio.ByteBuffer r0 = r13.LJIIIZ
                                    r0.clear()
                                    X.0wHV r0 = r13.LIZIZ
                                    java.nio.ByteBuffer r1 = r13.LJIIIZ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    r8 = 0
                                    int r9 = r0.readSampleData(r1, r8)
                                    X.0wHV r0 = r13.LIZIZ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    long r10 = r0.getSampleTime()
                                    X.0wHV r0 = r13.LIZIZ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    int r1 = r0.getSampleFlags()
                                    if (r9 > 0) goto L85
                                    java.nio.ByteBuffer r0 = r13.LJIIIZ
                                    r0.clear()
                                    r13.LJI = r2
                                    r13.LJII = r2
                                    r13.LJIIIIZZ = r2
                                    return r3
                                L85:
                                    r0 = r1 & 4
                                    if (r0 == 0) goto Lba
                                    r6 = 4
                                L8a:
                                    r12 = 4
                                L8b:
                                    android.media.MediaCodec$BufferInfo r7 = r13.LJIIJ
                                    r7.set(r8, r9, r10, r12)
                                    X.0wQy r5 = r13.LJ
                                    int r4 = r13.LIZLLL
                                    java.nio.ByteBuffer r3 = r13.LJIIIZ
                                    android.media.MediaCodec$BufferInfo r2 = r13.LJIIJ
                                    X.0wQn r5 = (X.C1784580wQn) r5
                                    boolean r0 = r5.LIZIZ
                                    if (r0 == 0) goto Laf
                                    if (r3 == 0) goto La5
                                    android.media.MediaMuxer r0 = r5.LIZJ
                                    r0.writeSampleData(r4, r3, r2)
                                La5:
                                    X.0wHV r0 = r13.LIZIZ
                                    X.0wHU r0 = (X.C1778810wHU) r0
                                    android.media.MediaExtractor r0 = r0.LIZ
                                    r0.advance()
                                Lae:
                                    return r6
                                Laf:
                                    X.0wQp r1 = new X.0wQp
                                    r1.<init>(r4, r2, r3)
                                    java.util.LinkedList<X.0wQp> r0 = r5.LIZ
                                    r0.addLast(r1)
                                    goto La5
                                Lba:
                                    r0 = r1 & 1
                                    if (r0 == 0) goto Lc0
                                    r12 = 1
                                    goto L8b
                                Lc0:
                                    r0 = r1 & 4
                                    if (r0 != 0) goto L8a
                                    r12 = 0
                                    goto L8b
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1784560wQl.LIZ():int");
                            }
                        };
                    } else if (C1784620wQr.LIZJ(trackFormat)) {
                        list = this.e;
                        final InterfaceC1778820wHV interfaceC1778820wHV2 = this.b;
                        i = i3 + 1;
                        final C1784580wQn c1784580wQn2 = this.f;
                        abstractC1784610wQq = new AbstractC1784610wQq(interfaceC1778820wHV2, i4, i3, c1784580wQn2, c1784640wQt) { // from class: X.0wQk
                            public int LJIIJJI;
                            public int LJIIL;
                            public C1784590wQo LJIILL;
                            public C1784650wQu LJIIIZ = null;
                            public C1784660wQv LJIIJ = null;
                            public C1784150wQ6 LJIILIIL = null;
                            public C1784630wQs LJIILJJIL = null;
                            public int LJIILLIIL = -1;
                            public boolean LJIIZILJ = false;
                            public C1784540wQj LJIJ = null;

                            @Override // X.AbstractC1784610wQq
                            public final void LIZJ() {
                                C1784540wQj c1784540wQj = this.LJIJ;
                                if (c1784540wQj != null) {
                                    c1784540wQj.LIZ();
                                }
                                C1784650wQu c1784650wQu = this.LJIIIZ;
                                if (c1784650wQu != null) {
                                    if (c1784650wQu.LIZIZ) {
                                        c1784650wQu.LIZ.stop();
                                        c1784650wQu.LIZIZ = false;
                                    }
                                    C1784650wQu c1784650wQu2 = this.LJIIIZ;
                                    if (!c1784650wQu2.LIZJ) {
                                        c1784650wQu2.LIZ.release();
                                        c1784650wQu2.LIZJ = true;
                                    }
                                    this.LJIIIZ = null;
                                }
                                C1784660wQv c1784660wQv = this.LJIIJ;
                                if (c1784660wQv != null) {
                                    if (c1784660wQv.LIZJ) {
                                        c1784660wQv.LIZ.stop();
                                        c1784660wQv.LIZJ = false;
                                    }
                                    C1784660wQv c1784660wQv2 = this.LJIIJ;
                                    if (!c1784660wQv2.LIZIZ) {
                                        c1784660wQv2.LIZ.release();
                                        c1784660wQv2.LIZIZ = true;
                                    }
                                    this.LJIIJ = null;
                                }
                                C1784150wQ6 c1784150wQ6 = this.LJIILIIL;
                                if (c1784150wQ6 != null) {
                                    c1784150wQ6.a.quitSafely();
                                    int i5 = c1784150wQ6.d;
                                    if (i5 != 0) {
                                        GLES20.glDeleteTextures(1, new int[]{i5}, 0);
                                        c1784150wQ6.d = 0;
                                    }
                                    Surface surface = c1784150wQ6.c;
                                    if (surface != null) {
                                        surface.release();
                                        c1784150wQ6.c = null;
                                    }
                                    SurfaceTexture surfaceTexture = c1784150wQ6.b;
                                    if (surfaceTexture != null) {
                                        surfaceTexture.release();
                                        c1784150wQ6.b = null;
                                    }
                                    this.LJIILIIL = null;
                                }
                                C1784590wQo c1784590wQo = this.LJIILL;
                                if (c1784590wQo != null) {
                                    EGL14.eglDestroySurface(c1784590wQo.LIZJ.LIZ, c1784590wQo.LIZ);
                                    c1784590wQo.LIZ = EGL14.EGL_NO_SURFACE;
                                    Surface surface2 = c1784590wQo.LIZIZ;
                                    if (surface2 != null) {
                                        surface2.release();
                                        c1784590wQo.LIZIZ = null;
                                    }
                                    this.LJIILL = null;
                                }
                                C1784630wQs c1784630wQs = this.LJIILJJIL;
                                if (c1784630wQs != null) {
                                    EGLDisplay eGLDisplay = c1784630wQs.LIZ;
                                    if (eGLDisplay != EGL14.EGL_NO_DISPLAY) {
                                        EGL14.eglDestroyContext(eGLDisplay, c1784630wQs.LIZIZ);
                                        EGL14.eglReleaseThread();
                                        EGL14.eglTerminate(c1784630wQs.LIZ);
                                        c1784630wQs.LIZ = EGL14.EGL_NO_DISPLAY;
                                        c1784630wQs.LIZIZ = EGL14.EGL_NO_CONTEXT;
                                    }
                                    this.LJIILJJIL = null;
                                }
                            }

                            @Override // X.AbstractC1784610wQq
                            public final void LIZIZ() throws IOException {
                                int iLIZ;
                                boolean z;
                                int[] iArr;
                                ((C1778810wHU) this.LIZIZ).LIZ.selectTrack(this.LIZJ);
                                MediaFormat trackFormat2 = ((C1778810wHU) this.LIZIZ).LIZ.getTrackFormat(this.LIZJ);
                                boolean z2 = false;
                                int iLIZ2 = C1784620wQr.LIZ(trackFormat2, "rotation-degrees", 0);
                                if (iLIZ2 != 90 && iLIZ2 != 270) {
                                    this.LJIIJJI = C1784620wQr.LIZ(trackFormat2, "width", 0);
                                    iLIZ = C1784620wQr.LIZ(trackFormat2, "height", 0);
                                } else {
                                    this.LJIIJJI = C1784620wQr.LIZ(trackFormat2, "height", 0);
                                    iLIZ = C1784620wQr.LIZ(trackFormat2, "width", 0);
                                }
                                this.LJIIL = iLIZ;
                                C1784630wQs c1784630wQs = new C1784630wQs();
                                this.LJIILJJIL = c1784630wQs;
                                if (C1784620wQr.LIZIZ(trackFormat2)) {
                                    try {
                                        loop0: for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                                            if (mediaCodecInfo.isEncoder()) {
                                                String lowerCase = mediaCodecInfo.getName().toLowerCase();
                                                if ("c2.qti.hevc.encoder".equals(lowerCase) || "c2.mtk.hevc.encoder".equals(lowerCase)) {
                                                    for (int i5 : mediaCodecInfo.getCapabilitiesForType("video/hevc").colorFormats) {
                                                        if (i5 == 2130750114) {
                                                            z = true;
                                                            break loop0;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                    }
                                    z = false;
                                } else {
                                    z = false;
                                }
                                EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
                                c1784630wQs.LIZ = eGLDisplayEglGetDisplay;
                                if (eGLDisplayEglGetDisplay != EGL14.EGL_NO_DISPLAY) {
                                    if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0)) {
                                        EGLConfig[] eGLConfigArr = new EGLConfig[1];
                                        c1784630wQs.LIZJ = eGLConfigArr;
                                        int[] iArr2 = new int[1];
                                        EGLDisplay eGLDisplay = c1784630wQs.LIZ;
                                        if (z) {
                                            iArr = C1784630wQs.LIZLLL;
                                        } else {
                                            iArr = C1784630wQs.LJ;
                                        }
                                        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, iArr2, 0)) {
                                            C1784030wPu.LIZJ("eglChooseConfig");
                                            c1784630wQs.LIZIZ = EGL14.eglCreateContext(c1784630wQs.LIZ, c1784630wQs.LIZJ[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 3, 12344}, 0);
                                            C1784030wPu.LIZJ("eglCreateContext");
                                            EGLContext eGLContext = c1784630wQs.LIZIZ;
                                            if (eGLContext != null) {
                                                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                                                if (EGL14.eglMakeCurrent(c1784630wQs.LIZ, eGLSurface, eGLSurface, eGLContext)) {
                                                    C1784150wQ6 c1784150wQ6 = new C1784150wQ6(C1784620wQr.LIZ(trackFormat2, "width", 0), C1784620wQr.LIZ(trackFormat2, "height", 0));
                                                    this.LJIILIIL = c1784150wQ6;
                                                    this.LJIILLIIL = c1784150wQ6.d;
                                                    this.LJIIIZ = new C1784650wQu();
                                                    trackFormat2.setInteger("disable-tonemap-filter", 1);
                                                    C1784650wQu c1784650wQu = this.LJIIIZ;
                                                    Surface surface = this.LJIILIIL.c;
                                                    c1784650wQu.getClass();
                                                    try {
                                                        MediaCodec mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(trackFormat2.getString("mime"));
                                                        c1784650wQu.LIZ = mediaCodecCreateDecoderByType;
                                                        mediaCodecCreateDecoderByType.configure(trackFormat2, surface, (MediaCrypto) null, 0);
                                                        if (c1784650wQu.LIZ == null) {
                                                            z2 = true;
                                                        }
                                                        c1784650wQu.LIZJ = z2;
                                                        C1784650wQu c1784650wQu2 = this.LJIIIZ;
                                                        MediaCodec mediaCodec = c1784650wQu2.LIZ;
                                                        if (mediaCodec != null) {
                                                            if (!c1784650wQu2.LIZIZ) {
                                                                try {
                                                                    mediaCodec.start();
                                                                    c1784650wQu2.LIZIZ = true;
                                                                    return;
                                                                } catch (Exception e) {
                                                                    new RuntimeException(e);
                                                                    return;
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        throw new IllegalStateException("Codec is not initialized");
                                                    } catch (IOException e2) {
                                                        throw new RuntimeException(e2);
                                                    }
                                                }
                                                throw new RuntimeException("eglMakeCurrent failed");
                                            }
                                            throw new RuntimeException("null context");
                                        }
                                        throw new RuntimeException("unable to find RGBA ES3 EGL config");
                                    }
                                    c1784630wQs.LIZ = null;
                                    throw new RuntimeException("unable to initialize EGL14");
                                }
                                throw new RuntimeException("unable to get EGL14 display");
                            }

                            /* JADX WARN: Removed duplicated region for block: B:100:0x0468  */
                            /* JADX WARN: Removed duplicated region for block: B:101:0x046e  */
                            /* JADX WARN: Removed duplicated region for block: B:125:0x04c9  */
                            /* JADX WARN: Removed duplicated region for block: B:97:0x0446  */
                            @Override // X.AbstractC1784610wQq
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final int LIZ() throws android.media.MediaCodec.CryptoException, java.io.IOException {
                                /*
                                    Method dump skipped, instructions count: 1240
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1784550wQk.LIZ():int");
                            }
                        };
                    }
                    i3 = i;
                    list.add(abstractC1784610wQq);
                }
            }
        }
        Iterator it2 = ((ArrayList) this.e).iterator();
        while (it2.hasNext()) {
            ((AbstractC1784610wQq) it2.next()).LIZIZ();
        }
        TransmitHandler transmitHandler2 = this.h;
        if (transmitHandler2 != null) {
            transmitHandler2.sendEmptyMessage(1);
        }
    }

    public final void LIZJ(Message message) {
        boolean z;
        try {
            int i = message.what;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        LIZ();
                        return;
                    }
                    return;
                }
                Iterator it = ((ArrayList) this.e).iterator();
                boolean z2 = true;
                while (it.hasNext()) {
                    if (((AbstractC1784610wQq) it.next()).LIZ() != 4) {
                        z = false;
                    } else {
                        z = true;
                    }
                    z2 &= z;
                }
                if (z2) {
                    this.i = true;
                    TransmitHandler transmitHandler = this.h;
                    if (transmitHandler != null) {
                        transmitHandler.sendEmptyMessage(2);
                        return;
                    }
                    return;
                }
                TransmitHandler transmitHandler2 = this.h;
                if (transmitHandler2 != null) {
                    transmitHandler2.sendEmptyMessage(1);
                    return;
                }
                return;
            }
            LIZIZ();
        } catch (Exception e) {
            e.getMessage();
            this.i = false;
            LIZ();
        }
    }
}
