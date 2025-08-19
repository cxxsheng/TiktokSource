package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032030cr0 {
    public final String LIZ;
    public final CommentRoot<?> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032030cr0)) {
            return false;
        }
        C1032030cr0 c1032030cr0 = (C1032030cr0) obj;
        return Intrinsics.areEqual(this.LIZ, c1032030cr0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032030cr0.LIZIZ) && this.LIZJ == c1032030cr0.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CommentRoot<?> commentRoot = this.LIZIZ;
        return ((iHashCode + (commentRoot != null ? commentRoot.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListMergeParam(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", commentRoot=");
        sb.append(this.LIZIZ);
        sb.append(", useSingleTab=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032030cr0(CommentRoot commentRoot, String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = commentRoot;
        this.LIZJ = z;
    }
}
