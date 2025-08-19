package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0HKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443400HKd {
    public final String LIZ;
    public final String LIZIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenObject{token='");
        sb.append(C0VZ8.LJIIIZ(this.LIZ));
        sb.append('\'');
        sb.append(", tsSign='");
        sb.append(C0VZ8.LJIIIZ(this.LIZIZ));
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenObject{token='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", tsSign='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C443400HKd(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
