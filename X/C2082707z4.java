package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082707z4 {
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2082707z4) && Intrinsics.areEqual(this.LIZ, ((C2082707z4) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPanelDismissedCallbackParam(commentCount=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2082707z4(Long l) {
        this.LIZ = l;
    }
}
