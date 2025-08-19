package X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446100HUn {
    public static final byte[] LIZ(int i, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(byteOrder, "byteOrder");
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(4).order(byteOrder);
        byteBufferOrder.putInt(i);
        byte[] bArrArray = byteBufferOrder.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "allocate(Int.SIZE_BYTES)…der).putInt(this).array()");
        return bArrArray;
    }
}
