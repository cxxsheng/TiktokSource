package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ds6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071150ds6 {
    public final Comment LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1071150ds6)) {
            return false;
        }
        C1071150ds6 c1071150ds6 = (C1071150ds6) obj;
        return Intrinsics.areEqual(this.LIZ, c1071150ds6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1071150ds6.LIZIZ);
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        int iHashCode = (comment == null ? 0 : comment.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentFromPollingCardEvent(commentModel=");
        sb.append(this.LIZ);
        sb.append(", searchId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1071150ds6(Comment comment, String str) {
        this.LIZ = comment;
        this.LIZIZ = str;
    }
}
