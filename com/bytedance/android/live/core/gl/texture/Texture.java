package com.bytedance.android.live.core.gl.texture;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.bytedance.android.live.core.gl.core.texture.ITexture;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class Texture implements ITexture {
    public final Bitmap LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public int LIZLLL;
    public final boolean LJ;
    public int LJFF;
    public final int LJI;

    @Override // com.bytedance.android.live.core.gl.core.texture.ITexture
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.core.gl.core.texture.ITexture
    public final void unbind() {
        GLES20.glBindTexture(3553, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[PHI: r4
      0x0031: PHI (r4v3 android.graphics.Bitmap) = (r4v0 android.graphics.Bitmap), (r4v2 android.graphics.Bitmap) binds: [B:7:0x0017, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.live.core.gl.core.texture.ITexture
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.core.gl.core.RendererParams r8) {
        /*
            r7 = this;
            java.lang.String r0 = "rendererParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int r1 = r7.LJFF
            int r0 = r8.LIZJ
            r6 = 3553(0xde1, float:4.979E-42)
            if (r1 == r0) goto L91
            int r1 = r7.LJFF
            int r0 = r8.LIZJ
            if (r1 == r0) goto L91
            android.graphics.Bitmap r4 = r7.LIZ
            java.lang.String r5 = "message"
            if (r4 != 0) goto L31
            android.content.Context r0 = r8.LIZ     // Catch: java.lang.Exception -> L77
            android.content.res.Resources r3 = r0.getResources()     // Catch: java.lang.Exception -> L77
            int r2 = r7.LIZJ     // Catch: java.lang.Exception -> L77
            int r1 = r7.LJI     // Catch: java.lang.Exception -> L77
            android.graphics.BitmapFactory$Options r0 = new android.graphics.BitmapFactory$Options     // Catch: java.lang.Exception -> L77
            r0.<init>()     // Catch: java.lang.Exception -> L77
            r0.inSampleSize = r1     // Catch: java.lang.Exception -> L77
            android.graphics.Bitmap r4 = android.graphics.BitmapFactory.decodeResource(r3, r2, r0)     // Catch: java.lang.Exception -> L77
            if (r4 != 0) goto L31
            goto L91
        L31:
            r0 = 1
            int[] r5 = new int[r0]
            r3 = 0
            android.opengl.GLES20.glGenTextures(r0, r5, r3)
            r0 = r5[r3]
            if (r0 == 0) goto L68
            android.opengl.GLES20.glBindTexture(r6, r0)
            boolean r0 = r7.LJ
            r2 = 9729(0x2601, float:1.3633E-41)
            if (r0 == 0) goto L74
            r1 = 9985(0x2701, float:1.3992E-41)
        L47:
            r0 = 10241(0x2801, float:1.435E-41)
            android.opengl.GLES20.glTexParameteri(r6, r0, r1)
            r0 = 10240(0x2800, float:1.4349E-41)
            android.opengl.GLES20.glTexParameteri(r6, r0, r2)
            r0 = 10242(0x2802, float:1.4352E-41)
            r1 = 33071(0x812f, float:4.6342E-41)
            android.opengl.GLES20.glTexParameteri(r6, r0, r1)
            r0 = 10243(0x2803, float:1.4354E-41)
            android.opengl.GLES20.glTexParameteri(r6, r0, r1)
            android.opengl.GLUtils.texImage2D(r6, r3, r4, r3)
            boolean r0 = r7.LJ
            if (r0 == 0) goto L68
            android.opengl.GLES20.glGenerateMipmap(r6)
        L68:
            int r0 = r8.LIZJ
            r7.LJFF = r0
            r4.recycle()
            r0 = r5[r3]
            r7.LIZLLL = r0
            goto L91
        L74:
            r1 = 9729(0x2601, float:1.3633E-41)
            goto L47
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.co.gl.tex3.Texture"
            java.lang.String r2 = "restoreBitmap"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "Texture: Error creating bitmap "
            java.lang.String r0 = r7.LIZIZ
            java.lang.String r0 = O.O.C(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L91:
            int r0 = r7.LIZLLL
            android.opengl.GLES20.glBindTexture(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.gl.texture.Texture.LIZ(com.bytedance.android.live.core.gl.core.RendererParams):void");
    }

    public Texture(Bitmap bitmap, String name) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = bitmap;
        this.LIZJ = -1;
        this.LJ = true;
        this.LJFF = -1;
        this.LJI = 1;
        this.LIZIZ = name;
        this.LIZJ = 0;
    }
}
