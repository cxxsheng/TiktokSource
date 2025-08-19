package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.services.header.CommentAnchorViewTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060770dbM extends AbstractC1060810dbQ {
    public final CommentAnchorViewTag LIZ;
    public final View LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060770dbM)) {
            return false;
        }
        C1060770dbM c1060770dbM = (C1060770dbM) obj;
        return this.LIZ == c1060770dbM.LIZ && Intrinsics.areEqual(this.LIZIZ, c1060770dbM.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        return iHashCode + (view == null ? 0 : view.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnClickEvent(clickTag=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060770dbM(View view, CommentAnchorViewTag clickTag) {
        Intrinsics.checkNotNullParameter(clickTag, "clickTag");
        this.LIZ = clickTag;
        this.LIZIZ = view;
    }
}
