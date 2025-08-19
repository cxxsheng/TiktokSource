package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Fc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C598902Fc {
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;
    public final Object LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C598902Fc)) {
            return false;
        }
        C598902Fc c598902Fc = (C598902Fc) obj;
        return Intrinsics.areEqual(this.LIZ, c598902Fc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c598902Fc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c598902Fc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c598902Fc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Object obj = this.LIZJ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.LIZLLL;
        return iHashCode2 + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsonDiff(path=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", oldValue=");
        sb.append(this.LIZJ);
        sb.append(", newValue=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C598902Fc(String path, String type, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = path;
        this.LIZIZ = type;
        this.LIZJ = obj;
        this.LIZLLL = obj2;
    }
}
