package X;

import com.bytedance.android.shopping.commentv3.data.CommentCachePool;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15SW {
    public int LIZ;
    public CommentResponse LIZIZ;
    public Function2<? super Boolean, ? super CommentResponse, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15SW)) {
            return false;
        }
        C15SW c15sw = (C15SW) obj;
        return this.LIZ == c15sw.LIZ && Intrinsics.areEqual(this.LIZIZ, c15sw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15sw.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        CommentResponse commentResponse = this.LIZIZ;
        int iHashCode = (i + (commentResponse == null ? 0 : commentResponse.hashCode())) * 31;
        Function2<? super Boolean, ? super CommentResponse, Unit> function2 = this.LIZJ;
        return iHashCode + (function2 != null ? function2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentRspCache(requestStatus=");
        sb.append(this.LIZ);
        sb.append(", response=");
        sb.append(this.LIZIZ);
        sb.append(", waitingCallback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C15SW() {
        this(CommentCachePool.RequestStatus.STATUS_DEFAULT.getStatus(), null, null);
    }

    public C15SW(int i, CommentResponse commentResponse, Function2<? super Boolean, ? super CommentResponse, Unit> function2) {
        this.LIZ = i;
        this.LIZIZ = commentResponse;
        this.LIZJ = function2;
    }
}
