package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610890Nqu {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C610890Nqu)) {
            return false;
        }
        C610890Nqu c610890Nqu = (C610890Nqu) obj;
        return Intrinsics.areEqual(this.LIZ, c610890Nqu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c610890Nqu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c610890Nqu.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowLayoutTypeEntity(userId=");
        sb.append(this.LIZ);
        sb.append(", secAuthorId=");
        sb.append(this.LIZIZ);
        sb.append(", layout=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C610890Nqu(String userId, String secAuthorId, Integer num) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.LIZ = userId;
        this.LIZIZ = secAuthorId;
        this.LIZJ = num;
    }
}
