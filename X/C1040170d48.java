package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d48, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040170d48 implements InterfaceC961310b0w {
    public final int LIZ;
    public final TranslateStatus LIZIZ;
    public final CommentItemViewState LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1040170d48)) {
            return false;
        }
        C1040170d48 c1040170d48 = (C1040170d48) obj;
        return this.LIZ == c1040170d48.LIZ && this.LIZIZ == c1040170d48.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1040170d48.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        TranslateStatus translateStatus = this.LIZIZ;
        int iHashCode = (i + (translateStatus == null ? 0 : translateStatus.hashCode())) * 31;
        CommentItemViewState commentItemViewState = this.LIZJ;
        return iHashCode + (commentItemViewState != null ? commentItemViewState.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TranslateState(visibility=");
        sb.append(this.LIZ);
        sb.append(", state=");
        sb.append(this.LIZIZ);
        sb.append(", commentItem=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1040170d48(int i, TranslateStatus translateStatus, CommentItemViewState commentItemViewState) {
        this.LIZ = i;
        this.LIZIZ = translateStatus;
        this.LIZJ = commentItemViewState;
    }
}
