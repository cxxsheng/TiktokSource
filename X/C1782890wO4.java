package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wO4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782890wO4 {
    public int LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;

    public C1782890wO4() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1782890wO4)) {
            return false;
        }
        C1782890wO4 c1782890wO4 = (C1782890wO4) obj;
        return this.LIZ == c1782890wO4.LIZ && Intrinsics.areEqual(this.LIZIZ, c1782890wO4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1782890wO4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1782890wO4.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportCallbackParams(code=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", typeId=");
        sb.append(this.LIZJ);
        sb.append(", typeStr=");
        sb.append((Object) this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1782890wO4(int i) {
        this.LIZ = 0;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
