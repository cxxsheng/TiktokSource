package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jxU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305130jxU<T> {
    public final int LIZ;
    public final List<T> LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1305130jxU)) {
            return false;
        }
        C1305130jxU c1305130jxU = (C1305130jxU) obj;
        return this.LIZ == c1305130jxU.LIZ && Intrinsics.areEqual(this.LIZIZ, c1305130jxU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1305130jxU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1305130jxU.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdapterNotifyModel(notifyType=");
        sb.append(this.LIZ);
        sb.append(", dataList=");
        sb.append(this.LIZIZ);
        sb.append(", var1=");
        sb.append(this.LIZJ);
        sb.append(", var2=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1305130jxU(int i, List list, Integer num, int i2) {
        this(i, (i2 & 4) != 0 ? null : num, (Integer) null, list);
    }

    public C1305130jxU(int i, Integer num, Integer num2, List dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.LIZ = i;
        this.LIZIZ = dataList;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
