package X;

import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477570oRc implements InterfaceC644720PAl {
    public final IByteRtcVideoFrame LIZ;
    public ByteBuffer LIZIZ;

    @Override // X.InterfaceC644720PAl
    public final IByteRtcVideoFrame LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC644720PAl
    public final ByteBuffer LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XplayVideoFrame(");
        sb.append(C644700PAj.LIZ(this.LIZ));
        sb.append(", yuvI420Buffer = ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1477570oRc(IByteRtcVideoFrame rtcVideoFrame) {
        Intrinsics.checkNotNullParameter(rtcVideoFrame, "rtcVideoFrame");
        this.LIZ = rtcVideoFrame;
    }
}
