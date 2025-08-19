package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mTP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401800mTP {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401800mTP)) {
            return false;
        }
        C1401800mTP c1401800mTP = (C1401800mTP) obj;
        return Intrinsics.areEqual(this.LIZ, c1401800mTP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1401800mTP.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIState(aid=");
        sb.append(this.LIZ);
        sb.append(", insertUid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1401800mTP(String aid, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = str;
    }
}
