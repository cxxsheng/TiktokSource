package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lX5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365640lX5 {
    public final C1402430mUQ LIZ;
    public final String LIZIZ;

    public C1365640lX5() {
        this((C1402430mUQ) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1365640lX5)) {
            return false;
        }
        C1365640lX5 c1365640lX5 = (C1365640lX5) obj;
        return Intrinsics.areEqual(this.LIZ, c1365640lX5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1365640lX5.LIZIZ);
    }

    public final int hashCode() {
        C1402430mUQ c1402430mUQ = this.LIZ;
        int iHashCode = (c1402430mUQ == null ? 0 : c1402430mUQ.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeleteMyMomentFeedEvent(momentModel=");
        sb.append(this.LIZ);
        sb.append(", publishId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1365640lX5(C1402430mUQ c1402430mUQ, int i) {
        this((i & 1) != 0 ? null : c1402430mUQ, (String) null);
    }

    public C1365640lX5(C1402430mUQ c1402430mUQ, String str) {
        this.LIZ = c1402430mUQ;
        this.LIZIZ = str;
    }
}
