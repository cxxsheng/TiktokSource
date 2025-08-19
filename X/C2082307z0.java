package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2082307z0 {
    public final int LIZ = 16;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2082307z0)) {
            return false;
        }
        C2082307z0 c2082307z0 = (C2082307z0) obj;
        return this.LIZ == c2082307z0.LIZ && Intrinsics.areEqual(this.LIZIZ, c2082307z0.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileChangeTabEvent(tab=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2082307z0(String str) {
        this.LIZIZ = str;
    }
}
