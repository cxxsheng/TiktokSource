package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072840dup {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1072840dup)) {
            return false;
        }
        C1072840dup c1072840dup = (C1072840dup) obj;
        return Intrinsics.areEqual(this.LIZ, c1072840dup.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1072840dup.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1072840dup.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMediaMessageEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", commentId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1072840dup(String aid, String userId, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = aid;
        this.LIZIZ = userId;
        this.LIZJ = str;
    }
}
