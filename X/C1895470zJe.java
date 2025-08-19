package X;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895470zJe {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public FloatBuffer LIZLLL;
    public float[] LJ;
    public int LJFF;
    public final int LJI;

    public final void LIZJ() {
        FloatBuffer floatBuffer = this.LIZLLL;
        if (floatBuffer != null) {
            floatBuffer.put(this.LJ);
        }
        FloatBuffer floatBuffer2 = this.LIZLLL;
        if (floatBuffer2 != null) {
            floatBuffer2.position(0);
        }
    }

    public final void LIZ() {
        int i = this.LJI;
        if (i != 0) {
            this.LIZLLL = ByteBuffer.allocateDirect(i * this.LIZJ).order(ByteOrder.nativeOrder()).asFloatBuffer();
            return;
        }
        throw new RuntimeException("Cannot allocate zero-sized buffer.");
    }

    public final void LIZIZ() {
        if (this.LIZLLL != null) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            int i = iArr[0];
            this.LJFF = i;
            if (i < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error creating buffer object. Handle is ");
                sb.append(this.LJFF);
                sb.append('.');
                String message = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(message, "message");
            }
            FloatBuffer floatBuffer = this.LIZLLL;
            if (floatBuffer != null) {
                floatBuffer.position(0);
                GLES20.glBindBuffer(this.LIZ, this.LJFF);
                GLES20.glBufferData(this.LIZ, this.LJI * this.LIZJ, floatBuffer, this.LIZIZ);
                GLES20.glBindBuffer(this.LIZ, 0);
                return;
            }
            throw new RuntimeException("Buffer is null");
        }
        throw new RuntimeException("Buffer is null");
    }

    public C1895470zJe(float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.LIZ = 34962;
        this.LIZIZ = 35044;
        this.LIZJ = 4;
        this.LJFF = -1;
        this.LJI = array.length;
        this.LJ = array;
    }
}
