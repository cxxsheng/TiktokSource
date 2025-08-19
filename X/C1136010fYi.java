package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136010fYi {
    public final int LIZ;
    public final String LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136010fYi)) {
            return false;
        }
        C1136010fYi c1136010fYi = (C1136010fYi) obj;
        return this.LIZ == c1136010fYi.LIZ && Intrinsics.areEqual(this.LIZIZ, c1136010fYi.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerData(duration=");
        sb.append(this.LIZ);
        sb.append(", business=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1136010fYi(int i) {
        this.LIZ = i;
    }
}
