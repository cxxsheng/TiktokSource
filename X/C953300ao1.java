package X;

import com.bytedance.android.live.profile.model.CompareOperation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ao1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953300ao1<T> {
    public final int LIZ;
    public final int LIZIZ;
    public final T LIZJ;
    public InterfaceC953320ao3<T> LIZLLL;
    public CompareOperation LJ;

    public C953300ao1() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953300ao1)) {
            return false;
        }
        C953300ao1 c953300ao1 = (C953300ao1) obj;
        return this.LIZ == c953300ao1.LIZ && this.LIZIZ == c953300ao1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c953300ao1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c953300ao1.LIZLLL) && this.LJ == c953300ao1.LJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        T t2 = this.LIZJ;
        int iHashCode = (i + (t2 == null ? 0 : t2.hashCode())) * 31;
        InterfaceC953320ao3<T> interfaceC953320ao3 = this.LIZLLL;
        return ((iHashCode + (interfaceC953320ao3 != null ? interfaceC953320ao3.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadedViewInfo(type=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", view=");
        sb.append(this.LIZLLL);
        sb.append(", operation=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(CompareOperation compareOperation) {
        Intrinsics.checkNotNullParameter(compareOperation, "<set-?>");
        this.LJ = compareOperation;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C953300ao1(int i, int i2, C946100acP c946100acP, InterfaceC953320ao3 interfaceC953320ao3) {
        CompareOperation operation = CompareOperation.Nothing;
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c946100acP;
        this.LIZLLL = interfaceC953320ao3;
        this.LJ = operation;
    }
}
