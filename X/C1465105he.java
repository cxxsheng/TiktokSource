package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05he, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1465105he {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1465105he)) {
            return false;
        }
        C1465105he c1465105he = (C1465105he) obj;
        return Intrinsics.areEqual(this.LIZ, c1465105he.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1465105he.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2FSettingBean(shakeStatus=");
        sb.append(this.LIZ);
        sb.append(", shake24hStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1465105he() {
        this(null, null);
    }

    public C1465105he(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
