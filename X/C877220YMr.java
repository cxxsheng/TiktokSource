package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877220YMr {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C877220YMr)) {
            return false;
        }
        C877220YMr c877220YMr = (C877220YMr) obj;
        return Intrinsics.areEqual(this.LIZ, c877220YMr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c877220YMr.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c877220YMr.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f = this.LIZJ;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverSize(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", ratio=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C877220YMr(Integer num, Integer num2, Float f) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = f;
    }
}
