package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19468310zO {
    public long LIZ;
    public boolean LIZIZ;
    public List<? extends User> LIZJ;
    public int LIZLLL;
    public final LogPbBean LJ;

    public C19468310zO() {
        this(null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19468310zO)) {
            return false;
        }
        C19468310zO c19468310zO = (C19468310zO) obj;
        return this.LIZ == c19468310zO.LIZ && this.LIZIZ == c19468310zO.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19468310zO.LIZJ) && this.LIZLLL == c19468310zO.LIZLLL && Intrinsics.areEqual(this.LJ, c19468310zO.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        LogPbBean logPbBean = this.LJ;
        return iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentUpdatePayload(cursor=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(", level=");
        sb.append(this.LIZLLL);
        sb.append(", logPbBean=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19468310zO(List list, int i) {
        list = (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = 0L;
        this.LIZIZ = false;
        this.LIZJ = list;
        this.LIZLLL = 0;
        this.LJ = null;
    }
}
