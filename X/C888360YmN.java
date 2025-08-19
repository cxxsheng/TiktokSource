package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0YmN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888360YmN {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchResultId:");
        sb.append(this.LIZ);
        sb.append(" outsideSearchId:");
        sb.append(this.LIZIZ);
        sb.append(" insideSearchId:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
