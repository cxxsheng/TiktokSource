package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;

/* renamed from: X.0aHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933140aHV {
    public final RefreshMethod LIZ;
    public final RefreshType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C933140aHV)) {
            return false;
        }
        C933140aHV c933140aHV = (C933140aHV) obj;
        return this.LIZ == c933140aHV.LIZ && this.LIZIZ == c933140aHV.LIZIZ;
    }

    public final int hashCode() {
        RefreshMethod refreshMethod = this.LIZ;
        int iHashCode = (refreshMethod == null ? 0 : refreshMethod.hashCode()) * 31;
        RefreshType refreshType = this.LIZIZ;
        return iHashCode + (refreshType != null ? refreshType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTabFeedChannelUIStateInfo(refreshMethod=");
        sb.append(this.LIZ);
        sb.append(", refreshType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C933140aHV() {
        this(null, null);
    }

    public C933140aHV(RefreshMethod refreshMethod, RefreshType refreshType) {
        this.LIZ = refreshMethod;
        this.LIZIZ = refreshType;
    }
}
