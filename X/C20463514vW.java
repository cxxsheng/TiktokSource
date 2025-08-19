package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20463514vW {
    public final String LIZ;
    public final Object LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20463514vW)) {
            return false;
        }
        C20463514vW c20463514vW = (C20463514vW) obj;
        return Intrinsics.areEqual(this.LIZ, c20463514vW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20463514vW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20463514vW.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LIZJ;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiffRecord(key=");
        sb.append(this.LIZ);
        sb.append(", before=");
        sb.append(this.LIZIZ);
        sb.append(", after=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20463514vW(String key, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = obj;
        this.LIZJ = obj2;
    }
}
