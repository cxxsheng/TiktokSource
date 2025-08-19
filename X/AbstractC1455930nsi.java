package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0nsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1455930nsi {
    public final String LIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public AbstractC1455930nsi(String str) {
        this.LIZ = str;
    }
}
