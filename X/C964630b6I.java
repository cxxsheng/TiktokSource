package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964630b6I {
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;

    public C964630b6I() {
        this(null, null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964630b6I)) {
            return false;
        }
        C964630b6I c964630b6I = (C964630b6I) obj;
        return Intrinsics.areEqual(this.LIZ, c964630b6I.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964630b6I.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964630b6I.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconSource(resId=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(", failBack=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964630b6I(Integer num, String str, Integer num2, int i) {
        num = (i & 1) != 0 ? null : num;
        str = (i & 2) != 0 ? null : str;
        num2 = (i & 4) != 0 ? null : num2;
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
    }
}
