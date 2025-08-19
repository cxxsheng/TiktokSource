package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962490b2q {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962490b2q)) {
            return false;
        }
        C962490b2q c962490b2q = (C962490b2q) obj;
        return this.LIZ == c962490b2q.LIZ && Intrinsics.areEqual(this.LIZIZ, c962490b2q.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECTabInfo(position=");
        sb.append(this.LIZ);
        sb.append(", tabType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C962490b2q(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
