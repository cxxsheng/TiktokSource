package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAS<T> {
    public final T LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0MAS() {
        this((Aweme) null, (Integer) (0 == true ? 1 : 0), 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MAS)) {
            return false;
        }
        C0MAS c0mas = (C0MAS) obj;
        return Intrinsics.areEqual(this.LIZ, c0mas.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0mas.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mas.LIZJ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenShareStatusModel(res=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(", progress=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MAS(T t2, Integer num, Integer num2) {
        this.LIZ = t2;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }

    public /* synthetic */ C0MAS(Aweme aweme, Integer num, int i) {
        this((i & 1) != 0 ? null : aweme, (i & 2) != 0 ? null : num, (Integer) null);
    }
}
