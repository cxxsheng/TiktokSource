package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20558015Pr implements C15PC {
    public final C15Q7 LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20558015Pr) && Intrinsics.areEqual(this.LIZ, ((C20558015Pr) obj).LIZ);
    }

    public final int hashCode() {
        C15Q7 c15q7 = this.LIZ;
        if (c15q7 == null) {
            return 0;
        }
        return c15q7.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTagState(commentHeadV0=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20558015Pr(C15Q7 c15q7) {
        this.LIZ = c15q7;
    }
}
