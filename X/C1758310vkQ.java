package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758310vkQ {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758310vkQ)) {
            return false;
        }
        C1758310vkQ c1758310vkQ = (C1758310vkQ) obj;
        return this.LIZ == c1758310vkQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1758310vkQ.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyMonitorParams(scene=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758310vkQ(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
