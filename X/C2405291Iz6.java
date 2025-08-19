package X;

import android.opengl.EGLContext;
import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.bytedance.cloudplay.common.model.VideoFrame;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2405291Iz6 implements IByteRtcVideoFrame {
    public final VideoFrame LIZ;

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final String LIZ() {
        return this.LIZ.getSEIInfo();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final String getColorSpace() {
        return this.LIZ.getColorSpace();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final EGLContext getEglContext() {
        return this.LIZ.getEGLContext();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final int getHeight() {
        return this.LIZ.getHeight();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final ByteBuffer getI420ByteBuffer() {
        return this.LIZ.getI420ByteBuffer();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final int getRotation() {
        return this.LIZ.getRotation();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final int getTextureId() {
        return this.LIZ.getTextureID();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final float[] getTextureMatrix() {
        return this.LIZ.getTextureMatrix();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final long getTimestampUs() {
        return this.LIZ.getTimeStampUs();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final int getWidth() {
        return this.LIZ.getWidth();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final void release() {
        this.LIZ.release();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final void retain() {
        this.LIZ.retain();
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final String getPixelFormat() {
        String pixelFormat = this.LIZ.getPixelFormat();
        if (pixelFormat == null) {
            return "";
        }
        return pixelFormat;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final ByteBuffer getPlaneData(int i) {
        return this.LIZ.getPlaneData(i);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame
    public final int getPlaneStride(int i) {
        return this.LIZ.getPlaneStride(i);
    }

    public C2405291Iz6(VideoFrame original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
