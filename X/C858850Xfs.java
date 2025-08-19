package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xfs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858850Xfs {
    public final Aweme LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C858850Xfs)) {
            return false;
        }
        C858850Xfs c858850Xfs = (C858850Xfs) obj;
        return Intrinsics.areEqual(this.LIZ, c858850Xfs.LIZ) && this.LIZIZ == c858850Xfs.LIZIZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchoolListItem(aweme=");
        sb.append(this.LIZ);
        sb.append(", cardType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C858850Xfs() {
        this(null, 0);
    }

    public C858850Xfs(Aweme aweme, int i) {
        this.LIZ = aweme;
        this.LIZIZ = i;
    }
}
