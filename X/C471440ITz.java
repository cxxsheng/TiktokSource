package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ITz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471440ITz extends CommentChangeEvent {
    public final int LIZIZ;

    public final Object[] LIZLLL() {
        return new Object[]{Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471440ITz) {
            return CheckNpe.checkEqual(((C471440ITz) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$RemoveAllItemsByType:%s", LIZLLL());
    }

    public C471440ITz(int i) {
        super(null);
        this.LIZIZ = i;
    }
}
