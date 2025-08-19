package X;

import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0r4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578840r4x {
    public static final String LIZ(Throwable th) {
        if (th == null) {
            return "unknown";
        }
        if (th instanceof ApiServerException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("api error, code is ");
            ApiServerException apiServerException = (ApiServerException) th;
            sb.append(apiServerException.getErrorCode());
            sb.append(", prompts is ");
            sb.append(apiServerException.getPrompt());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("message is ");
        sb2.append(th.getMessage());
        return StringBuilderCache.release(sb2);
    }
}
