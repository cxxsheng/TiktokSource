package cn.ever.cloud.sdk.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes6.dex */
public final class EcException extends Exception {
    public final int code;

    public final int getCode() {
        return this.code;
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

    public EcException(int i, String str, Throwable th) {
        super(str, th);
        this.code = i;
    }
}
