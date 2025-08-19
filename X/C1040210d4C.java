package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d4C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040210d4C implements InterfaceC961310b0w {
    public final TranslateStatus LIZ;
    public final CommentItemViewState LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040210d4C)) {
            return false;
        }
        C1040210d4C c1040210d4C = (C1040210d4C) obj;
        return this.LIZ == c1040210d4C.LIZ && Intrinsics.areEqual(this.LIZIZ, c1040210d4C.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentItemViewState commentItemViewState = this.LIZIZ;
        return iHashCode + (commentItemViewState == null ? 0 : commentItemViewState.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TranslateStateState(state=");
        sb.append(this.LIZ);
        sb.append(", commentItem=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1040210d4C(CommentItemViewState commentItemViewState, TranslateStatus state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = commentItemViewState;
    }
}
