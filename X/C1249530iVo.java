package X;

import com.bytedance.timon.log.model.TimonLog;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "archive")
/* renamed from: X.0iVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249530iVo {
    public static TimonLog LIZ(byte[] bArr, C1249250iVM c1249250iVM) {
        boolean z;
        ByteBuffer buffer = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(buffer, "buffer");
        int i = buffer.getInt();
        long j = buffer.getLong();
        long j2 = (j >>> 4) & 8796093022207L;
        int iLIZ = c1249250iVM.LIZ(((int) ((j >>> 47) & 1023)) - 1);
        if (((j >>> 57) & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        return new TimonLog(TimonLog.LogType.ShieldFilter, j2, iLIZ, z, null, i, 0, 0, 1960);
    }
}
