package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0egp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102600egp {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1102600egp)) {
            return false;
        }
        C1102600egp c1102600egp = (C1102600egp) obj;
        return Intrinsics.areEqual(this.LIZ, c1102600egp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1102600egp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendDiggTaskRequest(taskId=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1102600egp() {
        this("collect_friend_like", null);
    }

    public C1102600egp(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
