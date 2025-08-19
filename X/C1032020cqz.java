package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032020cqz {
    public final String LIZ;
    public final String LIZIZ;
    public final User LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1032020cqz)) {
            return false;
        }
        C1032020cqz c1032020cqz = (C1032020cqz) obj;
        return Intrinsics.areEqual(this.LIZ, c1032020cqz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1032020cqz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1032020cqz.LIZJ) && this.LIZLLL == c1032020cqz.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.LIZJ;
        return ((iHashCode2 + (user != null ? user.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowRequestParam(eventType=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", author=");
        sb.append(this.LIZJ);
        sb.append(", isFollow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1032020cqz(User user, String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = user;
        this.LIZLLL = z;
    }
}
