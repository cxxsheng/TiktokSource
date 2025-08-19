package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dN5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051920dN5 implements ICommentGroupData {
    public final Long LIZ;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051920dN5)) {
            return false;
        }
        C1051920dN5 c1051920dN5 = (C1051920dN5) obj;
        return Intrinsics.areEqual(this.LIZ, c1051920dN5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1051920dN5.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductGroupData(groupId=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        long jLongValue;
        Long l = this.LIZ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return String.valueOf(jLongValue);
    }

    public C1051920dN5(Long l, Aweme aweme) {
        this.LIZ = l;
        this.LIZIZ = aweme;
    }
}
