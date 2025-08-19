package cn.ever.cloud.android.exception;

import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BizException extends Exception {
    public final int code;

    public final int getCode() {
        return this.code;
    }

    private final void onSendMonitor() {
        MonitorKit.INSTANCE.epError("bizException", String.valueOf(this.code), getMessage());
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(getMessage());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BizException(int i, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        onSendMonitor();
    }
}
