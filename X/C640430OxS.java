package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.video.YuvHelper;
import com.ss.bytertc.engine.video.IVideoFrame;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640430OxS {
    public final boolean LIZ;
    public ByteBuffer LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public C640430OxS(boolean z) {
        this.LIZ = z;
    }

    public final ByteBuffer LIZ(IVideoFrame videoFrame) {
        ByteBuffer byteBufferAllocateDirect;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        int iWidth = videoFrame.width();
        int iHeight = videoFrame.height();
        int i = (iWidth * iHeight) + (((iWidth + 1) / 2) * ((iHeight + 1) / 2) * 2);
        if (this.LIZ) {
            if (iWidth != this.LIZJ || iHeight != this.LIZLLL || this.LIZIZ == null) {
                this.LIZIZ = ByteBuffer.allocateDirect(i);
                this.LIZJ = iWidth;
                this.LIZLLL = iHeight;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use VideoFrameOpt width=");
                sb.append(iWidth);
                sb.append(" height=");
                sb.append(iHeight);
                C0P9S.LIZJ("VideoFrameByteBufferProxy", StringBuilderCache.release(sb));
            }
            ByteBuffer byteBuffer = this.LIZIZ;
            if (byteBuffer != null) {
                byteBuffer.clear();
            }
            byteBufferAllocateDirect = this.LIZIZ;
            if (byteBufferAllocateDirect == null) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(bufferSize)");
            }
        } else {
            byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
            Intrinsics.checkNotNullExpressionValue(byteBufferAllocateDirect, "allocateDirect(bufferSize)");
        }
        YuvHelper.I420Copy(videoFrame.planeData(0), videoFrame.planeStride(0), videoFrame.planeData(1), videoFrame.planeStride(1), videoFrame.planeData(2), videoFrame.planeStride(2), byteBufferAllocateDirect, iWidth, iHeight);
        byteBufferAllocateDirect.position(0);
        return byteBufferAllocateDirect;
    }
}
