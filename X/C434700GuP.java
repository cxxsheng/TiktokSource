package X;

import com.ss.ttm.player.AudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* renamed from: X.0GuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434700GuP extends AudioProcessor {
    public float LIZ = 1.0f;

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioClose() {
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioOpen(int i, int i2, int i3, int i4) {
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioRelease(int i) {
    }

    @Override // com.ss.ttm.player.AudioProcessor
    public final void audioProcess(ByteBuffer[] byteBufferArr, int i, long j) {
        if (byteBufferArr == null) {
            return;
        }
        FloatBuffer[] floatBufferArr = new FloatBuffer[byteBufferArr.length];
        for (int i2 = 0; i2 < byteBufferArr.length; i2++) {
            ByteBuffer byteBuffer = byteBufferArr[i2];
            if (byteBuffer != null) {
                floatBufferArr[i2] = byteBuffer.order(ByteOrder.nativeOrder()).asFloatBuffer();
                for (int i3 = 0; i3 < i; i3++) {
                    floatBufferArr[i2].put(i3, floatBufferArr[i2].get(i3) * this.LIZ);
                }
            }
        }
    }
}
