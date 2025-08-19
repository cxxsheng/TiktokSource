package X;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.view.SurfaceView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.opengl.GlUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ogi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630050Ogi implements C1IXX {
    public final InterfaceC630350OhC LIZ;
    public final Handler LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final long LJ;
    public RenderView LJFF;
    public InterfaceC630040Ogh LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public Matrix LJIIIZ;

    @Override // X.C1IXX
    public final void LIZ() {
        this.LJI = null;
    }

    @Override // X.C1IXX
    public final void start() {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C630050Ogi c630050Ogi = this.a;
                if (c630050Ogi.LJIIIIZZ == 0) {
                    c630050Ogi.LIZIZ(c630050Ogi.LIZJ, c630050Ogi.LIZLLL);
                }
                C630050Ogi c630050Ogi2 = this.a;
                int i = c630050Ogi2.LJIIIIZZ;
                if (i > 0) {
                    InterfaceC630350OhC interfaceC630350OhC = c630050Ogi2.LIZ;
                    if (interfaceC630350OhC != null) {
                        interfaceC630350OhC.setEffectTrackOutputTexture(c630050Ogi2.LJ, i, c630050Ogi2.LIZJ, c630050Ogi2.LIZLLL);
                    }
                    C630050Ogi c630050Ogi3 = this.a;
                    InterfaceC630350OhC interfaceC630350OhC2 = c630050Ogi3.LIZ;
                    if (interfaceC630350OhC2 != null) {
                        interfaceC630350OhC2.startEffectTrack(c630050Ogi3.LJ);
                    }
                }
            }
        });
    }

    @Override // X.C1IXX
    public final void stop() {
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C630050Ogi c630050Ogi = this.a;
                InterfaceC630350OhC interfaceC630350OhC = c630050Ogi.LIZ;
                if (interfaceC630350OhC != null) {
                    interfaceC630350OhC.stopEffectTrack(c630050Ogi.LJ, true);
                }
            }
        });
    }

    @Override // X.C1IXX
    public final void release() {
        if (this.LJI != null) {
            this.LJI = null;
        }
        RenderView renderView = this.LJFF;
        if (renderView != null) {
            renderView.release();
            this.LJFF = null;
        }
        this.LIZIZ.post(new Runnable() { // from class: X.0Ogj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GLES20.glDeleteTextures(1, new int[]{this.a.LJIIIIZZ}, 0);
                C630050Ogi c630050Ogi = this.a;
                InterfaceC630350OhC interfaceC630350OhC = c630050Ogi.LIZ;
                if (interfaceC630350OhC != null) {
                    interfaceC630350OhC.destroyEffectTrack(c630050Ogi.LJ);
                }
            }
        });
    }

    public final void LIZJ(SurfaceView surfaceView) {
        this.LJFF = new RenderView(surfaceView);
    }

    public final void LIZIZ(int i, int i2) {
        int iGenerateTexture = GlUtil.generateTexture(3553);
        this.LJIIIIZZ = iGenerateTexture;
        if (iGenerateTexture > 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.LJIIIIZZ);
            GLES20.glTexImage2D(3553, 0, 6408, i, i2, 0, 6408, 5121, null);
            GLES20.glBindTexture(3553, 0);
        }
    }

    @Override // X.C1IXX
    public final void setStickerPaths(final String[] strArr, final int[] iArr, final String str) {
        if (strArr != null && iArr != null && str != null) {
            this.LIZIZ.post(new Runnable() { // from class: X.0Ogl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C630050Ogi c630050Ogi = this.a;
                    InterfaceC630350OhC interfaceC630350OhC = c630050Ogi.LIZ;
                    if (interfaceC630350OhC != null) {
                        long j = c630050Ogi.LJ;
                        String[] strArr2 = strArr;
                        interfaceC630350OhC.setEffectTrackStickerPaths(j, strArr2, iArr, strArr2.length, str);
                    }
                }
            });
        }
    }

    public C630050Ogi(InterfaceC630350OhC interfaceC630350OhC, Handler mHandler, int i, int i2) {
        long jCreateEffectTrack;
        Intrinsics.checkNotNullParameter(mHandler, "mHandler");
        this.LIZ = interfaceC630350OhC;
        this.LIZIZ = mHandler;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJII = true;
        if (interfaceC630350OhC != null) {
            jCreateEffectTrack = interfaceC630350OhC.createEffectTrack();
        } else {
            jCreateEffectTrack = 0;
        }
        this.LJ = jCreateEffectTrack;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create effect track success. trackId:");
        sb.append(jCreateEffectTrack);
        ALogger.i("EffectTrack", StringBuilderCache.release(sb));
    }
}
