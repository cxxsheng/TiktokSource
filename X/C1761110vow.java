package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761110vow {
    public static int LIZ(long j) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.putLong(j);
        byte[] bArrArray = byteBufferAllocate.array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
        int i = -2128831035;
        for (byte b : bArrArray) {
            i = (i * 16777619) ^ (b & 255);
        }
        if (i < 0) {
            if (i == Integer.MIN_VALUE) {
                return UserPublishActiveness.INVALID_VALUE;
            }
            return -i;
        }
        return i;
    }
}
