package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19445810vl {
    public final int LIZ;
    public final User LIZIZ;
    public final User LIZJ;

    public C19445810vl() {
        this(0, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19445810vl)) {
            return false;
        }
        C19445810vl c19445810vl = (C19445810vl) obj;
        return this.LIZ == c19445810vl.LIZ && Intrinsics.areEqual(this.LIZIZ, c19445810vl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19445810vl.LIZJ) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        User user = this.LIZIZ;
        int iHashCode = (i + (user == null ? 0 : user.hashCode())) * 31;
        User user2 = this.LIZJ;
        return (iHashCode + (user2 == null ? 0 : user2.hashCode())) * 31;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdapterItem(type=");
        sb.append(this.LIZ);
        sb.append(", mLikeUser=");
        sb.append(this.LIZIZ);
        sb.append(", mRecommendUser=");
        sb.append(this.LIZJ);
        sb.append(", mNoDiggOrVcdInfoItem=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19445810vl(int i, User user, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        user = (i2 & 2) != 0 ? null : user;
        this.LIZ = i;
        this.LIZIZ = user;
        this.LIZJ = null;
    }
}
