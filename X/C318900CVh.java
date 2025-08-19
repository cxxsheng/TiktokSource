package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318900CVh {
    public Integer LIZ;
    public Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C318900CVh)) {
            return false;
        }
        C318900CVh c318900CVh = (C318900CVh) obj;
        return Intrinsics.areEqual(this.LIZ, c318900CVh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318900CVh.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RootMeasureData(widthMeasureSpec=");
        sb.append(this.LIZ);
        sb.append(", heightMeasureSpec=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318900CVh() {
        this(null, null);
    }

    public C318900CVh(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
