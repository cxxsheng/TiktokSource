package cn.ever.cloud.utils.error;

import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class EpError extends RuntimeException {
    public final int code;
    public final String detailMessage;
    public final String humanMessage;

    public final int getCode() {
        return this.code;
    }

    public final String getDetailMessage() {
        return this.detailMessage;
    }

    public final String getHumanMessage() {
        return this.humanMessage;
    }

    public final String superToString() {
        return super.toString();
    }

    public void onSendMonitor() {
        MonitorKit.INSTANCE.epError("epError", String.valueOf(this.code), this.detailMessage);
    }

    @Override // java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpError(code=");
        sb.append(this.code);
        sb.append(", detailMessage='");
        sb.append(this.detailMessage);
        sb.append("', humanMessage='");
        sb.append(this.humanMessage);
        sb.append("'), ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpError(int i, String detailMessage, String str) {
        super(detailMessage);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.code = i;
        this.detailMessage = detailMessage;
        this.humanMessage = str == null ? "其他异常错误" : str;
        onSendMonitor();
    }
}
