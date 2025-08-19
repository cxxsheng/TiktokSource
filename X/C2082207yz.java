package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082207yz {
    public final Long LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2082207yz)) {
            return false;
        }
        C2082207yz c2082207yz = (C2082207yz) obj;
        return Intrinsics.areEqual(this.LIZ, c2082207yz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2082207yz.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FileMessageUnCollectEvent(convId=");
        sb.append(this.LIZ);
        sb.append(", fileId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2082207yz(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
