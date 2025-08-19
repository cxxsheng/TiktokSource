package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401780mTN {
    public final boolean LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401780mTN)) {
            return false;
        }
        C1401780mTN c1401780mTN = (C1401780mTN) obj;
        return this.LIZ == c1401780mTN.LIZ && Intrinsics.areEqual(this.LIZIZ, c1401780mTN.LIZIZ) && this.LIZJ == c1401780mTN.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentBrowseDialogEvent(onDismiss=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", playUvCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1401780mTN(boolean z, String str, long j) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
