package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132608Gz {
    public final long LIZ;
    public final List<Aweme> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2132608Gz)) {
            return false;
        }
        C2132608Gz c2132608Gz = (C2132608Gz) obj;
        return this.LIZ == c2132608Gz.LIZ && Intrinsics.areEqual(this.LIZIZ, c2132608Gz.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Aweme> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeResult(delaySetData=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2132608Gz(long j, List<Aweme> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
