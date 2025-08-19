package X;

import com.bytedance.timon.log.model.TimonLog;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "archive")
/* renamed from: X.0iVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249550iVq {
    public static TimonLog LIZ(byte[] bArr) {
        ByteBuffer buffer = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(buffer, "buffer");
        int i = buffer.getInt();
        long j = buffer.getLong();
        return new TimonLog(TimonLog.LogType.AppLaunch, (j >>> 4) & 8796093022207L, 0, false, null, (int) ((i << 17) | (j >>> 47)), 0, 0, 1980);
    }
}
