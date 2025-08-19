package X;

import android.opengl.GLES20;
import com.bytedance.android.live.core.gl.core.RendererParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895450zJc {
    public C1895470zJe LIZ;
    public C1895470zJe LIZIZ;
    public C1895470zJe LIZJ;
    public C1895470zJe LIZLLL;
    public C1895490zJg LJ;
    public int LJFF = -1;

    public static void LJ() {
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    public final void LIZLLL() {
        C1895470zJe c1895470zJe = this.LIZ;
        if (c1895470zJe != null) {
            c1895470zJe.LIZJ();
        }
        C1895470zJe c1895470zJe2 = this.LIZJ;
        if (c1895470zJe2 != null) {
            c1895470zJe2.LIZJ();
        }
        C1895470zJe c1895470zJe3 = this.LIZIZ;
        if (c1895470zJe3 != null) {
            c1895470zJe3.LIZJ();
        }
        C1895470zJe c1895470zJe4 = this.LIZLLL;
        if (c1895470zJe4 != null) {
            c1895470zJe4.LIZJ();
        }
        C1895490zJg c1895490zJg = this.LJ;
        if (c1895490zJg != null) {
            ShortBuffer shortBuffer = c1895490zJg.LIZLLL;
            if (shortBuffer != null) {
                shortBuffer.put(c1895490zJg.LJ);
            }
            ShortBuffer shortBuffer2 = c1895490zJg.LIZLLL;
            if (shortBuffer2 != null) {
                shortBuffer2.position(0);
            }
        }
    }

    public final void LIZ() {
        C1895470zJe c1895470zJe = this.LIZ;
        if (c1895470zJe != null) {
            c1895470zJe.LIZ();
        }
        C1895470zJe c1895470zJe2 = this.LIZJ;
        if (c1895470zJe2 != null) {
            c1895470zJe2.LIZ();
        }
        C1895470zJe c1895470zJe3 = this.LIZIZ;
        if (c1895470zJe3 != null) {
            c1895470zJe3.LIZ();
        }
        C1895470zJe c1895470zJe4 = this.LIZLLL;
        if (c1895470zJe4 != null) {
            c1895470zJe4.LIZ();
        }
        C1895490zJg c1895490zJg = this.LJ;
        if (c1895490zJg != null) {
            int i = c1895490zJg.LJI;
            if (i != 0) {
                c1895490zJg.LIZLLL = ByteBuffer.allocateDirect(i * c1895490zJg.LIZJ).order(ByteOrder.nativeOrder()).asShortBuffer();
                return;
            }
            throw new RuntimeException("Cannot allocate zero-sized buffer.");
        }
    }

    public final void LIZJ(RendererParams rendererParams) {
        Intrinsics.checkNotNullParameter(rendererParams, "rendererParams");
        C1895470zJe c1895470zJe = this.LIZ;
        if (c1895470zJe != null) {
            c1895470zJe.LIZIZ();
        }
        C1895470zJe c1895470zJe2 = this.LIZJ;
        if (c1895470zJe2 != null) {
            c1895470zJe2.LIZIZ();
        }
        C1895470zJe c1895470zJe3 = this.LIZIZ;
        if (c1895470zJe3 != null) {
            c1895470zJe3.LIZIZ();
        }
        C1895470zJe c1895470zJe4 = this.LIZLLL;
        if (c1895470zJe4 != null) {
            c1895470zJe4.LIZIZ();
        }
        C1895490zJg c1895490zJg = this.LJ;
        if (c1895490zJg != null) {
            if (c1895490zJg.LIZLLL != null) {
                int[] iArr = new int[1];
                GLES20.glGenBuffers(1, iArr, 0);
                int i = iArr[0];
                c1895490zJg.LJFF = i;
                if (i < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error creating index buffer object. Handle is ");
                    sb.append(c1895490zJg.LJFF);
                    sb.append('.');
                    String message = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(message, "message");
                }
                ShortBuffer shortBuffer = c1895490zJg.LIZLLL;
                if (shortBuffer != null) {
                    shortBuffer.position(0);
                    GLES20.glBindBuffer(c1895490zJg.LIZ, c1895490zJg.LJFF);
                    GLES20.glBufferData(c1895490zJg.LIZ, c1895490zJg.LJI * c1895490zJg.LIZJ, shortBuffer, c1895490zJg.LIZIZ);
                    GLES20.glBindBuffer(c1895490zJg.LIZ, 0);
                } else {
                    throw new RuntimeException("Buffer is null");
                }
            } else {
                throw new RuntimeException("Buffer is null");
            }
        }
        this.LJFF = rendererParams.LIZJ;
    }

    public final void LIZIZ(float[] vertices, float[] fArr, float[] fArr2, float[] fArr3, short[] indices) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        Intrinsics.checkNotNullParameter(indices, "indices");
        this.LIZ = new C1895470zJe(vertices);
        if (fArr != null) {
            this.LIZJ = new C1895470zJe(fArr);
        }
        if (fArr2 != null) {
            this.LIZIZ = new C1895470zJe(fArr2);
        }
        if (fArr3 != null) {
            this.LIZLLL = new C1895470zJe(fArr3);
        }
        this.LJ = new C1895490zJg(indices);
    }
}
