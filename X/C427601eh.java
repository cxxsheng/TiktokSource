package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427601eh {
    public final int LIZ;
    public final List<Aweme> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427601eh)) {
            return false;
        }
        C427601eh c427601eh = (C427601eh) obj;
        return this.LIZ == c427601eh.LIZ && Intrinsics.areEqual(this.LIZIZ, c427601eh.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<Aweme> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterCommentCardData(curIndex=");
        sb.append(this.LIZ);
        sb.append(", awemes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C427601eh(int i, List<? extends Aweme> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
