package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SQA {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<C058X> LIZLLL;
    public final List<C058X> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SQA)) {
            return false;
        }
        C0SQA c0sqa = (C0SQA) obj;
        return this.LIZ == c0sqa.LIZ && this.LIZIZ == c0sqa.LIZIZ && this.LIZJ == c0sqa.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0sqa.LIZLLL) && Intrinsics.areEqual(this.LJ, c0sqa.LJ);
    }

    public final int hashCode() {
        return (((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type: ");
        sb.append(this.LIZ);
        sb.append(", position: ");
        sb.append(this.LIZIZ);
        sb.append(", count: ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C0SQA(int i, int i2, int i3, List<C058X> oldList, List<C058X> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = oldList;
        this.LJ = newList;
    }
}
