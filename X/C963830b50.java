package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b50, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963830b50 {
    public final Boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963830b50)) {
            return false;
        }
        C963830b50 c963830b50 = (C963830b50) obj;
        return Intrinsics.areEqual(this.LIZ, c963830b50.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963830b50.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopTipsFlag(isNeedShow=");
        sb.append(this.LIZ);
        sb.append(", topTabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963830b50(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
