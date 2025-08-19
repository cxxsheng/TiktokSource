package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20556415Pb implements C15PC {
    public final C15SJ LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20556415Pb)) {
            return false;
        }
        C20556415Pb c20556415Pb = (C20556415Pb) obj;
        return Intrinsics.areEqual(this.LIZ, c20556415Pb.LIZ) && this.LIZIZ == c20556415Pb.LIZIZ;
    }

    public final int hashCode() {
        C15SJ c15sj = this.LIZ;
        return ((c15sj == null ? 0 : c15sj.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListState(commentListInfo=");
        sb.append(this.LIZ);
        sb.append(", needScrollToFirst=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20556415Pb(C15SJ c15sj, boolean z) {
        this.LIZ = c15sj;
        this.LIZIZ = z;
    }
}
