package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bz7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998620bz7 {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C998620bz7)) {
            return false;
        }
        C998620bz7 c998620bz7 = (C998620bz7) obj;
        return Intrinsics.areEqual(this.LIZ, c998620bz7.LIZ) && this.LIZIZ == c998620bz7.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedScopeChangeEvent(scopes=");
        sb.append(this.LIZ);
        sb.append(", forceRefresh=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C998620bz7(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
