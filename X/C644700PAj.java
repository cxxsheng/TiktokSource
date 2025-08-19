package X;

import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644700PAj {
    public static final boolean LIZJ(IByteRtcVideoFrame iByteRtcVideoFrame) {
        Intrinsics.checkNotNullParameter(iByteRtcVideoFrame, "<this>");
        return Intrinsics.areEqual(iByteRtcVideoFrame.getPixelFormat(), IByteRtcVideoFrame.PixelFormat.TEXTURE_OES.getStringValue());
    }

    public static final boolean LIZIZ(IByteRtcVideoFrame iByteRtcVideoFrame) {
        Intrinsics.checkNotNullParameter(iByteRtcVideoFrame, "<this>");
        String pixelFormat = iByteRtcVideoFrame.getPixelFormat();
        if (Intrinsics.areEqual(pixelFormat, IByteRtcVideoFrame.PixelFormat.TEXTURE_2D.getStringValue()) || Intrinsics.areEqual(pixelFormat, IByteRtcVideoFrame.PixelFormat.TEXTURE_OES.getStringValue())) {
            return true;
        }
        return false;
    }

    public static final String LIZ(IByteRtcVideoFrame iByteRtcVideoFrame) {
        Intrinsics.checkNotNullParameter(iByteRtcVideoFrame, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pixelFormat = ");
        sb.append(iByteRtcVideoFrame.getPixelFormat());
        sb.append(", width = ");
        sb.append(iByteRtcVideoFrame.getWidth());
        sb.append(", height = ");
        sb.append(iByteRtcVideoFrame.getHeight());
        sb.append(", textureId = ");
        sb.append(iByteRtcVideoFrame.getTextureId());
        sb.append(", timestampUs = ");
        sb.append(iByteRtcVideoFrame.getTimestampUs());
        return StringBuilderCache.release(sb);
    }
}
