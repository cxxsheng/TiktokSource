package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407710Fry {
    public final List<User> LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407710Fry)) {
            return false;
        }
        C407710Fry c407710Fry = (C407710Fry) obj;
        return Intrinsics.areEqual(this.LIZ, c407710Fry.LIZ) && this.LIZIZ == c407710Fry.LIZIZ && this.LIZJ == c407710Fry.LIZJ;
    }

    public final int hashCode() {
        List<User> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveSearchUserResultCacheItem(userList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407710Fry() {
        this(null, 0L, true);
    }

    public C407710Fry(List<User> list, long j, boolean z) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
