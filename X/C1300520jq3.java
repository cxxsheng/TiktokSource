package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1300520jq3 {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1300520jq3)) {
            return false;
        }
        C1300520jq3 c1300520jq3 = (C1300520jq3) obj;
        return Intrinsics.areEqual(this.LIZ, c1300520jq3.LIZ) && this.LIZIZ == c1300520jq3.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Source(aid=");
        sb.append(this.LIZ);
        sb.append(", vid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1300520jq3(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
