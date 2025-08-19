package X;

import com.bytedance.realx.video.YuvHelper;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RendererCommon;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* renamed from: X.0ObT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C626800ObT implements IRenderFilter.FrameCallBack {
    public long LIZ;
    public final WeakReference<C626810ObU> LIZIZ;

    public C626800ObT(C626810ObU c626810ObU) {
        this.LIZIZ = new WeakReference<>(c626810ObU);
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter.FrameCallBack
    public final void onFrameAfterEffect(VideoFrame videoFrame) {
        C626810ObU c626810ObU = this.LIZIZ.get();
        if (c626810ObU != null) {
            long j = this.LIZ;
            if (videoFrame != null && c626810ObU.LIZJ != null) {
                VideoFrame.Buffer buffer = videoFrame.getBuffer();
                boolean z = false;
                if (buffer instanceof VideoFrame.TextureBuffer) {
                    VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
                    IInputVideoStream iInputVideoStream = c626810ObU.LIZJ;
                    if (iInputVideoStream != null) {
                        int textureId = textureBuffer.getTextureId();
                        if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                            z = true;
                        }
                        iInputVideoStream.pushVideoFrame(textureId, z, textureBuffer.getWidth(), textureBuffer.getHeight(), videoFrame.getRotation(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix()), j / 1000);
                        return;
                    }
                    return;
                }
                if (!(buffer instanceof VideoFrame.I420Buffer)) {
                    return;
                }
                VideoFrame.I420Buffer i420 = buffer.toI420();
                int width = i420.getWidth();
                int height = i420.getHeight();
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((width * height) + (((width + 1) / 2) * ((height + 1) / 2) * 2));
                YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBufferAllocateDirect, width, height);
                byteBufferAllocateDirect.position(0);
                IInputVideoStream iInputVideoStream2 = c626810ObU.LIZJ;
                if (iInputVideoStream2 == null) {
                    return;
                }
                iInputVideoStream2.pushVideoFrame(byteBufferAllocateDirect, width, height, 0, j / 1000);
            }
        }
    }
}
