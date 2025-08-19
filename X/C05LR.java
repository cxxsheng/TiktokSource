package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05LR, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05LR {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public C05LR() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05LR)) {
            return false;
        }
        C05LR c05lr = (C05LR) obj;
        return Intrinsics.areEqual(this.LIZ, c05lr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c05lr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c05lr.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextProperty(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", lineCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C05LR(int i) {
        this(-1, -1, -1);
    }

    public C05LR(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
