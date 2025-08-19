package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04My, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1128904My extends C1128804Mx {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public C1128904My() {
        this((Integer) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1128904My)) {
            return false;
        }
        C1128904My c1128904My = (C1128904My) obj;
        return Intrinsics.areEqual(this.LIZ, c1128904My.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1128904My.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnPageScrollStateChangedData(state=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1128904My(Integer num, int i) {
        this((i & 1) != 0 ? null : num, (Integer) null);
    }

    public C1128904My(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
