package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2030907qi {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2030907qi)) {
            return false;
        }
        C2030907qi c2030907qi = (C2030907qi) obj;
        return Intrinsics.areEqual(this.LIZ, c2030907qi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2030907qi.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardPosition(positionInData=");
        sb.append(this.LIZ);
        sb.append(", feedStartIndex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2030907qi() {
        this(null, null);
    }

    public C2030907qi(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
