package X;

import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P31, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P31 {
    public static C0P2A LIZ(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(source.length);
        byteBufferAllocateDirect.put(source);
        return new C0P2A(byteBufferAllocateDirect);
    }
}
