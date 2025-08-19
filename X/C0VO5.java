package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0VO5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VO5 {
    public boolean LIZ;
    public Integer LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiddlewareResultData(");
        sb.append(hashCode());
        sb.append("), success: ");
        sb.append(this.LIZ);
        sb.append(", errorCode: ");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg: ");
        sb.append((String) null);
        sb.append(", profileKey: ");
        sb.append((String) null);
        sb.append(", smsCodeKey: ");
        sb.append((String) null);
        sb.append(", extra: ");
        sb.append((Object) null);
        return StringBuilderCache.release(sb);
    }
}
