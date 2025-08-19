package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C608802Ix {
    public final long LIZ;
    public final HashMap<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608802Ix)) {
            return false;
        }
        C608802Ix c608802Ix = (C608802Ix) obj;
        return this.LIZ == c608802Ix.LIZ && Intrinsics.areEqual(this.LIZIZ, c608802Ix.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        HashMap<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingPathParam(songId=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C608802Ix(long j, HashMap<String, String> map) {
        this.LIZ = j;
        this.LIZIZ = map;
    }
}
