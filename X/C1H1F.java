package X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import com.bytedance.android.live.core.log.ALogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1H1F, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H1F implements C1H1U {
    public static final String LJJIJLIJ = C1H1F.class.getSimpleName();
    public static final float[] LJJIL = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public static final C1H1X LJJIZ = new C1H1X();
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public C1H1Q LJIILLIIL;
    public C1H1Z LJIIZILJ;
    public InterfaceC2355161H1b LJIJ;
    public InterfaceC2355151H1a LJIJI;
    public final C1H1R[] LJIL;
    public final C1H1R[] LJJ;
    public final C1H1R[] LJJI;
    public final C661120Ppj LJJIFFI;
    public final ArrayList<C1H1Y> LJJII;
    public final float[] LJJIII;
    public final float[] LJJIIJ;
    public final RectF LJJIIJZLJL;
    public final RectF LJJIIZ;
    public final float[] LJJIIZI;
    public final int[] LJJIJ;
    public int LJJIJIIJI;
    public int LJJIJIIJIL;
    public int LJJIJIL;
    public int LJJIJL;
    public final Map<C1H1Z, Integer> LIZ = new HashMap();
    public final Map<C1H1Q, Integer> LIZIZ = new HashMap();
    public final Map<C1H1Q, Integer> LIZJ = new HashMap();
    public float[] LIZLLL = new float[128];
    public float[] LJ = new float[8];
    public final C661120Ppj LJFF = new C661120Ppj();
    public boolean LJI = true;
    public int LJII = 0;
    public int LJIIIIZZ = 0;
    public final float[] LJIIJJI = new float[16];
    public int LJIILL = -1;
    public boolean LJIJJ = false;
    public final float[] LJIJJLI = new float[4];

    public C1H1F() {
        final String str = "aPosition";
        final String str2 = "uMatrix";
        final String str3 = "uColor";
        final String str4 = "aColor";
        C1H1R[] c1h1rArr = {new C1H1R(str) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str2) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str3) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str4) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }};
        this.LJIL = c1h1rArr;
        final String str5 = "uTextureMatrix";
        final String str6 = "uTextureSampler";
        final String str7 = "uAlpha";
        final String str8 = "uEdgeFadeEffectEnable";
        final String str9 = "uEdgeFadeEffectRegion";
        this.LJJ = new C1H1R[]{new C1H1R(str) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str2) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str5) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str6) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str7) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str8) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str9) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }};
        this.LJJI = new C1H1R[]{new C1H1R(str) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str2) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str5) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str6) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str7) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }};
        final String str10 = "aTextureCoordinate";
        C1H1R[] c1h1rArr2 = {new C1H1R(str) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str2) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str10) { // from class: X.1H1N
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetAttribLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str6) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }, new C1H1R(str7) { // from class: X.1H1O
            @Override // X.C1H1R
            public final void LIZ(int i) {
                this.LIZ = GLES20.glGetUniformLocation(i, this.LIZIZ);
            }
        }};
        this.LJJIFFI = new C661120Ppj();
        ArrayList<C1H1Y> arrayList = new ArrayList<>();
        this.LJJII = arrayList;
        this.LJJIII = new float[32];
        this.LJJIIJ = new float[4];
        this.LJJIIJZLJL = new RectF();
        this.LJJIIZ = new RectF();
        float[] fArr = new float[16];
        this.LJJIIZI = fArr;
        int[] iArr = new int[1];
        this.LJJIJ = iArr;
        this.LJJIJIIJI = 0;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = 0;
        this.LJJIJL = 0;
        Matrix.setIdentityM(fArr, 0);
        Matrix.setIdentityM(this.LIZLLL, this.LJIIIIZZ);
        this.LJ[this.LJII] = 1.0f;
        arrayList.add(null);
        this.LJIIL = LIZ(LJIIIIZZ(35633, "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n}\n"), LJIIIIZZ(35632, "precision mediump float;\nuniform vec4 uColor;\nvoid main() {\n  gl_FragColor = uColor;\n}\n"), c1h1rArr, iArr);
        LIZ(LJIIIIZZ(35633, "uniform mat4 uMatrix;\nattribute vec2 aPosition;\nattribute vec2 aTextureCoordinate;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = aTextureCoordinate;\n}\n"), LJIIIIZZ(35632, "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform float uAlpha;\nuniform sampler2D uTextureSampler;\nuniform int uEdgeFadeEffectEnable;\nuniform vec4 uEdgeFadeEffectRegion;\nvoid main() {\n  gl_FragColor = texture2D(uTextureSampler, vTextureCoord);\n  gl_FragColor *= uAlpha;\n  if (uEdgeFadeEffectEnable>0) {\n     float leftEdge = uEdgeFadeEffectRegion[0];\n     float topEdge = uEdgeFadeEffectRegion[1];\n     float rightEdge = uEdgeFadeEffectRegion[2];\n     float bottomEdge = uEdgeFadeEffectRegion[3];\n     if(leftEdge > 0.0 && gl_FragCoord.x < leftEdge) {} \n     if(topEdge > 0.0 && gl_FragCoord.y > topEdge) {}\n     if(rightEdge > 0.0 && gl_FragCoord.x > rightEdge) {}\n     if(bottomEdge > 0.0 && gl_FragCoord.y < bottomEdge) {\n        float percent = 1.0 - (bottomEdge - gl_FragCoord.y)/bottomEdge;\n        gl_FragColor *= percent;\n     }\n   }\n}\n"), c1h1rArr2, iArr);
        GLES20.glBlendFunc(1, 771);
    }

    public static FloatBuffer LIZJ(float[] fArr) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr, 0, fArr.length);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    public final int LJIILJJIL(FloatBuffer floatBuffer) {
        GLES20.glGenBuffers(1, this.LJJIJ, 0);
        int i = this.LJJIJ[0];
        GLES20.glBindBuffer(34962, i);
        GLES20.glBufferData(34962, floatBuffer.capacity() * 4, floatBuffer, 35044);
        return i;
    }

    public final void LJIIJ(C1H1K c1h1k) {
        int iLIZIZ = c1h1k.LIZIZ();
        GLES20.glBindTexture(iLIZIZ, c1h1k.LIZ);
        GLES20.glTexParameteri(iLIZIZ, 10242, 33071);
        GLES20.glTexParameteri(iLIZIZ, 10243, 33071);
        GLES20.glTexParameterf(iLIZIZ, 10241, 9729.0f);
        GLES20.glTexParameterf(iLIZIZ, 10240, 9729.0f);
    }

    public final void LJIIJJI(C1H1P c1h1p) {
        if (c1h1p != null) {
            this.LJIIZILJ = c1h1p;
            if (((HashMap) this.LIZ).containsKey(c1h1p)) {
                int iIntValue = ((Integer) ((HashMap) this.LIZ).get(c1h1p)).intValue();
                this.LJIIL = iIntValue;
                LJII(this.LJIL, iIntValue);
                return;
            } else {
                int iLJI = LJI(this.LJIL, c1h1p.LIZ(), c1h1p.LIZIZ());
                this.LJIIL = iLJI;
                ((HashMap) this.LIZ).put(c1h1p, Integer.valueOf(iLJI));
                return;
            }
        }
        throw new NullPointerException("draw shape filter is null.");
    }

    public static void LJII(C1H1R[] c1h1rArr, int i) {
        for (C1H1R c1h1r : c1h1rArr) {
            c1h1r.LIZ(i);
        }
    }

    public static int LJIIIIZZ(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    public final void LJIIIZ(int i, int i2) {
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        Matrix.setIdentityM(this.LIZLLL, this.LJIIIIZZ);
        float f = i2;
        Matrix.orthoM(this.LJIIJJI, 0, 0.0f, i, 0.0f, f, -1.0f, 1.0f);
        if (this.LJJII.get(r1.size() - 1) == null) {
            Matrix.translateM(this.LIZLLL, this.LJIIIIZZ, 0.0f, f, 0.0f);
            Matrix.scaleM(this.LIZLLL, this.LJIIIIZZ, 1.0f, -1.0f, 1.0f);
        }
    }

    public final void LJIIL(int i, C1H1Q c1h1q) {
        if (c1h1q != null) {
            this.LJIILLIIL = c1h1q;
            if (i == 3553) {
                if (((HashMap) this.LIZIZ).containsKey(c1h1q)) {
                    int iIntValue = ((Integer) ((HashMap) this.LIZIZ).get(c1h1q)).intValue();
                    this.LJIILIIL = iIntValue;
                    LJII(this.LJJ, iIntValue);
                    return;
                }
                C1H1R[] c1h1rArr = this.LJJ;
                c1h1q.LIZ();
                int iLJI = LJI(c1h1rArr, "uniform mat4 uMatrix;\nuniform mat4 uTextureMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = (uTextureMatrix * pos).xy;\n}\n", c1h1q.LIZIZ());
                this.LJIILIIL = iLJI;
                ((HashMap) this.LIZIZ).put(c1h1q, Integer.valueOf(iLJI));
                return;
            }
            if (((HashMap) this.LIZJ).containsKey(c1h1q)) {
                int iIntValue2 = ((Integer) ((HashMap) this.LIZJ).get(c1h1q)).intValue();
                this.LJIILJJIL = iIntValue2;
                LJII(this.LJJI, iIntValue2);
                return;
            }
            C1H1R[] c1h1rArr2 = this.LJJI;
            c1h1q.LIZ();
            int iLJI2 = LJI(c1h1rArr2, "uniform mat4 uMatrix;\nuniform mat4 uTextureMatrix;\nattribute vec2 aPosition;\nvarying vec2 vTextureCoord;\nvoid main() {\n  vec4 pos = vec4(aPosition, 0.0, 1.0);\n  gl_Position = uMatrix * pos;\n  vTextureCoord = (uTextureMatrix * pos).xy;\n}\n", c1h1q.LIZJ());
            this.LJIILJJIL = iLJI2;
            ((HashMap) this.LIZJ).put(c1h1q, Integer.valueOf(iLJI2));
            return;
        }
        throw new NullPointerException("Texture filter is null.");
    }

    public final int LJI(C1H1R[] c1h1rArr, String str, String str2) {
        return LIZ(LJIIIIZZ(35633, str), LJIIIIZZ(35632, str2), c1h1rArr, this.LJJIJ);
    }

    public static void LIZIZ(RectF rectF, RectF rectF2, C1H1K c1h1k) {
        float fLIZ = c1h1k.LIZ() / c1h1k.LJFF;
        float fLIZJ = c1h1k.LIZJ() / c1h1k.LJ;
        if (rectF.right > fLIZJ) {
            rectF2.right = rectF2.left + ((rectF2.width() * (fLIZJ - rectF.left)) / rectF.width());
        }
        if (rectF.bottom > fLIZ) {
            rectF2.bottom = rectF2.top + ((rectF2.height() * (fLIZ - rectF.top)) / rectF.height());
        }
    }

    public final void LJFF(C1H1K c1h1k, RectF rectF, RectF rectF2) {
        C1H1R[] c1h1rArr;
        int i;
        boolean z;
        int i2;
        float[] fArr = this.LJJIIZI;
        fArr[0] = rectF.width();
        fArr[5] = rectF.height();
        fArr[12] = rectF.left;
        fArr[13] = rectF.top;
        float[] fArr2 = this.LJJIIZI;
        int[] iArr = new int[4];
        GLES20.glGetIntegerv(2978, iArr, 0);
        int i3 = this.LJJIJIIJI;
        if (i3 != -1) {
            GLES20.glBindFramebuffer(36160, i3);
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glViewport(this.LJJIJIL, this.LJJIJL, this.LJIIIZ, this.LJIIJ);
        }
        if (this.LJIILL == -1) {
            this.LJIILL = LJIILJJIL(LIZJ(LJJIL));
        }
        if (this.LJJIJIIJIL != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.LJJIJIIJIL);
        }
        if (c1h1k.LIZIZ() == 3553) {
            c1h1rArr = this.LJJ;
            i = this.LJIILIIL;
        } else {
            c1h1rArr = this.LJJI;
            i = this.LJIILJJIL;
        }
        GLES20.glUseProgram(i);
        if (c1h1k.isOpaque() && this.LJ[this.LJII] >= 0.95f) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            GLES20.glEnable(3042);
        } else {
            GLES20.glDisable(3042);
        }
        GLES20.glActiveTexture(33984);
        c1h1k.LIZLLL(this);
        GLES20.glBindTexture(c1h1k.LIZIZ(), c1h1k.LIZ);
        GLES20.glUniform1i(c1h1rArr[3].LIZ, 0);
        GLES20.glUniform1f(c1h1rArr[4].LIZ, this.LJ[this.LJII]);
        GLES20.glUniform1i(c1h1rArr[5].LIZ, this.LJIJJ ? 1 : 0);
        int i4 = c1h1rArr[6].LIZ;
        float[] fArr3 = this.LJIJJLI;
        GLES20.glUniform4f(i4, fArr3[0], fArr3[1], fArr3[2], fArr3[3]);
        GLES20.glBindBuffer(34962, this.LJIILL);
        GLES20.glVertexAttribPointer(c1h1rArr[0].LIZ, 2, 5126, false, 8, 0);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glUniformMatrix4fv(c1h1rArr[2].LIZ, 1, false, fArr2, 0);
        if (this.LJIJ != null) {
            if (c1h1k.LIZIZ() == 3553) {
                i2 = this.LJIILIIL;
            } else {
                i2 = this.LJIILJJIL;
            }
            this.LJIILLIIL.LIZLLL(i2);
        }
        LJ(c1h1rArr, 5, 4, rectF2.left, rectF2.top, rectF2.width(), rectF2.height());
        if (this.LJJIJIIJIL != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
        }
        if (this.LJJIJIIJI != -1) {
            if (this.LJI) {
                GLES20.glBindFramebuffer(36160, 0);
            }
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
    }

    public static int LIZ(int i, int i2, C1H1R[] c1h1rArr, int[] iArr) {
        int iGlCreateProgram = GLES20.glCreateProgram();
        if (iGlCreateProgram == 0) {
            ALogger.e(LJJIJLIJ, "Cannot create GL program");
        }
        GLES20.glAttachShader(iGlCreateProgram, i);
        GLES20.glAttachShader(iGlCreateProgram, i2);
        GLES20.glLinkProgram(iGlCreateProgram);
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 1) {
            GLES20.glDeleteProgram(iGlCreateProgram);
            iGlCreateProgram = 0;
        }
        LJII(c1h1rArr, iGlCreateProgram);
        return iGlCreateProgram;
    }

    public final void LJIILIIL(C1H1K c1h1k, int i, int i2, Bitmap bitmap, int i3, int i4) {
        int iLIZIZ = c1h1k.LIZIZ();
        GLES20.glBindTexture(iLIZIZ, c1h1k.LIZ);
        GLUtils.texSubImage2D(iLIZIZ, 0, i, i2, bitmap, i3, i4);
    }

    public final void LJ(C1H1R[] c1h1rArr, int i, int i2, float f, float f2, float f3, float f4) {
        GLES20.glViewport(this.LJJIJIL, this.LJJIJL, this.LJIIIZ, this.LJIIJ);
        Matrix.translateM(this.LJJIII, 0, this.LIZLLL, this.LJIIIIZZ, f, f2, 0.0f);
        Matrix.scaleM(this.LJJIII, 0, f3, f4, 1.0f);
        float[] fArr = this.LJJIII;
        Matrix.multiplyMM(fArr, 16, this.LJIIJJI, 0, fArr, 0);
        GLES20.glUniformMatrix4fv(c1h1rArr[1].LIZ, 1, false, this.LJJIII, 16);
        int i3 = c1h1rArr[0].LIZ;
        GLES20.glEnableVertexAttribArray(i3);
        GLES20.glDrawArrays(i, 0, i2);
        GLES20.glDisableVertexAttribArray(i3);
    }

    public final void LIZLLL(int i, int i2, int i3, float f, float f2, float f3, float f4, float f5, int i4) {
        int[] iArr = new int[4];
        GLES20.glGetIntegerv(2978, iArr, 0);
        int i5 = this.LJJIJIIJI;
        if (i5 != -1) {
            GLES20.glBindFramebuffer(36160, i5);
            GLES20.glGetIntegerv(2978, iArr, 0);
            GLES20.glViewport(this.LJJIJIL, this.LJJIJL, (int) f3, (int) f4);
        }
        if (this.LJIILL == -1) {
            this.LJIILL = LJIILJJIL(LIZJ(LJJIL));
        }
        GLES20.glUseProgram(this.LJIIL);
        if (this.LJJIJIIJIL != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, this.LJJIJIIJIL);
        }
        if (f5 > 0.0f) {
            GLES20.glLineWidth(f5);
        }
        float f6 = (((i4 >>> 24) & 255) / 255.0f) * this.LJ[this.LJII];
        float[] fArr = this.LJJIIJ;
        fArr[0] = ((i4 >>> 16) & 255) / 255.0f;
        fArr[1] = ((i4 >>> 8) & 255) / 255.0f;
        fArr[2] = (i4 & 255) / 255.0f;
        fArr[3] = f6;
        GLES20.glEnable(3042);
        GLES20.glBlendColor(fArr[0], fArr[1], fArr[2], fArr[3]);
        GLES20.glUniform4fv(this.LJIL[2].LIZ, 1, fArr, 0);
        C1H1R[] c1h1rArr = this.LJIL;
        GLES20.glBindBuffer(34962, this.LJIILL);
        GLES20.glVertexAttribPointer(c1h1rArr[0].LIZ, 2, 5126, false, 8, i2 * 8);
        GLES20.glBindBuffer(34962, 0);
        if (this.LJIJI != null) {
            this.LJIIZILJ.LIZJ(this.LJIIL, this.LJIL);
        }
        LJ(this.LJIL, i, i3, f, f2, f3, f4);
        if (this.LJJIJIIJIL != 0) {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, 0);
        }
        if (this.LJJIJIIJI != -1) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(iArr[0], iArr[1], iArr[2], iArr[3]);
        }
    }
}
