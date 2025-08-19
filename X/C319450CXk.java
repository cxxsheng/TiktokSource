package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319450CXk {
    public final Integer LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319450CXk)) {
            return false;
        }
        C319450CXk c319450CXk = (C319450CXk) obj;
        return Intrinsics.areEqual(this.LIZ, c319450CXk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319450CXk.LIZIZ) && this.LIZJ == c319450CXk.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DURParam(delIndex=");
        sb.append(this.LIZ);
        sb.append(", delWrappedAid=");
        sb.append(this.LIZIZ);
        sb.append(", delNotCallback=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319450CXk(Integer num, String str, boolean z) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = z;
    }
}
