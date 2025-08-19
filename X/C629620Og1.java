package X;

import com.bytedance.live.livelink.kmp.api.base.video.VideoDataType;
import com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process.AndroidVideoSubscribeMixerFilterNode;
import com.bytedance.realx.video.YuvHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RendererCommon;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Og1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629620Og1 implements IRenderFilter.FrameCallBack {
    public long LIZ;
    public final /* synthetic */ AndroidVideoSubscribeMixerFilterNode LIZIZ;

    public C629620Og1(AndroidVideoSubscribeMixerFilterNode androidVideoSubscribeMixerFilterNode) {
        this.LIZIZ = androidVideoSubscribeMixerFilterNode;
    }

    @Override // com.ss.avframework.livestreamv2.render.IRenderFilter.FrameCallBack
    public final void onFrameAfterEffect(VideoFrame videoFrame) {
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        final VideoFrame.Buffer buffer = videoFrame.getBuffer();
        if (buffer != null) {
            AndroidVideoSubscribeMixerFilterNode androidVideoSubscribeMixerFilterNode = this.LIZIZ;
            boolean z = false;
            if (buffer instanceof VideoFrame.TextureBuffer) {
                VideoDataType videoDataType = VideoDataType.Texture;
                VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
                int textureId = textureBuffer.getTextureId();
                if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                    z = true;
                }
                C629640Og3 c629640Og3 = new C629640Og3(null, null, textureId, z, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix()));
                int width = textureBuffer.getWidth();
                int height = textureBuffer.getHeight();
                long j = this.LIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("release_task", new Runnable() { // from class: X.0ObV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        buffer.release();
                    }
                });
                C0P0K c0p0k = new C0P0K(false, videoDataType, c629640Og3, width, height, j, linkedHashMap);
                androidVideoSubscribeMixerFilterNode.getClass();
                C0P1U.LIZJ(androidVideoSubscribeMixerFilterNode, c0p0k);
                return;
            }
            if (!(buffer instanceof VideoFrame.I420Buffer)) {
                return;
            }
            VideoFrame.I420Buffer i420 = buffer.toI420();
            int width2 = i420.getWidth();
            int height2 = i420.getHeight();
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((width2 * height2) + (((width2 + 1) / 2) * ((height2 + 1) / 2) * 2));
            YuvHelper.I420Copy(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), byteBufferAllocateDirect, width2, height2);
            byteBufferAllocateDirect.position(0);
            C0P0K c0p0k2 = new C0P0K(false, VideoDataType.I420, new C0P0H(byteBufferAllocateDirect), width2, height2, this.LIZ, new LinkedHashMap());
            androidVideoSubscribeMixerFilterNode.getClass();
            C0P1U.LIZJ(androidVideoSubscribeMixerFilterNode, c0p0k2);
        }
    }
}
