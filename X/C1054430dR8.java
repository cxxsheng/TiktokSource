package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054430dR8 {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054430dR8)) {
            return false;
        }
        C1054430dR8 c1054430dR8 = (C1054430dR8) obj;
        return this.LIZ == c1054430dR8.LIZ && Intrinsics.areEqual(this.LIZIZ, c1054430dR8.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAttachConversationParams(isWithGroupShare=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1054430dR8(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
