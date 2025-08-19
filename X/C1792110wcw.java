package X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792110wcw {
    public final ByteBuffer LIZ;

    public C1792110wcw(ByteBuffer buffer) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        this.LIZ = buffer;
        buffer.order(ByteOrder.LITTLE_ENDIAN);
    }
}
