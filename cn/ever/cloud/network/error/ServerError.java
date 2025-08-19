package cn.ever.cloud.network.error;

import cn.ever.cloud.network.entity.NResponse;
import cn.ever.cloud.utils.error.EpError;
import cn.ever.cloud.utils.error.ErrorCode;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ServerError extends EpError {
    public static final Companion Companion = new Companion();
    public final int statusCode;

    @Override // cn.ever.cloud.utils.error.EpError
    public void onSendMonitor() {
        MonitorKit.INSTANCE.epError("serverError", String.valueOf(getCode()), getDetailMessage());
    }

    @Override // cn.ever.cloud.utils.error.EpError, java.lang.Throwable
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerError(statusCode=");
        sb.append(this.statusCode);
        sb.append(", code=");
        sb.append(getCode());
        sb.append(", detailMessage='");
        sb.append(getDetailMessage());
        sb.append("'), ");
        sb.append(superToString());
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final ServerError serverInternal(int i) {
            return new ServerError(i, ErrorCode.SERVER_INTERNAL);
        }

        public final ServerError fromResponse(int i, NResponse resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            int i2 = resp.code;
            String str = resp.message;
            Intrinsics.checkNotNullExpressionValue(str, "resp.message");
            return new ServerError(i, i2, str, resp.message);
        }

        public final ServerError fromCode(int i, int i2) {
            ErrorCode errorCodeFindByCode = ErrorCode.Companion.findByCode(i2);
            if (errorCodeFindByCode != null) {
                return new ServerError(i, errorCodeFindByCode);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot find ErrorCode for code: ");
            sb.append(i2);
            return new ServerError(i, i2, StringBuilderCache.release(sb), "服务器错误");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ServerError(int i, ErrorCode errorCode) {
        this(i, errorCode.getCode(), errorCode.getMessage(), errorCode.getMessage());
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerError(int i, int i2, String detailMessage, String str) {
        super(i2, detailMessage, str);
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.statusCode = i;
    }
}
