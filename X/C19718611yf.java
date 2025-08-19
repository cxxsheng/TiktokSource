package X;

import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11yf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19718611yf {
    public static final String LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof CustomApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("请求失败: logId = ");
            CustomApiServerException customApiServerException = (CustomApiServerException) th;
            sb.append(customApiServerException.getXTtLogId());
            sb.append("  msg: ");
            sb.append(customApiServerException.getMessage());
            return StringBuilderCache.release(sb);
        }
        String message = th.getMessage();
        if (message == null) {
            return "";
        }
        return message;
    }
}
