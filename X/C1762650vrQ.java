package X;

import android.media.Image;
import com.ss.android.medialib.camera.ImageFrame;
import java.nio.ByteBuffer;

/* renamed from: X.0vrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762650vrQ {
    public final ImageFrame LIZ;

    public C1762650vrQ(ImageFrame imageFrame) {
        this.LIZ = imageFrame;
    }

    public final void LIZ(int[][] iArr, ByteBuffer[] byteBufferArr) {
        Image.Plane[] planeArr;
        C1763380vsb plane = this.LIZ.getPlane();
        if (plane == null || (planeArr = plane.LIZ) == null) {
            return;
        }
        for (int i = 0; i < planeArr.length; i++) {
            ByteBuffer buffer = planeArr[i].getBuffer();
            byteBufferArr[i] = buffer;
            int iRemaining = buffer.remaining();
            int rowStride = planeArr[i].getRowStride();
            if (rowStride <= 0) {
                rowStride = this.LIZ.width;
                C1765120vvP.LIZJ("PlanFrame", "rowStride <= 0");
            }
            int pixelStride = planeArr[i].getPixelStride();
            if (pixelStride <= 0) {
                C1765120vvP.LIZJ("PlanFrame", "pixelStride <= 0");
                pixelStride = 1;
            }
            iArr[i] = new int[]{iRemaining, rowStride, pixelStride};
        }
    }
}
