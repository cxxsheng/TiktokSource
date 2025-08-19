package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qpl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569420qpl {
    public final long LIZ;
    public final String LIZIZ;

    public C1569420qpl() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1569420qpl)) {
            return false;
        }
        C1569420qpl c1569420qpl = (C1569420qpl) obj;
        return this.LIZ == c1569420qpl.LIZ && Intrinsics.areEqual(this.LIZIZ, c1569420qpl.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadDownloadMsg(creativeId=");
        sb.append(this.LIZ);
        sb.append(", logExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1569420qpl(int i) {
        this(0L, "");
    }

    public C1569420qpl(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
