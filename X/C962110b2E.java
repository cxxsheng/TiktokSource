package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0b2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962110b2E {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SccUrlCheckResult{mSuccess=");
        sb.append(true);
        sb.append(", mMatchRule='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C962110b2E(String str) {
        this.LIZ = str;
    }
}
