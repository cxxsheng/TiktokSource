package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036730cya {
    public final Comment LIZ;
    public final int LIZIZ;
    public final Function1<String, Unit> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1036730cya)) {
            return false;
        }
        C1036730cya c1036730cya = (C1036730cya) obj;
        return Intrinsics.areEqual(this.LIZ, c1036730cya.LIZ) && this.LIZIZ == c1036730cya.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1036730cya.LIZJ);
    }

    public final int hashCode() {
        Comment comment = this.LIZ;
        int iHashCode = (((comment == null ? 0 : comment.hashCode()) * 31) + this.LIZIZ) * 31;
        Function1<String, Unit> function1 = this.LIZJ;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongClickParam(comment=");
        sb.append(this.LIZ);
        sb.append(", multiImageIndex=");
        sb.append(this.LIZIZ);
        sb.append(", itemAction=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1036730cya(Comment comment, int i, Function1<? super String, Unit> function1) {
        this.LIZ = comment;
        this.LIZIZ = i;
        this.LIZJ = function1;
    }
}
