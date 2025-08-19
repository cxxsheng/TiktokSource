package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749060vVV {
    public final int LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1749060vVV)) {
            return false;
        }
        C1749060vVV c1749060vVV = (C1749060vVV) obj;
        return this.LIZ == c1749060vVV.LIZ && Intrinsics.areEqual(this.LIZIZ, c1749060vVV.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagData(tagType=");
        sb.append(this.LIZ);
        sb.append(", tagInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1749060vVV(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }
}
