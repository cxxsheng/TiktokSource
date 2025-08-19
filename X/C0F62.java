package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;

/* renamed from: X.0F62, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F62 {
    public final long LIZ;
    public final long LIZIZ;

    public final int hashCode() {
        long j = this.LIZ;
        int i = C0FBA.LJIIIIZZ;
        return (ULong.m2052hashCodeimpl(j) * 31) + ULong.m2052hashCodeimpl(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectionColors(selectionHandleColor=");
        sb.append((Object) C0FBA.LJII(this.LIZ));
        sb.append(", selectionBackgroundColor=");
        sb.append((Object) C0FBA.LJII(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F62)) {
            return false;
        }
        long j = this.LIZ;
        C0F62 c0f62 = (C0F62) obj;
        long j2 = c0f62.LIZ;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && ULong.m2047equalsimpl0(this.LIZIZ, c0f62.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C0F62(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
