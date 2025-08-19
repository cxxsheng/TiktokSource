package X;

import android.opengl.GLES20;
import com.ss.android.ugc.aweme.live.alphaplayer.model.Rect;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354751Gzm {
    public final ByteBuffer LIZ = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
    public final ByteBuffer LIZIZ = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
    public final ByteBuffer LIZJ = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final void LIZ(Rect rect, Rect rect2, Rect rect3) {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        GLES20.glUseProgram(this.LIZLLL);
        int i = this.LJ;
        ByteBuffer vertexBuffer = this.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(vertexBuffer, "vertexBuffer");
        LIZIZ(rect, vertexBuffer, true);
        GLES20.glVertexAttribPointer(i, 2, 5126, false, 0, (Buffer) vertexBuffer);
        int i2 = this.LJFF;
        ByteBuffer rgbBuffer = this.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(rgbBuffer, "rgbBuffer");
        LIZIZ(rect2, rgbBuffer, false);
        GLES20.glVertexAttribPointer(i2, 2, 5126, false, 0, (Buffer) rgbBuffer);
        int i3 = this.LJI;
        ByteBuffer alphaBuffer = this.LIZJ;
        Intrinsics.checkExpressionValueIsNotNull(alphaBuffer, "alphaBuffer");
        LIZIZ(rect3, alphaBuffer, false);
        GLES20.glVertexAttribPointer(i3, 2, 5126, false, 0, (Buffer) alphaBuffer);
        GLES20.glEnableVertexAttribArray(this.LJ);
        GLES20.glEnableVertexAttribArray(this.LJFF);
        GLES20.glEnableVertexAttribArray(this.LJI);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisable(3042);
    }

    public static void LIZIZ(Rect rect, ByteBuffer byteBuffer, boolean z) {
        float[] fArr;
        byteBuffer.clear();
        if (z) {
            fArr = new float[]{rect.getX(), rect.getY() + rect.getHeight(), rect.getX(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight(), rect.getX() + rect.getWidth(), rect.getY()};
        } else {
            fArr = new float[]{rect.getX(), rect.getY(), rect.getX(), rect.getY() + rect.getHeight(), rect.getX() + rect.getWidth(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight()};
        }
        for (float f : fArr) {
            byteBuffer.putFloat(f);
        }
        byteBuffer.flip();
    }

    public static void LIZJ(Rect rect, ByteBuffer byteBuffer, boolean z) {
        float[] fArr;
        if (z) {
            fArr = new float[]{rect.getX(), rect.getY() + rect.getHeight(), rect.getX(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight(), rect.getX(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY()};
        } else {
            fArr = new float[]{rect.getX(), rect.getY(), rect.getX(), rect.getY() + rect.getHeight(), rect.getX() + rect.getWidth(), rect.getY(), rect.getX() + rect.getWidth(), rect.getY(), rect.getX(), rect.getY() + rect.getHeight(), rect.getX() + rect.getWidth(), rect.getY() + rect.getHeight()};
        }
        for (float f : fArr) {
            byteBuffer.putFloat(f);
        }
    }

    public C2354751Gzm(int i, int i2, int i3, int i4) {
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = i4;
    }
}
