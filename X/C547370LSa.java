package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547370LSa {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547370LSa)) {
            return false;
        }
        C547370LSa c547370LSa = (C547370LSa) obj;
        return Intrinsics.areEqual(this.LIZ, c547370LSa.LIZ) && this.LIZIZ == c547370LSa.LIZIZ && this.LIZJ == c547370LSa.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FavRequestData(uid=");
        sb.append(this.LIZ);
        sb.append(", maxCursor=");
        sb.append(this.LIZIZ);
        sb.append(", reqCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C547370LSa(String str, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
