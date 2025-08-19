package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407770Fs4 {
    public final List<User> LIZ;
    public long LIZIZ;
    public boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407770Fs4)) {
            return false;
        }
        C407770Fs4 c407770Fs4 = (C407770Fs4) obj;
        return Intrinsics.areEqual(this.LIZ, c407770Fs4.LIZ) && this.LIZIZ == c407770Fs4.LIZIZ && this.LIZJ == c407770Fs4.LIZJ;
    }

    public final int hashCode() {
        List<User> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchResultCacheItem(userList=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407770Fs4() {
        this(null, 0L, true);
    }

    public C407770Fs4(List<User> list, long j, boolean z) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = z;
    }
}
