package X;

import com.bytedance.timon.log.model.TimonLog;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "archive")
/* renamed from: X.0iVr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249560iVr {
    public static TimonLog LIZ(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 4, 8);
        Intrinsics.checkExpressionValueIsNotNull(byteBufferWrap, "ByteBuffer.wrap(src, 4, 8)");
        return new TimonLog(TimonLog.LogType.Group, 0L, 0, false, null, (int) (byteBufferWrap.getLong() >>> 4), 0, 0, 1982);
    }
}
