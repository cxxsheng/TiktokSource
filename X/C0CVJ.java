package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVJ {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVJ)) {
            return false;
        }
        C0CVJ c0cvj = (C0CVJ) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvj.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StreakPetSpaceBizData(status=");
        sb.append(this.LIZ);
        sb.append(", widgetState=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVJ() {
        this(null, null);
    }

    public C0CVJ(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
