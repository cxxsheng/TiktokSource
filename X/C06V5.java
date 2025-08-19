package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06V5, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06V5 {
    public final int LIZ;
    public final C06V3 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C06V5)) {
            return false;
        }
        C06V5 c06v5 = (C06V5) obj;
        return this.LIZ == c06v5.LIZ && Intrinsics.areEqual(this.LIZIZ, c06v5.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C06V3 c06v3 = this.LIZIZ;
        return i + (c06v3 == null ? 0 : c06v3.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfficialInspectorData(type=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C06V5(int i, C06V3 c06v3) {
        this.LIZ = i;
        this.LIZIZ = c06v3;
    }
}
