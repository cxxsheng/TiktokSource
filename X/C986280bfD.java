package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986280bfD<T> {
    public boolean LIZ = true;
    public final C986290bfE LIZIZ;
    public final T LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C986280bfD)) {
            return false;
        }
        C986280bfD c986280bfD = (C986280bfD) obj;
        return this.LIZ == c986280bfD.LIZ && Intrinsics.areEqual(this.LIZIZ, c986280bfD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c986280bfD.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C986290bfE c986290bfE = this.LIZIZ;
        int iHashCode = (i + (c986290bfE == null ? 0 : c986290bfE.hashCode())) * 31;
        T t2 = this.LIZJ;
        return iHashCode + (t2 != null ? t2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GapWorkerCheckInfo(willBind=");
        sb.append(this.LIZ);
        sb.append(", templateKey=");
        sb.append(this.LIZIZ);
        sb.append(", dataModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C986280bfD(C986290bfE c986290bfE, Object obj) {
        this.LIZIZ = c986290bfE;
        this.LIZJ = obj;
    }
}
