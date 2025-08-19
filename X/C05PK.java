package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05PK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05PK {
    public final int LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05PK)) {
            return false;
        }
        C05PK c05pk = (C05PK) obj;
        return this.LIZ == c05pk.LIZ && Intrinsics.areEqual(this.LIZIZ, c05pk.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Object obj = this.LIZIZ;
        return i + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TypePoiStruct(type=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05PK(int i, Object obj) {
        this.LIZ = i;
        this.LIZIZ = obj;
    }
}
