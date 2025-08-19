package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777030UTi {
    public final boolean LIZ;
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777030UTi)) {
            return false;
        }
        C777030UTi c777030UTi = (C777030UTi) obj;
        return this.LIZ == c777030UTi.LIZ && Intrinsics.areEqual(this.LIZIZ, c777030UTi.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Long l = this.LIZIZ;
        return i + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectData(isCollected=");
        sb.append(this.LIZ);
        sb.append(", collectCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C777030UTi(boolean z, Long l) {
        this.LIZ = z;
        this.LIZIZ = l;
    }
}
